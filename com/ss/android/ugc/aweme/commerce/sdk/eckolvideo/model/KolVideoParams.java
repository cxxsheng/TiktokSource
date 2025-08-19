package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class KolVideoParams implements Serializable {
    public final String clickVideoId;
    public final String detailVideoId;
    public final String enterFrom;
    public final boolean isShopBind;
    public final String productId;
    public final long totalVideoCount;
    public final String tracker;
    public final String videoClickArea;

    public final KolVideoParams copy(String str, String str2, String str3, String str4, long j, boolean z, String str5, String str6) {
        return new KolVideoParams(str, str2, str3, str4, j, z, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KolVideoParams)) {
            return false;
        }
        KolVideoParams kolVideoParams = (KolVideoParams) obj;
        return Intrinsics.areEqual(this.enterFrom, kolVideoParams.enterFrom) && Intrinsics.areEqual(this.productId, kolVideoParams.productId) && Intrinsics.areEqual(this.clickVideoId, kolVideoParams.clickVideoId) && Intrinsics.areEqual(this.videoClickArea, kolVideoParams.videoClickArea) && this.totalVideoCount == kolVideoParams.totalVideoCount && this.isShopBind == kolVideoParams.isShopBind && Intrinsics.areEqual(this.detailVideoId, kolVideoParams.detailVideoId) && Intrinsics.areEqual(this.tracker, kolVideoParams.tracker);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clickVideoId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.videoClickArea;
        int iHashCode4 = str4 == null ? 0 : str4.hashCode();
        long j = this.totalVideoCount;
        int i = (((((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.isShopBind ? 1231 : 1237)) * 31;
        String str5 = this.detailVideoId;
        int iHashCode5 = (i + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tracker;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KolVideoParams(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", clickVideoId=");
        sb.append(this.clickVideoId);
        sb.append(", videoClickArea=");
        sb.append(this.videoClickArea);
        sb.append(", totalVideoCount=");
        sb.append(this.totalVideoCount);
        sb.append(", isShopBind=");
        sb.append(this.isShopBind);
        sb.append(", detailVideoId=");
        sb.append(this.detailVideoId);
        sb.append(", tracker=");
        sb.append(this.tracker);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getClickVideoId() {
        return this.clickVideoId;
    }

    public final String getDetailVideoId() {
        return this.detailVideoId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final long getTotalVideoCount() {
        return this.totalVideoCount;
    }

    public final String getTracker() {
        return this.tracker;
    }

    public final String getVideoClickArea() {
        return this.videoClickArea;
    }

    public final boolean isShopBind() {
        return this.isShopBind;
    }

    public KolVideoParams(String str, String str2, String str3, String str4, long j, boolean z, String str5, String str6) {
        this.enterFrom = str;
        this.productId = str2;
        this.clickVideoId = str3;
        this.videoClickArea = str4;
        this.totalVideoCount = j;
        this.isShopBind = z;
        this.detailVideoId = str5;
        this.tracker = str6;
    }
}
