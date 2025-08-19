package com.ss.android.ugc.aweme.port.in.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class IMetadataCacheManager$AIGCInfo implements Serializable {

    @SerializedName("aigc_type")
    public int aigcType;

    @SerializedName("is_aigc")
    public int isAIGC;

    @SerializedName("aigc_sticker_id")
    public String stickerId;

    public final IMetadataCacheManager$AIGCInfo copy(int i, int i2, String str) {
        return new IMetadataCacheManager$AIGCInfo(i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMetadataCacheManager$AIGCInfo)) {
            return false;
        }
        IMetadataCacheManager$AIGCInfo iMetadataCacheManager$AIGCInfo = (IMetadataCacheManager$AIGCInfo) obj;
        return this.isAIGC == iMetadataCacheManager$AIGCInfo.isAIGC && this.aigcType == iMetadataCacheManager$AIGCInfo.aigcType && Intrinsics.areEqual(this.stickerId, iMetadataCacheManager$AIGCInfo.stickerId);
    }

    public int hashCode() {
        int i = ((this.isAIGC * 31) + this.aigcType) * 31;
        String str = this.stickerId;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCInfo(isAIGC=");
        sb.append(this.isAIGC);
        sb.append(", aigcType=");
        sb.append(this.aigcType);
        sb.append(", stickerId=");
        sb.append(this.stickerId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAigcType() {
        return this.aigcType;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final int isAIGC() {
        return this.isAIGC;
    }

    public final void setAIGC(int i) {
        this.isAIGC = i;
    }

    public final void setAigcType(int i) {
        this.aigcType = i;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public IMetadataCacheManager$AIGCInfo(int i, int i2, String str) {
        this.isAIGC = i;
        this.aigcType = i2;
        this.stickerId = str;
    }
}
