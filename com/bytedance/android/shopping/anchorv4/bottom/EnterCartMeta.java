package com.bytedance.android.shopping.anchorv4.bottom;

import X.C337620D5h;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class EnterCartMeta implements Serializable {
    public ECAdLogExtra adLogExtra;

    @SerializedName("cart_url")
    public final String cartUrl;

    @SerializedName("first_count")
    public int firstCount;
    public boolean isLuban;
    public String productId;
    public long promotionSource;
    public String searchId;

    @SerializedName("track_params")
    public final String trackParamsJStr;

    public final EnterCartMeta copy(String str, int i, String str2, boolean z, String str3, long j, String str4, ECAdLogExtra eCAdLogExtra) {
        return new EnterCartMeta(str, i, str2, z, str3, j, str4, eCAdLogExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterCartMeta)) {
            return false;
        }
        EnterCartMeta enterCartMeta = (EnterCartMeta) obj;
        return Intrinsics.areEqual(this.cartUrl, enterCartMeta.cartUrl) && this.firstCount == enterCartMeta.firstCount && Intrinsics.areEqual(this.trackParamsJStr, enterCartMeta.trackParamsJStr) && this.isLuban == enterCartMeta.isLuban && Intrinsics.areEqual(this.productId, enterCartMeta.productId) && this.promotionSource == enterCartMeta.promotionSource && Intrinsics.areEqual(this.searchId, enterCartMeta.searchId) && Intrinsics.areEqual(this.adLogExtra, enterCartMeta.adLogExtra);
    }

    public int hashCode() {
        String str = this.cartUrl;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.firstCount) * 31;
        String str2 = this.trackParamsJStr;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isLuban ? 1231 : 1237)) * 31;
        String str3 = this.productId;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.promotionSource;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.searchId;
        int iHashCode4 = (i + (str4 == null ? 0 : str4.hashCode())) * 31;
        ECAdLogExtra eCAdLogExtra = this.adLogExtra;
        return iHashCode4 + (eCAdLogExtra != null ? eCAdLogExtra.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterCartMeta(cartUrl=");
        sb.append(this.cartUrl);
        sb.append(", firstCount=");
        sb.append(this.firstCount);
        sb.append(", trackParamsJStr=");
        sb.append(this.trackParamsJStr);
        sb.append(", isLuban=");
        sb.append(this.isLuban);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", promotionSource=");
        sb.append(this.promotionSource);
        sb.append(", searchId=");
        sb.append(this.searchId);
        sb.append(", adLogExtra=");
        sb.append(this.adLogExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final String getCartUrl() {
        return this.cartUrl;
    }

    public final int getFirstCount() {
        return this.firstCount;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final long getPromotionSource() {
        return this.promotionSource;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getTrackParamsJStr() {
        return this.trackParamsJStr;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public EnterCartMeta() {
        this(null, 0, null, false, null, 0L, null, null);
    }

    public final void setAdLogExtra(ECAdLogExtra eCAdLogExtra) {
        this.adLogExtra = eCAdLogExtra;
    }

    public final void setFirstCount(int i) {
        this.firstCount = i;
    }

    public final void setLuban(boolean z) {
        this.isLuban = z;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setPromotionSource(long j) {
        this.promotionSource = j;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final EnterCartMeta fillCommonMeta(CommonMeta commonMeta) {
        Long lValueOf;
        String searchId;
        ECAdLogExtra adLogExtra;
        Boolean boolValueOf;
        String productId = null;
        if (commonMeta != null) {
            lValueOf = Long.valueOf(commonMeta.getPromotionSource());
        } else {
            lValueOf = null;
        }
        this.promotionSource = C337620D5h.LJII(lValueOf);
        if (commonMeta != null) {
            searchId = commonMeta.getSearchId();
        } else {
            searchId = null;
        }
        this.searchId = searchId;
        if (commonMeta != null) {
            adLogExtra = commonMeta.getAdLogExtra();
        } else {
            adLogExtra = null;
        }
        this.adLogExtra = adLogExtra;
        if (commonMeta != null) {
            boolValueOf = Boolean.valueOf(commonMeta.isLuban());
        } else {
            boolValueOf = null;
        }
        this.isLuban = C337620D5h.LJIIIIZZ(boolValueOf);
        if (commonMeta != null) {
            productId = commonMeta.getProductId();
        }
        this.productId = productId;
        return this;
    }

    public EnterCartMeta(String str, int i, String str2, boolean z, String str3, long j, String str4, ECAdLogExtra eCAdLogExtra) {
        this.cartUrl = str;
        this.firstCount = i;
        this.trackParamsJStr = str2;
        this.isLuban = z;
        this.productId = str3;
        this.promotionSource = j;
        this.searchId = str4;
        this.adLogExtra = eCAdLogExtra;
    }
}
