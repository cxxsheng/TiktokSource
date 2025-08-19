package com.bytedance.android.shopping.anchorv3.compat;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AdNationalTaskInfo implements Serializable {
    public final String authorId;
    public final String domainParams;
    public final String enterFrom;
    public final String productId;
    public final String promotionId;

    public final AdNationalTaskInfo copy(String str, String str2, String str3, String str4, String str5) {
        return new AdNationalTaskInfo(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdNationalTaskInfo)) {
            return false;
        }
        AdNationalTaskInfo adNationalTaskInfo = (AdNationalTaskInfo) obj;
        return Intrinsics.areEqual(this.productId, adNationalTaskInfo.productId) && Intrinsics.areEqual(this.promotionId, adNationalTaskInfo.promotionId) && Intrinsics.areEqual(this.enterFrom, adNationalTaskInfo.enterFrom) && Intrinsics.areEqual(this.domainParams, adNationalTaskInfo.domainParams) && Intrinsics.areEqual(this.authorId, adNationalTaskInfo.authorId);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.promotionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFrom;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.domainParams;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.authorId;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdNationalTaskInfo(productId=");
        sb.append(this.productId);
        sb.append(", promotionId=");
        sb.append(this.promotionId);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", domainParams=");
        sb.append(this.domainParams);
        sb.append(", authorId=");
        sb.append(this.authorId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getDomainParams() {
        return this.domainParams;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public AdNationalTaskInfo(String str, String str2, String str3, String str4, String str5) {
        this.productId = str;
        this.promotionId = str2;
        this.enterFrom = str3;
        this.domainParams = str4;
        this.authorId = str5;
    }
}
