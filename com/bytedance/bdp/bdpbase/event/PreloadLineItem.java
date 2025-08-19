package com.bytedance.bdp.bdpbase.event;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PreloadLineItem {
    public final String LIZ;
    public final PreloadItemType LIZIZ;
    public JSONObject LIZJ;
    public JSONObject LIZLLL;
    public boolean isLowValue;
    public long timestamp;

    public final JSONObject getOrCreateCommon() {
        JSONObject jSONObject = this.LIZLLL;
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            this.LIZLLL = jSONObject2;
            return jSONObject2;
        }
        return jSONObject;
    }

    public final JSONObject getOrCreateParams() {
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            this.LIZJ = jSONObject2;
            return jSONObject2;
        }
        return jSONObject;
    }

    public PreloadLineItem(String name, PreloadItemType type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = name;
        this.LIZIZ = type;
    }
}
