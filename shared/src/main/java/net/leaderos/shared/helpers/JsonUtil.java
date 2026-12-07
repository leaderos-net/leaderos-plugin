package net.leaderos.shared.helpers;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JSON helpers for values that the API may send either as a string or as a number
 * @since 1.2.9
 */
public class JsonUtil {

    /**
     * Reads an id value as string, accepting both string and numeric JSON values
     * @param json object to read from
     * @param key key of the id
     * @return id as string
     * @throws JSONException if key is missing or value is not a string or number
     */
    public static String getId(JSONObject json, String key) {
        return toId(json.get(key), key);
    }

    /**
     * Reads an id value as string, accepting both string and numeric JSON values
     * @param array array to read from
     * @param index index of the id
     * @return id as string
     * @throws JSONException if index is missing or value is not a string or number
     */
    public static String getId(JSONArray array, int index) {
        return toId(array.get(index), "[" + index + "]");
    }

    private static String toId(Object value, String key) {
        if (value instanceof String || value instanceof Number)
            return value.toString();
        throw new JSONException("JSON value " + key + " is not a string or number: " + value);
    }
}
