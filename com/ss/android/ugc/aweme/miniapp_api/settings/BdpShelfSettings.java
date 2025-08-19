package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("bdp_shelf_settings")
/* loaded from: classes.dex */
public final class BdpShelfSettings {
    public static final BdpShelfSettings INSTANCE = new BdpShelfSettings();

    @Group
    public static JsonObject VALUE;

    public final JsonObject getVALUE() {
        return VALUE;
    }

    public final void setVALUE(JsonObject jsonObject) {
        VALUE = jsonObject;
    }

    public final Set<String> getIgnoreQueryKeys(String appId) {
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(appId, "appId");
        JsonObject jsonObject = (JsonObject) SettingsManager.getInstance().getValueSafely("bdp_shelf_settings", JsonObject.class, VALUE);
        if (jsonObject != null) {
            asJsonObject = jsonObject.getAsJsonObject("ignore_keys");
        } else {
            asJsonObject = null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (asJsonObject != null) {
            JsonArray asJsonArray = asJsonObject.getAsJsonArray("common_keys");
            if (asJsonArray != null) {
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    String asString = it.next().getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                    linkedHashSet.add(asString);
                }
            }
            JsonArray asJsonArray2 = asJsonObject.getAsJsonArray(appId);
            if (asJsonArray2 != null) {
                Iterator<JsonElement> it2 = asJsonArray2.iterator();
                while (it2.hasNext()) {
                    String asString2 = it2.next().getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                    linkedHashSet.add(asString2);
                }
            }
        }
        return linkedHashSet;
    }
}
