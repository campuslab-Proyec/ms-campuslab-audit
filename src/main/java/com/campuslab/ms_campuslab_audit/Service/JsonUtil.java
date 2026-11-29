package com.campuslab.ms_campuslab_audit.Service;

import java.util.Map;
<<<<<<< HEAD

import org.springframework.boot.json.JsonParserFactory;

/** Conversión mínima Map <-> JSON, sin depender de la versión de Jackson del proyecto. */
final class JsonUtil {

    private JsonUtil() {
    }

    static String toJson(Map<String, Object> map) {
=======
import org.springframework.boot.json.JsonParserFactory;

public final class JsonUtil {

    private JsonUtil() {
        // Private constructor to prevent instantiation
    }

    public static String toJson(Map<String, Object> map) {
>>>>>>> e9f83a5865fa49043ce111e615b48365f944bfce
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, Object> e : map.entrySet()) {
            if (!first) {
                sb.append(',');
            }
            first = false;
            sb.append('"').append(escape(e.getKey())).append("\":");
            Object v = e.getValue();
            if (v == null) {
                sb.append("null");
            } else if (v instanceof Number || v instanceof Boolean) {
                sb.append(v);
            } else {
                sb.append('"').append(escape(String.valueOf(v))).append('"');
            }
        }
        return sb.append('}').toString();
    }

<<<<<<< HEAD
    static Map<String, Object> parse(String json) {
=======
    public static Map<String, Object> parse(String json) {
>>>>>>> e9f83a5865fa49043ce111e615b48365f944bfce
        return JsonParserFactory.getJsonParser().parseMap(json);
    }

    private static String escape(String s) {
<<<<<<< HEAD
        return s.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }
}
=======
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
>>>>>>> e9f83a5865fa49043ce111e615b48365f944bfce
