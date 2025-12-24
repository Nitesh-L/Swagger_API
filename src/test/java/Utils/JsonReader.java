package Utils;

import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.FileInputStream;

import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.FileInputStream;

import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.FileInputStream;

import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.FileInputStream;
import java.io.InputStream;

public class JsonReader {

    private JSONObject jsonObject;

    /**
     * Constructor takes full path of the JSON file
     * @param filePath - absolute or relative path to JSON file
     */
    public JsonReader(String filePath) {
        try (InputStream is = new FileInputStream(filePath)) {
            JSONTokener tokener = new JSONTokener(is);
            jsonObject = new JSONObject(tokener);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Get full JSON body as JSONObject
     * @return JSONObject
     */
    public JSONObject getJsonBody() {
        return jsonObject;
    }

    /**
     * Get full JSON body as String
     * @return JSON String
     */
    public String getJsonString() {
        return jsonObject.toString();
    }

    /**
     * Get value by key (top-level key only)
     * @param key - key in JSON
     * @return value as String
     */
    public String getValue(String key) {
        return jsonObject.getString(key);
    }
}

