package com.bytedance.android.shopping.anchorv3.guessulike.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionMarketFloor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrice;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ItemCardProductStruct implements Serializable {

    @SerializedName("kol_id")
    public final String authorId;

    @SerializedName("commodity_type")
    public final String commodityType;

    @SerializedName("cover")
    public final ECUrlModel cover;

    @SerializedName("cover_recommend")
    public final ECUrlModel coverRecommend;

    @SerializedName("coupons")
    public final List<PromotionDiscountLabel> discountLabels;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final ProductExtra extra;

    @SerializedName("has_sec_kill")
    public final boolean hasSecKill;

    @SerializedName("is_hide_sales")
    public Boolean hideSales;

    @SerializedName("platform_text_activity")
    public final PromotionMarketFloor platformTextActivity;

    @SerializedName("price")
    public final PromotionProductPrice price;

    @SerializedName("product_icon")
    public final ECUrlModel productIcon;

    @SerializedName("icon_name")
    public final String productIconName;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("biz_kind")
    public final int productKind;

    @SerializedName("promotion_id")
    public final String promotionId;

    @SerializedName("recommend_info")
    public final String recommendInfo;

    @SerializedName("rec_reason")
    public final ItemCardRecommendReasonStruct recommendReason;

    @SerializedName("sales")
    public final Long sales;

    @SerializedName("sec_kol_id")
    public final String secAuthorId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public static final class ProductExtra implements Serializable {
        public final int insurance_commodity_flag;

        @SerializedName("cover_is_white_bg")
        public final Integer isWhiteBase;

        @SerializedName("similar_link")
        public final String similarLink;

        public final ProductExtra copy(int i, Integer num, String str) {
            return new ProductExtra(i, num, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProductExtra)) {
                return false;
            }
            ProductExtra productExtra = (ProductExtra) obj;
            return this.insurance_commodity_flag == productExtra.insurance_commodity_flag && Intrinsics.areEqual(this.isWhiteBase, productExtra.isWhiteBase) && Intrinsics.areEqual(this.similarLink, productExtra.similarLink);
        }

        public int hashCode() {
            int i = this.insurance_commodity_flag * 31;
            Integer num = this.isWhiteBase;
            int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.similarLink;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ProductExtra(insurance_commodity_flag=");
            sb.append(this.insurance_commodity_flag);
            sb.append(", isWhiteBase=");
            sb.append(this.isWhiteBase);
            sb.append(", similarLink=");
            sb.append(this.similarLink);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int getInsurance_commodity_flag() {
            return this.insurance_commodity_flag;
        }

        public final String getSimilarLink() {
            return this.similarLink;
        }

        public final Integer isWhiteBase() {
            return this.isWhiteBase;
        }

        public ProductExtra(int i, Integer num, String str) {
            this.insurance_commodity_flag = i;
            this.isWhiteBase = num;
            this.similarLink = str;
        }
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getCommodityType() {
        return this.commodityType;
    }

    public final ECUrlModel getCover() {
        return this.cover;
    }

    public final ECUrlModel getCoverRecommend() {
        return this.coverRecommend;
    }

    public final List<PromotionDiscountLabel> getDiscountLabels() {
        return this.discountLabels;
    }

    public final ProductExtra getExtra() {
        return this.extra;
    }

    public final boolean getHasSecKill() {
        return this.hasSecKill;
    }

    public final Boolean getHideSales() {
        return this.hideSales;
    }

    public final PromotionMarketFloor getPlatformTextActivity() {
        return this.platformTextActivity;
    }

    public final PromotionProductPrice getPrice() {
        return this.price;
    }

    public final ECUrlModel getProductIcon() {
        return this.productIcon;
    }

    public final String getProductIconName() {
        return this.productIconName;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final int getProductKind() {
        return this.productKind;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final ItemCardRecommendReasonStruct getRecommendReason() {
        return this.recommendReason;
    }

    public final Long getSales() {
        return this.sales;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setHideSales(Boolean bool) {
        this.hideSales = bool;
    }
}
