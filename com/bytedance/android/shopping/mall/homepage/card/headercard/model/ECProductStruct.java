package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import X.C0N4K;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECProductStruct {

    @SerializedName("brand_name")
    public final String brandName;

    @SerializedName("campaign_info")
    public final CampaignInfo campaignInfo;

    @SerializedName("cover")
    public final Object cover;

    @SerializedName("cover_white_bg")
    public final Object coverWhiteBg;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra extra;
    public Map<String, String> extraInfo;

    @SerializedName("link")
    public final String link;

    @SerializedName("price")
    public final PriceStruct price;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("recommend_info")
    public final String recommendInfo;

    @SerializedName("sales")
    public final Integer sales;

    @SerializedName("shop")
    public final Shop shop;

    @SerializedName("shop_id")
    public final String shopId;

    @SerializedName("tags")
    public final List<TagInfo> tags;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;
    public Integer type;
    public String wysiwygParam;

    public final ECProductStruct copy(String str, Object obj, Object obj2, String str2, Integer num, PriceStruct priceStruct, String str3, CampaignInfo campaignInfo, String str4, String str5, Shop shop, Extra extra, String str6, List<TagInfo> list, Integer num2, String str7, Map<String, String> map) {
        return new ECProductStruct(str, obj, obj2, str2, num, priceStruct, str3, campaignInfo, str4, str5, shop, extra, str6, list, num2, str7, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECProductStruct)) {
            return false;
        }
        ECProductStruct eCProductStruct = (ECProductStruct) obj;
        return Intrinsics.areEqual(this.productId, eCProductStruct.productId) && Intrinsics.areEqual(this.cover, eCProductStruct.cover) && Intrinsics.areEqual(this.coverWhiteBg, eCProductStruct.coverWhiteBg) && Intrinsics.areEqual(this.title, eCProductStruct.title) && Intrinsics.areEqual(this.sales, eCProductStruct.sales) && Intrinsics.areEqual(this.price, eCProductStruct.price) && Intrinsics.areEqual(this.brandName, eCProductStruct.brandName) && Intrinsics.areEqual(this.campaignInfo, eCProductStruct.campaignInfo) && Intrinsics.areEqual(this.shopId, eCProductStruct.shopId) && Intrinsics.areEqual(this.link, eCProductStruct.link) && Intrinsics.areEqual(this.shop, eCProductStruct.shop) && Intrinsics.areEqual(this.extra, eCProductStruct.extra) && Intrinsics.areEqual(this.recommendInfo, eCProductStruct.recommendInfo) && Intrinsics.areEqual(this.tags, eCProductStruct.tags) && Intrinsics.areEqual(this.type, eCProductStruct.type) && Intrinsics.areEqual(this.wysiwygParam, eCProductStruct.wysiwygParam) && Intrinsics.areEqual(this.extraInfo, eCProductStruct.extraInfo);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.cover;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.coverWhiteBg;
        int iHashCode3 = (iHashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.sales;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        PriceStruct priceStruct = this.price;
        int iHashCode6 = (iHashCode5 + (priceStruct == null ? 0 : priceStruct.hashCode())) * 31;
        String str3 = this.brandName;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CampaignInfo campaignInfo = this.campaignInfo;
        int iHashCode8 = (iHashCode7 + (campaignInfo == null ? 0 : campaignInfo.hashCode())) * 31;
        String str4 = this.shopId;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.link;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Shop shop = this.shop;
        int iHashCode11 = (iHashCode10 + (shop == null ? 0 : shop.hashCode())) * 31;
        Extra extra = this.extra;
        int iHashCode12 = (iHashCode11 + (extra == null ? 0 : extra.hashCode())) * 31;
        String str6 = this.recommendInfo;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<TagInfo> list = this.tags;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.type;
        int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str7 = this.wysiwygParam;
        int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, String> map = this.extraInfo;
        return iHashCode16 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "ECProductStruct(productId=" + this.productId + ", cover=" + this.cover + ", coverWhiteBg=" + this.coverWhiteBg + ", title=" + this.title + ", sales=" + this.sales + ", price=" + this.price + ", brandName=" + this.brandName + ", campaignInfo=" + this.campaignInfo + ", shopId=" + this.shopId + ", link=" + this.link + ", shop=" + this.shop + ", extra=" + this.extra + ", recommendInfo=" + this.recommendInfo + ", tags=" + this.tags + ", type=" + this.type + ", wysiwygParam=" + this.wysiwygParam + ", extraInfo=" + this.extraInfo + ')';
    }

    public static final class Extra {

        @SerializedName("mall_category_channel_first_vertical")
        public final String mallCategoryChannelFirstVertical;

        @SerializedName("mall_category_channel_third_vertical")
        public final String mallCategoryChannelThirdVertical;

        @SerializedName("n_yuan_m_piece")
        public final String nYuanMPiece;

        @SerializedName("product_activity_type")
        public final Integer productActivityType;

        @SerializedName("resource_id")
        public final String resourceId;

        @SerializedName("use_new_channel")
        public final Integer useNewChannel;

        public final Extra copy(Integer num, String str, String str2, String str3, Integer num2, String str4) {
            return new Extra(num, str, str2, str3, num2, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Extra)) {
                return false;
            }
            Extra extra = (Extra) obj;
            return Intrinsics.areEqual(this.useNewChannel, extra.useNewChannel) && Intrinsics.areEqual(this.resourceId, extra.resourceId) && Intrinsics.areEqual(this.mallCategoryChannelFirstVertical, extra.mallCategoryChannelFirstVertical) && Intrinsics.areEqual(this.mallCategoryChannelThirdVertical, extra.mallCategoryChannelThirdVertical) && Intrinsics.areEqual(this.productActivityType, extra.productActivityType) && Intrinsics.areEqual(this.nYuanMPiece, extra.nYuanMPiece);
        }

        public int hashCode() {
            Integer num = this.useNewChannel;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.resourceId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.mallCategoryChannelFirstVertical;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.mallCategoryChannelThirdVertical;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num2 = this.productActivityType;
            int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str4 = this.nYuanMPiece;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Extra(useNewChannel=");
            sb.append(this.useNewChannel);
            sb.append(", resourceId=");
            sb.append(this.resourceId);
            sb.append(", mallCategoryChannelFirstVertical=");
            sb.append(this.mallCategoryChannelFirstVertical);
            sb.append(", mallCategoryChannelThirdVertical=");
            sb.append(this.mallCategoryChannelThirdVertical);
            sb.append(", productActivityType=");
            sb.append(this.productActivityType);
            sb.append(", nYuanMPiece=");
            sb.append(this.nYuanMPiece);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getMallCategoryChannelFirstVertical() {
            return this.mallCategoryChannelFirstVertical;
        }

        public final String getMallCategoryChannelThirdVertical() {
            return this.mallCategoryChannelThirdVertical;
        }

        public final String getNYuanMPiece() {
            return this.nYuanMPiece;
        }

        public final Integer getProductActivityType() {
            return this.productActivityType;
        }

        public final String getResourceId() {
            return this.resourceId;
        }

        public final Integer getUseNewChannel() {
            return this.useNewChannel;
        }

        public Extra() {
            this(null, null, null, null, null, null);
        }

        public Extra(Integer num, String str, String str2, String str3, Integer num2, String str4) {
            this.useNewChannel = num;
            this.resourceId = str;
            this.mallCategoryChannelFirstVertical = str2;
            this.mallCategoryChannelThirdVertical = str3;
            this.productActivityType = num2;
            this.nYuanMPiece = str4;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ProductExtraActivityType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ProductExtraActivityType[] $VALUES;
        public static final ProductExtraActivityType NORMAL_PRODUCT = new ProductExtraActivityType("NORMAL_PRODUCT", 0, 0);
        public final int value;

        public static final /* synthetic */ ProductExtraActivityType[] $values() {
            return new ProductExtraActivityType[]{NORMAL_PRODUCT};
        }

        public static EnumEntries<ProductExtraActivityType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ProductExtraActivityType[] values() {
            return (ProductExtraActivityType[]) $VALUES.clone();
        }

        static {
            ProductExtraActivityType[] productExtraActivityTypeArr$values = $values();
            $VALUES = productExtraActivityTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(productExtraActivityTypeArr$values);
        }

        public static ProductExtraActivityType valueOf(String str) {
            return (ProductExtraActivityType) Enum.valueOf(ProductExtraActivityType.class, str);
        }

        public ProductExtraActivityType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SecKillProductCampaignType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SecKillProductCampaignType[] $VALUES;
        public final int value;
        public static final SecKillProductCampaignType SECKILL = new SecKillProductCampaignType("SECKILL", 0, 1);
        public static final SecKillProductCampaignType PREORDER = new SecKillProductCampaignType("PREORDER", 1, 2);
        public static final SecKillProductCampaignType DRAW = new SecKillProductCampaignType("DRAW", 2, 3);

        public static final /* synthetic */ SecKillProductCampaignType[] $values() {
            return new SecKillProductCampaignType[]{SECKILL, PREORDER, DRAW};
        }

        public static EnumEntries<SecKillProductCampaignType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static SecKillProductCampaignType[] values() {
            return (SecKillProductCampaignType[]) $VALUES.clone();
        }

        static {
            SecKillProductCampaignType[] secKillProductCampaignTypeArr$values = $values();
            $VALUES = secKillProductCampaignTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(secKillProductCampaignTypeArr$values);
        }

        public static SecKillProductCampaignType valueOf(String str) {
            return (SecKillProductCampaignType) Enum.valueOf(SecKillProductCampaignType.class, str);
        }

        public SecKillProductCampaignType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final CampaignInfo getCampaignInfo() {
        return this.campaignInfo;
    }

    public final Object getCover() {
        return this.cover;
    }

    public final Object getCoverWhiteBg() {
        return this.coverWhiteBg;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final String getLink() {
        return this.link;
    }

    public final PriceStruct getPrice() {
        return this.price;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final Integer getSales() {
        return this.sales;
    }

    public final Shop getShop() {
        return this.shop;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final List<TagInfo> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getWysiwygParam() {
        return this.wysiwygParam;
    }

    public ECProductStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final String getCoverUrl() {
        String strLIZ = C0N4K.LIZ(this.coverWhiteBg);
        if (strLIZ != null && strLIZ.length() != 0) {
            return strLIZ;
        }
        String strLIZ2 = C0N4K.LIZ(this.cover);
        if (strLIZ2 != null && strLIZ2.length() != 0) {
            return strLIZ2;
        }
        return null;
    }

    public final boolean productIsActivity() {
        Extra extra = this.extra;
        if (extra != null && extra.getProductActivityType() != null) {
            Integer productActivityType = this.extra.getProductActivityType();
            int value = ProductExtraActivityType.NORMAL_PRODUCT.getValue();
            if (productActivityType == null || productActivityType.intValue() != value) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void setExtraInfo(Map<String, String> map) {
        this.extraInfo = map;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setWysiwygParam(String str) {
        this.wysiwygParam = str;
    }

    public ECProductStruct(String str, Object obj, Object obj2, String str2, Integer num, PriceStruct priceStruct, String str3, CampaignInfo campaignInfo, String str4, String str5, Shop shop, Extra extra, String str6, List<TagInfo> list, Integer num2, String str7, Map<String, String> map) {
        this.productId = str;
        this.cover = obj;
        this.coverWhiteBg = obj2;
        this.title = str2;
        this.sales = num;
        this.price = priceStruct;
        this.brandName = str3;
        this.campaignInfo = campaignInfo;
        this.shopId = str4;
        this.link = str5;
        this.shop = shop;
        this.extra = extra;
        this.recommendInfo = str6;
        this.tags = list;
        this.type = num2;
        this.wysiwygParam = str7;
        this.extraInfo = map;
    }
}
