package com.ss.android.ugc.aweme.enterprise.messagecard.model.product;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.video.enterchat.CoverUrl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ProductContent implements Serializable {

    @SerializedName("effective_min_price")
    public final String effectivePrice;

    @SerializedName("img")
    public final CoverUrl img;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("promotion_id")
    public final String promotionId;

    @SerializedName("recommend_remark")
    public final String recommendRemark;

    @SerializedName("schema")
    public final String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final ProductContent copy(String str, CoverUrl coverUrl, String str2, String str3, String str4, String str5, String str6) {
        return new ProductContent(str, coverUrl, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductContent)) {
            return false;
        }
        ProductContent productContent = (ProductContent) obj;
        return Intrinsics.areEqual(this.title, productContent.title) && Intrinsics.areEqual(this.img, productContent.img) && Intrinsics.areEqual(this.recommendRemark, productContent.recommendRemark) && Intrinsics.areEqual(this.productId, productContent.productId) && Intrinsics.areEqual(this.promotionId, productContent.promotionId) && Intrinsics.areEqual(this.effectivePrice, productContent.effectivePrice) && Intrinsics.areEqual(this.schema, productContent.schema);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CoverUrl coverUrl = this.img;
        int iHashCode2 = (iHashCode + (coverUrl == null ? 0 : coverUrl.hashCode())) * 31;
        String str2 = this.recommendRemark;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.promotionId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.effectivePrice;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.schema;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductContent(title=");
        sb.append(this.title);
        sb.append(", img=");
        sb.append(this.img);
        sb.append(", recommendRemark=");
        sb.append(this.recommendRemark);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", promotionId=");
        sb.append(this.promotionId);
        sb.append(", effectivePrice=");
        sb.append(this.effectivePrice);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEffectivePrice() {
        return this.effectivePrice;
    }

    public final CoverUrl getImg() {
        return this.img;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getRecommendRemark() {
        return this.recommendRemark;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public ProductContent() {
        this(null, null, null, null, null, null, null);
    }

    public ProductContent(String str, CoverUrl coverUrl, String str2, String str3, String str4, String str5, String str6) {
        this.title = str;
        this.img = coverUrl;
        this.recommendRemark = str2;
        this.productId = str3;
        this.promotionId = str4;
        this.effectivePrice = str5;
        this.schema = str6;
    }
}
