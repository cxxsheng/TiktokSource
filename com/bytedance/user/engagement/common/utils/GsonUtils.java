package com.bytedance.user.engagement.common.utils;

import X.C463080Hz5;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class GsonUtils {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(JSONObject.class, new JSONObjectDeserializer());
        LIZ = gsonBuilder.create();
    }

    public static String LIZIZ(Object obj) {
        return GsonProtectorUtils.toJson(LIZ, obj);
    }

    public static Object LIZ(Class cls, String str) {
        return GsonProtectorUtils.fromJson(LIZ, str, cls);
    }

    /* loaded from: classes5.dex */
    public static class JSONObjectDeserializer implements JsonDeserializer<JSONObject> {
        public final JsonParser LIZ = new JsonParser();

        @Override // com.google.gson.JsonDeserializer
        public final JSONObject deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            try {
                return new JSONObject(this.LIZ.parse(jsonElement.toString()).getAsJsonObject().toString());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.com.ut.GsonUtils$JSONObjectDeserializer", "des2", "java/lang/Throwable", ProfileManager.VERSION);
                if (jsonElement != null) {
                    C463080Hz5.LIZIZ("GsonUtils", "error when parse " + jsonElement + " as json");
                    return null;
                }
                C463080Hz5.LIZIZ("GsonUtils", "error when parse null JsonElement as json");
                return null;
            }
        }
    }
}
