#!/bin/sh
cd "$(dirname "$0")/.." || exit 1
signature=$(gradle -q runTests --args=$1)
echo "$signature"