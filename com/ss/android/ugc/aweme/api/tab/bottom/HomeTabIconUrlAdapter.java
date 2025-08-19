package com.ss.android.ugc.aweme.api.tab.bottom;

import X.C1BNE;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

/* loaded from: classes42.dex */
public final class HomeTabIconUrlAdapter implements JsonDeserializer<C1BNE> {
    @Override // com.google.gson.JsonDeserializer
    public final C1BNE deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject asJsonObject;
        String asString;
        String asString2;
        String asString3;
        if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
            JsonElement jsonElement2 = asJsonObject.get("selected_light");
            String asString4 = null;
            if (jsonElement2 != null) {
                asString = jsonElement2.getAsString();
            } else {
                asString = null;
            }
            JsonElement jsonElement3 = asJsonObject.get("selected_dark");
            if (jsonElement3 != null) {
                asString2 = jsonElement3.getAsString();
            } else {
                asString2 = null;
            }
            JsonElement jsonElement4 = asJsonObject.get("unselected_light");
            if (jsonElement4 != null) {
                asString3 = jsonElement4.getAsString();
            } else {
                asString3 = null;
            }
            JsonElement jsonElement5 = asJsonObject.get("unselected_dark");
            if (jsonElement5 != null) {
                asString4 = jsonElement5.getAsString();
            }
            C1BNE c1bne = new C1BNE(asString, asString2, asString3, asString4);
            c1bne.LIZLLL();
            return c1bne;
        }
        return new C1BNE(null, null, null, null);
    }
}
