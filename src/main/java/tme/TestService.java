package tme;

import java.io.UnsupportedEncodingException;
import java.util.Base64;
import java.util.Map;
import java.util.TreeMap;

import org.json.*;

public class TestService {
    public static void main(String[] args) throws UnsupportedEncodingException {
        String inputBase = args[0];
        // String inputBase = "eyJ1cmkiOiJodHRwczovL2FwaS50bWUuZXUvUHJvZHVjdHMvR2V0UHJvZHVjdHMuanNvbiIsImRhdGEiOnsiU3ltYm9sTGlzdCI6WyJORTU1NUQiLCIxTjQwMDctRElPIl0sIkNvdW50cnkiOiJVUyIsIkxhbmd1YWdlIjoiRU4ifSwiY3JlZGVudGlhbHMiOnsidG9rZW4iOiIyNWFjMDljMjNlNTc2NDNkOWQ4NTFjZDAwNDYzNTM5MmZhYThhYWE0NWEwNWEiLCJzZWNyZXQiOiJiOGZhZGJhMGViZDE4YWRjMzgxMSJ9fQ==";
        byte[] decodedBytes = Base64.getDecoder().decode(inputBase);
        String json = new String(decodedBytes, "UTF-8");

        JSONObject jsonObject = new JSONObject(json);

        String uri = jsonObject.getString("uri");
        String secret = jsonObject.getJSONObject("credentials").getString("secret");

        Map<String, String> params = new TreeMap<>();

        params.put("Token", jsonObject.getJSONObject("credentials").getString("token"));

        for (String key: jsonObject.getJSONObject("data").keySet()) {
            Object value = jsonObject.getJSONObject("data").get(key);

            if (value instanceof JSONArray jsonArray) {
                for (int i = 0; i < jsonArray.length(); i++) {
                    params.put(key + "[" + i + "]", jsonArray.getString(i));
                }
            }
            else {
                params.put(key, jsonObject.getJSONObject("data").getString(key));
            }

        }

        String signature = SignatureService.signature(uri, secret, params);
        
        System.out.println(signature);
    }
}
