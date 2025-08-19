package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.gson;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.JsonSyntaxException;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class BooleanDefaultFalseAdapter implements JsonSerializer<Boolean>, JsonDeserializer<Boolean> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(Boolean bool, Type type, JsonSerializationContext jsonSerializationContext) {
        return new JsonPrimitive(bool);
    }

    @Override // com.google.gson.JsonDeserializer
    public final Boolean deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.gs.boo6", "des2", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!jsonElement.getAsString().equals("") && !jsonElement.getAsString().equals("null")) {
            if (jsonElement.getAsNumber().intValue() != 0 && jsonElement.getAsInt() != 0) {
                if (jsonElement.getAsNumber().intValue() == 1 || jsonElement.getAsInt() == 1) {
                    return Boolean.TRUE;
                }
                try {
                    return Boolean.valueOf(jsonElement.getAsBoolean());
                } catch (UnsupportedOperationException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.eco.pig.imc14.im.mul11.ims3.gs.boo6", "des2", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
                    throw new JsonSyntaxException(e2);
                }
            }
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }
}
