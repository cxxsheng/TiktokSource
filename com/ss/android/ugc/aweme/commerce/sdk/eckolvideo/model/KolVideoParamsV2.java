package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class KolVideoParamsV2 implements Serializable {
    public final float currentPlayProgress;
    public final String dedupAwemeId;
    public final String enterFrom;
    public final String pinAwemeId;
    public final String productId;
    public final String tracker;

    public final KolVideoParamsV2 copy(String str, String str2, String str3, float f, String str4, String str5) {
        return new KolVideoParamsV2(str, str2, str3, f, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KolVideoParamsV2)) {
            return false;
        }
        KolVideoParamsV2 kolVideoParamsV2 = (KolVideoParamsV2) obj;
        return Intrinsics.areEqual(this.enterFrom, kolVideoParamsV2.enterFrom) && Intrinsics.areEqual(this.productId, kolVideoParamsV2.productId) && Intrinsics.areEqual(this.tracker, kolVideoParamsV2.tracker) && Float.compare(this.currentPlayProgress, kolVideoParamsV2.currentPlayProgress) == 0 && Intrinsics.areEqual(this.pinAwemeId, kolVideoParamsV2.pinAwemeId) && Intrinsics.areEqual(this.dedupAwemeId, kolVideoParamsV2.dedupAwemeId);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tracker;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Float.floatToIntBits(this.currentPlayProgress)) * 31;
        String str4 = this.pinAwemeId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dedupAwemeId;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KolVideoParamsV2(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", tracker=");
        sb.append(this.tracker);
        sb.append(", currentPlayProgress=");
        sb.append(this.currentPlayProgress);
        sb.append(", pinAwemeId=");
        sb.append(this.pinAwemeId);
        sb.append(", dedupAwemeId=");
        sb.append(this.dedupAwemeId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float getCurrentPlayProgress() {
        return this.currentPlayProgress;
    }

    public final String getDedupAwemeId() {
        return this.dedupAwemeId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getPinAwemeId() {
        return this.pinAwemeId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getTracker() {
        return this.tracker;
    }

    public KolVideoParamsV2(String str, String str2, String str3, float f, String str4, String str5) {
        this.enterFrom = str;
        this.productId = str2;
        this.tracker = str3;
        this.currentPlayProgress = f;
        this.pinAwemeId = str4;
        this.dedupAwemeId = str5;
    }
}
