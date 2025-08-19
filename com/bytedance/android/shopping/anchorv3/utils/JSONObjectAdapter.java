package com.bytedance.android.shopping.anchorv3.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class JSONObjectAdapter implements JsonSerializer<JSONObject>, JsonDeserializer<JSONObject> {
    @Override // com.google.gson.JsonDeserializer
    public final JSONObject deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (jsonElement == null) {
            return null;
        }
        try {
            return FastJSONObject.LIZIZ(jsonElement);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.JSONObjectAdapter", "des2", "org/json/JSONException", ProfileManager.VERSION);
            throw new JsonParseException(e);
        }
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(JSONObject jSONObject, Type type, JsonSerializationContext context) {
        JSONObject jSONObject2 = jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        if (jSONObject2 == null) {
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject2.opt(next);
            Intrinsics.checkNotNullExpressionValue(objOpt, "opt(...)");
            JsonElement jsonElementSerialize = context.serialize(objOpt, objOpt.getClass());
            Intrinsics.checkNotNullExpressionValue(jsonElementSerialize, "serialize(...)");
            jsonObject.add(next, jsonElementSerialize);
        }
        return jsonObject;
    }
}
