package com.bytedance.android.shopping.anchorv3.kolbuyershow;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class KolBuyerShowParams implements Serializable {
    public final String enterFrom;
    public final String lynxUrl;
    public final String productId;
    public final String titleList;
    public final String trackParams;

    public final KolBuyerShowParams copy(String str, String str2, String str3, String str4, String str5) {
        return new KolBuyerShowParams(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KolBuyerShowParams)) {
            return false;
        }
        KolBuyerShowParams kolBuyerShowParams = (KolBuyerShowParams) obj;
        return Intrinsics.areEqual(this.titleList, kolBuyerShowParams.titleList) && Intrinsics.areEqual(this.productId, kolBuyerShowParams.productId) && Intrinsics.areEqual(this.enterFrom, kolBuyerShowParams.enterFrom) && Intrinsics.areEqual(this.trackParams, kolBuyerShowParams.trackParams) && Intrinsics.areEqual(this.lynxUrl, kolBuyerShowParams.lynxUrl);
    }

    public int hashCode() {
        String str = this.titleList;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFrom;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.trackParams;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lynxUrl;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KolBuyerShowParams(titleList=");
        sb.append(this.titleList);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", trackParams=");
        sb.append(this.trackParams);
        sb.append(", lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getTitleList() {
        return this.titleList;
    }

    public final String getTrackParams() {
        return this.trackParams;
    }

    public KolBuyerShowParams() {
        this(null, null, null, null, null);
    }

    public KolBuyerShowParams(String str, String str2, String str3, String str4, String str5) {
        this.titleList = str;
        this.productId = str2;
        this.enterFrom = str3;
        this.trackParams = str4;
        this.lynxUrl = str5;
    }
}
