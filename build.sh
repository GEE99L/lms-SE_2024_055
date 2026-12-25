#!/usr/bin/env bash
set -e
rm -rf build && mkdir -p build/classes
javac -d build/classes $(find src -name "*.java")
printf "Main-Class: lms.GuiMain\nClass-Path: lib/sqlite-jdbc.jar\n" > build/manifest.txt
jar cfm build/lms.jar build/manifest.txt -C build/classes .
echo "Built build/lms.jar"
mkdir -p build/lib && cp lib/sqlite-jdbc-*.jar build/lib/sqlite-jdbc.jar 2>/dev/null || echo "WARNING: put sqlite-jdbc-*.jar in lib/ first"
