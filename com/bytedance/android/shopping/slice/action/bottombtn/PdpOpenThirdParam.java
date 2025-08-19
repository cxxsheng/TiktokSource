package com.bytedance.android.shopping.slice.action.bottombtn;

import X.C0D0N;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpOpenThirdParam implements Serializable {
    public static final C0D0N Companion = new Object() { // from class: X.0D0N
    };

    @SerializedName("ad_log_extra")
    public final ECAdLogExtra adLogExtra;

    @SerializedName("author_id")
    public final String authorId;

    @SerializedName("carrier_type")
    public final String carrierType;

    @SerializedName("follow_status")
    public final Integer followStatus;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("open_app_url")
    public final String openAppUrl;

    @SerializedName("order_url")
    public final String orderUrl;

    @SerializedName("page_name")
    public final String pageName;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("promotion_id")
    public final String promotionId;

    @SerializedName("promotion_source")
    public final Long promotionSource;

    @SerializedName("sec_author_id")
    public final String secAuthorId;

    @SerializedName("small_app_url")
    public final String smallAppUrl;

    @SerializedName("source_page")
    public final String sourcePage;

    public final PdpOpenThirdParam copy(String str, String str2, String str3, Long l, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, String str11, ECAdLogExtra eCAdLogExtra) {
        return new PdpOpenThirdParam(str, str2, str3, l, str4, str5, str6, str7, str8, num, str9, str10, str11, eCAdLogExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PdpOpenThirdParam)) {
            return false;
        }
        PdpOpenThirdParam pdpOpenThirdParam = (PdpOpenThirdParam) obj;
        return Intrinsics.areEqual(this.orderUrl, pdpOpenThirdParam.orderUrl) && Intrinsics.areEqual(this.smallAppUrl, pdpOpenThirdParam.smallAppUrl) && Intrinsics.areEqual(this.openAppUrl, pdpOpenThirdParam.openAppUrl) && Intrinsics.areEqual(this.promotionSource, pdpOpenThirdParam.promotionSource) && Intrinsics.areEqual(this.promotionId, pdpOpenThirdParam.promotionId) && Intrinsics.areEqual(this.productId, pdpOpenThirdParam.productId) && Intrinsics.areEqual(this.itemId, pdpOpenThirdParam.itemId) && Intrinsics.areEqual(this.secAuthorId, pdpOpenThirdParam.secAuthorId) && Intrinsics.areEqual(this.authorId, pdpOpenThirdParam.authorId) && Intrinsics.areEqual(this.followStatus, pdpOpenThirdParam.followStatus) && Intrinsics.areEqual(this.sourcePage, pdpOpenThirdParam.sourcePage) && Intrinsics.areEqual(this.pageName, pdpOpenThirdParam.pageName) && Intrinsics.areEqual(this.carrierType, pdpOpenThirdParam.carrierType) && Intrinsics.areEqual(this.adLogExtra, pdpOpenThirdParam.adLogExtra);
    }

    public int hashCode() {
        String str = this.orderUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.smallAppUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.openAppUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.promotionSource;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.promotionId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.productId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.itemId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.secAuthorId;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.authorId;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.followStatus;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.sourcePage;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.pageName;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.carrierType;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        ECAdLogExtra eCAdLogExtra = this.adLogExtra;
        return iHashCode13 + (eCAdLogExtra != null ? eCAdLogExtra.hashCode() : 0);
    }

    public String toString() {
        return "PdpOpenThirdParam(orderUrl=" + this.orderUrl + ", smallAppUrl=" + this.smallAppUrl + ", openAppUrl=" + this.openAppUrl + ", promotionSource=" + this.promotionSource + ", promotionId=" + this.promotionId + ", productId=" + this.productId + ", itemId=" + this.itemId + ", secAuthorId=" + this.secAuthorId + ", authorId=" + this.authorId + ", followStatus=" + this.followStatus + ", sourcePage=" + this.sourcePage + ", pageName=" + this.pageName + ", carrierType=" + this.carrierType + ", adLogExtra=" + this.adLogExtra + ')';
    }

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getCarrierType() {
        return this.carrierType;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getOpenAppUrl() {
        return this.openAppUrl;
    }

    public final String getOrderUrl() {
        return this.orderUrl;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final Long getPromotionSource() {
        return this.promotionSource;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSmallAppUrl() {
        return this.smallAppUrl;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public PdpOpenThirdParam() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public PdpOpenThirdParam(String str, String str2, String str3, Long l, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, String str11, ECAdLogExtra eCAdLogExtra) {
        this.orderUrl = str;
        this.smallAppUrl = str2;
        this.openAppUrl = str3;
        this.promotionSource = l;
        this.promotionId = str4;
        this.productId = str5;
        this.itemId = str6;
        this.secAuthorId = str7;
        this.authorId = str8;
        this.followStatus = num;
        this.sourcePage = str9;
        this.pageName = str10;
        this.carrierType = str11;
        this.adLogExtra = eCAdLogExtra;
    }
}
