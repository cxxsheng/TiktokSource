package com.ss.android.ugc.aweme.miniapp.bdp.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ProductPriceInfo {

    @SerializedName("original_price")
    public final String LIZ;

    @SerializedName("current_price")
    public final String LIZIZ;

    @SerializedName("current_prefix")
    public final String LIZJ;

    @SerializedName("current_suffix")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductPriceInfo)) {
            return false;
        }
        ProductPriceInfo productPriceInfo = (ProductPriceInfo) obj;
        return Intrinsics.areEqual(this.LIZ, productPriceInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, productPriceInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, productPriceInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, productPriceInfo.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductPriceInfo(originalPrice=");
        sb.append(this.LIZ);
        sb.append(", currentPrice=");
        sb.append(this.LIZIZ);
        sb.append(", currentPrefix=");
        sb.append(this.LIZJ);
        sb.append(", currentSuffix=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ProductPriceInfo() {
        this(null, null, null, null);
    }

    public ProductPriceInfo(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
