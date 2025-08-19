package com.ss.android.ugc.aweme.aicreation.dynamic.algorithm;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CreativeAIFeatureResult {

    @SerializedName("AfterEffect")
    public final CreativeAfterEffect afterEffect;

    @SerializedName("C3_300Ext")
    public final List<CreativeC330Ext> c3300Ext;

    @SerializedName("materialInfos")
    public final CreativeAIFeatureMaterialInfo materialInfos;

    @SerializedName("VidaAES")
    public final CreativeVidaAES vidaAES;

    public final CreativeAIFeatureResult copy(CreativeAfterEffect creativeAfterEffect, List<CreativeC330Ext> list, CreativeVidaAES creativeVidaAES, CreativeAIFeatureMaterialInfo creativeAIFeatureMaterialInfo) {
        return new CreativeAIFeatureResult(creativeAfterEffect, list, creativeVidaAES, creativeAIFeatureMaterialInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreativeAIFeatureResult)) {
            return false;
        }
        CreativeAIFeatureResult creativeAIFeatureResult = (CreativeAIFeatureResult) obj;
        return Intrinsics.areEqual(this.afterEffect, creativeAIFeatureResult.afterEffect) && Intrinsics.areEqual(this.c3300Ext, creativeAIFeatureResult.c3300Ext) && Intrinsics.areEqual(this.vidaAES, creativeAIFeatureResult.vidaAES) && Intrinsics.areEqual(this.materialInfos, creativeAIFeatureResult.materialInfos);
    }

    public int hashCode() {
        CreativeAfterEffect creativeAfterEffect = this.afterEffect;
        int iHashCode = (creativeAfterEffect == null ? 0 : creativeAfterEffect.hashCode()) * 31;
        List<CreativeC330Ext> list = this.c3300Ext;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        CreativeVidaAES creativeVidaAES = this.vidaAES;
        int iHashCode3 = (iHashCode2 + (creativeVidaAES == null ? 0 : creativeVidaAES.hashCode())) * 31;
        CreativeAIFeatureMaterialInfo creativeAIFeatureMaterialInfo = this.materialInfos;
        return iHashCode3 + (creativeAIFeatureMaterialInfo != null ? creativeAIFeatureMaterialInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreativeAIFeatureResult(afterEffect=");
        sb.append(this.afterEffect);
        sb.append(", c3300Ext=");
        sb.append(this.c3300Ext);
        sb.append(", vidaAES=");
        sb.append(this.vidaAES);
        sb.append(", materialInfos=");
        sb.append(this.materialInfos);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CreativeAfterEffect getAfterEffect() {
        return this.afterEffect;
    }

    public final List<CreativeC330Ext> getC3300Ext() {
        return this.c3300Ext;
    }

    public final CreativeAIFeatureMaterialInfo getMaterialInfos() {
        return this.materialInfos;
    }

    public final CreativeVidaAES getVidaAES() {
        return this.vidaAES;
    }

    public CreativeAIFeatureResult() {
        this(null, null, null, null);
    }

    public CreativeAIFeatureResult(CreativeAfterEffect creativeAfterEffect, List<CreativeC330Ext> list, CreativeVidaAES creativeVidaAES, CreativeAIFeatureMaterialInfo creativeAIFeatureMaterialInfo) {
        this.afterEffect = creativeAfterEffect;
        this.c3300Ext = list;
        this.vidaAES = creativeVidaAES;
        this.materialInfos = creativeAIFeatureMaterialInfo;
    }
}
