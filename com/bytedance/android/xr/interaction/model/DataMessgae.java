package com.bytedance.android.xr.interaction.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class DataMessgae implements Serializable {

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("origin_sequence_id")
    public Long originSequenceId;

    @SerializedName("panel")
    public String panel;

    @SerializedName("resource_id")
    public String resourceId;

    @SerializedName("type")
    public int type;

    public final DataMessgae copy(int i, String panel, String resourceId, String effectId, Long l) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        return new DataMessgae(i, panel, resourceId, effectId, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataMessgae)) {
            return false;
        }
        DataMessgae dataMessgae = (DataMessgae) obj;
        return this.type == dataMessgae.type && Intrinsics.areEqual(this.panel, dataMessgae.panel) && Intrinsics.areEqual(this.resourceId, dataMessgae.resourceId) && Intrinsics.areEqual(this.effectId, dataMessgae.effectId) && Intrinsics.areEqual(this.originSequenceId, dataMessgae.originSequenceId);
    }

    public int hashCode() {
        int iHashCode = ((((((this.type * 31) + this.panel.hashCode()) * 31) + this.resourceId.hashCode()) * 31) + this.effectId.hashCode()) * 31;
        Long l = this.originSequenceId;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataMessgae(type=");
        sb.append(this.type);
        sb.append(", panel=");
        sb.append(this.panel);
        sb.append(", resourceId=");
        sb.append(this.resourceId);
        sb.append(", effectId=");
        sb.append(this.effectId);
        sb.append(", originSequenceId=");
        sb.append(this.originSequenceId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final Long getOriginSequenceId() {
        return this.originSequenceId;
    }

    public final String getPanel() {
        return this.panel;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getType() {
        return this.type;
    }

    public DataMessgae() {
        this(0, "", "", "", null);
    }

    public final void setOriginSequenceId(Long l) {
        this.originSequenceId = l;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setEffectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectId = str;
    }

    public final void setPanel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.panel = str;
    }

    public final void setResourceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourceId = str;
    }

    public DataMessgae(int i, String panel, String resourceId, String effectId, Long l) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        this.type = i;
        this.panel = panel;
        this.resourceId = resourceId;
        this.effectId = effectId;
        this.originSequenceId = l;
    }
}
