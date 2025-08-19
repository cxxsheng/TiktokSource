package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class OriginalMaterial {

    @SerializedName("aigc_type")
    public final Integer aigcType;

    @SerializedName("cap_cut_template_id")
    public String capCutTemplateId;

    @SerializedName("material_id")
    public final String materialId;

    @SerializedName("material_type")
    public final Integer materialType;

    @SerializedName("mv_type")
    public final Integer mvType;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OriginalMaterial)) {
            return false;
        }
        OriginalMaterial originalMaterial = (OriginalMaterial) obj;
        return Intrinsics.areEqual(this.materialId, originalMaterial.materialId) && Intrinsics.areEqual(this.materialType, originalMaterial.materialType) && Intrinsics.areEqual(this.mvType, originalMaterial.mvType) && Intrinsics.areEqual(this.aigcType, originalMaterial.aigcType) && Intrinsics.areEqual(this.capCutTemplateId, originalMaterial.capCutTemplateId);
    }

    public final int hashCode() {
        String str = this.materialId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.materialType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.mvType;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.aigcType;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.capCutTemplateId;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginalMaterial(materialId=");
        sb.append(this.materialId);
        sb.append(", materialType=");
        sb.append(this.materialType);
        sb.append(", mvType=");
        sb.append(this.mvType);
        sb.append(", aigcType=");
        sb.append(this.aigcType);
        sb.append(", capCutTemplateId=");
        sb.append(this.capCutTemplateId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.aigcType;
    }

    public final String LIZIZ() {
        return this.materialId;
    }

    public final Integer LIZJ() {
        return this.materialType;
    }

    public final Integer LIZLLL() {
        return this.mvType;
    }

    public OriginalMaterial() {
        this(null, null, null, null, null);
    }

    public final void LJ(String str) {
        this.capCutTemplateId = str;
    }

    public OriginalMaterial(String str, Integer num, Integer num2, Integer num3, String str2) {
        this.materialId = str;
        this.materialType = num;
        this.mvType = num2;
        this.aigcType = num3;
        this.capCutTemplateId = str2;
    }
}
