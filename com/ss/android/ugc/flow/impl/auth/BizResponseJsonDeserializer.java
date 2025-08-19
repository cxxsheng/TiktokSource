package com.ss.android.ugc.flow.impl.auth;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.flow.api.auth.BizResponse;
import java.lang.reflect.Type;

/* loaded from: classes21.dex */
public final class BizResponseJsonDeserializer implements JsonDeserializer<BizResponse> {
    @Override // com.google.gson.JsonDeserializer
    public final BizResponse deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject asJsonObject;
        String asString;
        if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
            long asLong = asJsonObject.get("code").getAsLong();
            JsonElement jsonElement2 = asJsonObject.get("msg");
            String asString2 = null;
            if (jsonElement2 != null) {
                asString = jsonElement2.getAsString();
            } else {
                asString = null;
            }
            JsonElement jsonElement3 = asJsonObject.get("payload");
            if (jsonElement3 != null) {
                asString2 = jsonElement3.getAsString();
            }
            return new BizResponse(asLong, asString, asString2, FormatExtensionKtKt.toJSONString(asJsonObject.get("data")));
        }
        return new BizResponse(-1L, "", "", null);
    }
}
