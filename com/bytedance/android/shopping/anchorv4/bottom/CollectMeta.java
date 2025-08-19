package com.bytedance.android.shopping.anchorv4.bottom;

import X.C337620D5h;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectMeta implements Serializable {
    public ECAdLogExtra adLogExtra;
    public String authorId;

    @SerializedName("collected")
    public boolean collected;
    public String entranceInfo;
    public boolean isLuban;
    public String itemId;
    public String metaParam;
    public String productId;

    @SerializedName("product_min_price")
    public final long productMinPrice;
    public String promotionId;
    public long promotionSource;
    public String secAuthorId;
    public String sourcePage;

    public final CollectMeta copy(long j, String str, String str2, String str3, String str4, String str5, boolean z, ECAdLogExtra eCAdLogExtra, String str6, String str7, String str8, long j2, boolean z2) {
        return new CollectMeta(j, str, str2, str3, str4, str5, z, eCAdLogExtra, str6, str7, str8, j2, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectMeta)) {
            return false;
        }
        CollectMeta collectMeta = (CollectMeta) obj;
        return this.promotionSource == collectMeta.promotionSource && Intrinsics.areEqual(this.promotionId, collectMeta.promotionId) && Intrinsics.areEqual(this.productId, collectMeta.productId) && Intrinsics.areEqual(this.authorId, collectMeta.authorId) && Intrinsics.areEqual(this.secAuthorId, collectMeta.secAuthorId) && Intrinsics.areEqual(this.itemId, collectMeta.itemId) && this.isLuban == collectMeta.isLuban && Intrinsics.areEqual(this.adLogExtra, collectMeta.adLogExtra) && Intrinsics.areEqual(this.metaParam, collectMeta.metaParam) && Intrinsics.areEqual(this.sourcePage, collectMeta.sourcePage) && Intrinsics.areEqual(this.entranceInfo, collectMeta.entranceInfo) && this.productMinPrice == collectMeta.productMinPrice && this.collected == collectMeta.collected;
    }

    public int hashCode() {
        long j = this.promotionSource;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.promotionId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secAuthorId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.itemId;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.isLuban ? 1231 : 1237)) * 31;
        ECAdLogExtra eCAdLogExtra = this.adLogExtra;
        int iHashCode6 = (iHashCode5 + (eCAdLogExtra == null ? 0 : eCAdLogExtra.hashCode())) * 31;
        String str6 = this.metaParam;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.sourcePage;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.entranceInfo;
        int iHashCode9 = str8 != null ? str8.hashCode() : 0;
        long j2 = this.productMinPrice;
        return ((((iHashCode8 + iHashCode9) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.collected ? 1231 : 1237);
    }

    public String toString() {
        return "CollectMeta(promotionSource=" + this.promotionSource + ", promotionId=" + this.promotionId + ", productId=" + this.productId + ", authorId=" + this.authorId + ", secAuthorId=" + this.secAuthorId + ", itemId=" + this.itemId + ", isLuban=" + this.isLuban + ", adLogExtra=" + this.adLogExtra + ", metaParam=" + this.metaParam + ", sourcePage=" + this.sourcePage + ", entranceInfo=" + this.entranceInfo + ", productMinPrice=" + this.productMinPrice + ", collected=" + this.collected + ')';
    }

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final boolean getCollected() {
        return this.collected;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final long getProductMinPrice() {
        return this.productMinPrice;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final long getPromotionSource() {
        return this.promotionSource;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public CollectMeta() {
        this(0L, null, null, null, null, null, false, null, null, null, null, 0L, false);
    }

    public final void setAdLogExtra(ECAdLogExtra eCAdLogExtra) {
        this.adLogExtra = eCAdLogExtra;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setCollected(boolean z) {
        this.collected = z;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setLuban(boolean z) {
        this.isLuban = z;
    }

    public final void setMetaParam(String str) {
        this.metaParam = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setPromotionSource(long j) {
        this.promotionSource = j;
    }

    public final void setSecAuthorId(String str) {
        this.secAuthorId = str;
    }

    public final void setSourcePage(String str) {
        this.sourcePage = str;
    }

    public final CollectMeta fillCommonMeta(CommonMeta commonMeta) {
        Long lValueOf;
        String promotionId;
        String productId;
        String authorId;
        String secAuthorId;
        String itemId;
        Boolean boolValueOf;
        ECAdLogExtra adLogExtra;
        String metaParam;
        String sourcePage;
        String entranceInfo = null;
        if (commonMeta != null) {
            lValueOf = Long.valueOf(commonMeta.getPromotionSource());
        } else {
            lValueOf = null;
        }
        this.promotionSource = C337620D5h.LJII(lValueOf);
        if (commonMeta != null) {
            promotionId = commonMeta.getPromotionId();
        } else {
            promotionId = null;
        }
        this.promotionId = promotionId;
        if (commonMeta != null) {
            productId = commonMeta.getProductId();
        } else {
            productId = null;
        }
        this.productId = productId;
        if (commonMeta != null) {
            authorId = commonMeta.getAuthorId();
        } else {
            authorId = null;
        }
        this.authorId = authorId;
        if (commonMeta != null) {
            secAuthorId = commonMeta.getSecAuthorId();
        } else {
            secAuthorId = null;
        }
        this.secAuthorId = secAuthorId;
        if (commonMeta != null) {
            itemId = commonMeta.getItemId();
        } else {
            itemId = null;
        }
        this.itemId = itemId;
        if (commonMeta != null) {
            boolValueOf = Boolean.valueOf(commonMeta.isLuban());
        } else {
            boolValueOf = null;
        }
        this.isLuban = C337620D5h.LJIIIIZZ(boolValueOf);
        if (commonMeta != null) {
            adLogExtra = commonMeta.getAdLogExtra();
        } else {
            adLogExtra = null;
        }
        this.adLogExtra = adLogExtra;
        if (commonMeta != null) {
            metaParam = commonMeta.getMetaParam();
        } else {
            metaParam = null;
        }
        this.metaParam = metaParam;
        if (commonMeta != null) {
            sourcePage = commonMeta.getSourcePage();
        } else {
            sourcePage = null;
        }
        this.sourcePage = sourcePage;
        if (commonMeta != null) {
            entranceInfo = commonMeta.getEntranceInfo();
        }
        this.entranceInfo = entranceInfo;
        return this;
    }

    public CollectMeta(long j, String str, String str2, String str3, String str4, String str5, boolean z, ECAdLogExtra eCAdLogExtra, String str6, String str7, String str8, long j2, boolean z2) {
        this.promotionSource = j;
        this.promotionId = str;
        this.productId = str2;
        this.authorId = str3;
        this.secAuthorId = str4;
        this.itemId = str5;
        this.isLuban = z;
        this.adLogExtra = eCAdLogExtra;
        this.metaParam = str6;
        this.sourcePage = str7;
        this.entranceInfo = str8;
        this.productMinPrice = j2;
        this.collected = z2;
    }
}
