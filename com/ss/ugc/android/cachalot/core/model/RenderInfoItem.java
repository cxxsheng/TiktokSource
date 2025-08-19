package com.ss.ugc.android.cachalot.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes15.dex */
public final class RenderInfoItem {

    @SerializedName("render_id")
    public String LIZ;

    @SerializedName("render_type")
    public String LIZIZ;

    @SerializedName("render_extra")
    public JsonObject LIZJ;

    @SerializedName("ui_info")
    public UiInfo LIZLLL;

    public final JsonObject LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final UiInfo LIZLLL() {
        return this.LIZLLL;
    }

    public final String getCardTypeName() {
        JsonElement jsonElement;
        JsonObject jsonObject = this.LIZJ;
        if (jsonObject != null && (jsonElement = jsonObject.get("card_type_name")) != null) {
            return jsonElement.getAsString();
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderInfoItem(renderId=");
        sb.append(this.LIZ);
        sb.append(", renderType=");
        sb.append(this.LIZIZ);
        sb.append(", renderExtra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(JsonObject jsonObject) {
        this.LIZJ = jsonObject;
    }

    public final void LJFF(String str) {
        this.LIZ = str;
    }

    public final void LJI(String str) {
        this.LIZIZ = str;
    }

    public final void LJII(UiInfo uiInfo) {
        this.LIZLLL = uiInfo;
    }
}
