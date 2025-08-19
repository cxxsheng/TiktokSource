package com.bytedance.android.shopping.anchorv3.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class JSONArrayAdapter implements JsonSerializer<JSONArray>, JsonDeserializer<JSONArray> {
    static {
        new Object() { // from class: X.02Lu
        };
        new JSONArrayAdapter();
    }

    @Override // com.google.gson.JsonDeserializer
    public final JSONArray deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (jsonElement == null) {
            return null;
        }
        try {
            return new JSONArray(jsonElement.toString());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.jso32", "des2", "org/json/JSONException", ProfileManager.VERSION);
            throw new JsonParseException(e);
        }
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(JSONArray jSONArray, Type type, JsonSerializationContext context) {
        JSONArray jSONArray2 = jSONArray;
        Intrinsics.checkNotNullParameter(context, "context");
        if (jSONArray2 == null) {
            return null;
        }
        JsonArray jsonArray = new JsonArray();
        int length = jSONArray2.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray2.opt(i);
            Intrinsics.checkNotNullExpressionValue(objOpt, "opt(...)");
            JsonElement jsonElementSerialize = context.serialize(objOpt, objOpt.getClass());
            Intrinsics.checkNotNullExpressionValue(jsonElementSerialize, "serialize(...)");
            jsonArray.add(jsonElementSerialize);
        }
        return jsonArray;
    }
}
