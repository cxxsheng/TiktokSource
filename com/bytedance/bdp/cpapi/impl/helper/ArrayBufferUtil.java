package com.bytedance.bdp.cpapi.impl.helper;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ArrayBufferUtil {
    public static final ArrayBufferUtil INSTANCE = new ArrayBufferUtil();

    @JvmStatic
    public static final byte[] getDataFromArrayBuffer(JSONArray __nativeBuffers__) {
        Object objOpt;
        Intrinsics.checkNotNullParameter(__nativeBuffers__, "__nativeBuffers__");
        JSONObject jSONObjectOptJSONObject = __nativeBuffers__.optJSONObject(0);
        if (jSONObjectOptJSONObject != null) {
            objOpt = jSONObjectOptJSONObject.opt("value");
        } else {
            objOpt = null;
        }
        if (!(objOpt instanceof byte[])) {
            return null;
        }
        return (byte[]) objOpt;
    }

    @JvmStatic
    public static final JSONArray fillDataInArrayBuffer(byte[] buffer) throws JSONException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", "data");
        jSONObject.put("value", buffer);
        JSONArray jSONArrayPut = new JSONArray().put(jSONObject);
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "JSONArray().put(nativeBuffersObject)");
        return jSONArrayPut;
    }

    @JvmStatic
    public static final JSONArray fillDataInArrayBuffer(byte[] buffer, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", key);
        jSONObject.put("value", buffer);
        JSONArray jSONArrayPut = new JSONArray().put(jSONObject);
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "JSONArray().put(nativeBuffersObject)");
        return jSONArrayPut;
    }
}
