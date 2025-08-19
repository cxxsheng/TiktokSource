package com.ss.android.ugc.aweme.shortvideo.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AIGCInfo implements Serializable {

    @SerializedName("aigc_type")
    public int aigcType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("is_aigc")
    public int isAIGC;

    @SerializedName("aigc_origin_sticker_id")
    public String originStickerId;

    @SerializedName("aigc_sticker_id")
    public String stickerId;

    public final AIGCInfo copy(int i, int i2, String str, String str2, String str3) {
        return new AIGCInfo(i, i2, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCInfo)) {
            return false;
        }
        AIGCInfo aIGCInfo = (AIGCInfo) obj;
        return this.isAIGC == aIGCInfo.isAIGC && this.aigcType == aIGCInfo.aigcType && Intrinsics.areEqual(this.stickerId, aIGCInfo.stickerId) && Intrinsics.areEqual(this.originStickerId, aIGCInfo.originStickerId) && Intrinsics.areEqual(this.extra, aIGCInfo.extra);
    }

    public int hashCode() {
        int i = ((this.isAIGC * 31) + this.aigcType) * 31;
        String str = this.stickerId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.originStickerId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCInfo(isAIGC=");
        sb.append(this.isAIGC);
        sb.append(", aigcType=");
        sb.append(this.aigcType);
        sb.append(", stickerId=");
        sb.append(this.stickerId);
        sb.append(", originStickerId=");
        sb.append(this.originStickerId);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAigcType() {
        return this.aigcType;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getOriginStickerId() {
        return this.originStickerId;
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

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setOriginStickerId(String str) {
        this.originStickerId = str;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public AIGCInfo(int i, int i2, String str, String str2, String str3) {
        this.isAIGC = i;
        this.aigcType = i2;
        this.stickerId = str;
        this.originStickerId = str2;
        this.extra = str3;
    }
}
