#!/bin/sh
cd "$(dirname "$0")/.." || exit 1
gradle --stop
gradle clean build