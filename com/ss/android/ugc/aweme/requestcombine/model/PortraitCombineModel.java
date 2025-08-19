package com.ss.android.ugc.aweme.requestcombine.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PortraitCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public JsonObject portraitData;

    public final PortraitCombineModel copy(JsonObject jsonObject) {
        return new PortraitCombineModel(jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PortraitCombineModel) && Intrinsics.areEqual(this.portraitData, ((PortraitCombineModel) obj).portraitData);
    }

    public int hashCode() {
        JsonObject jsonObject = this.portraitData;
        if (jsonObject == null) {
            return 0;
        }
        return jsonObject.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PortraitCombineModel(portraitData=");
        sb.append(this.portraitData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject getPortraitData() {
        return this.portraitData;
    }

    public PortraitCombineModel() {
        this(null);
    }

    public final void setPortraitData(JsonObject jsonObject) {
        this.portraitData = jsonObject;
    }

    public PortraitCombineModel(JsonObject jsonObject) {
        this.portraitData = jsonObject;
    }
}
