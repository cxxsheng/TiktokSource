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
public class IntegerDefaultZeroAdater implements JsonSerializer<Integer>, JsonDeserializer<Integer> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(Integer num, Type type, JsonSerializationContext jsonSerializationContext) {
        return new JsonPrimitive((Number) num);
    }

    @Override // com.google.gson.JsonDeserializer
    public final Integer deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        try {
            if (jsonElement.getAsString().equals("") || jsonElement.getAsString().equals("null")) {
                return 0;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.gs.int60", "des2", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            return Integer.valueOf(jsonElement.getAsInt());
        } catch (NumberFormatException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.eco.pig.imc14.im.mul11.ims3.gs.int60", "des2", "java/lang/NumberFormatException", ProfileManager.VERSION);
            throw new JsonSyntaxException(e2);
        }
    }
}
