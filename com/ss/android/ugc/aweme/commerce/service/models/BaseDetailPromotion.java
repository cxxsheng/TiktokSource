package com.ss.android.ugc.aweme.commerce.service.models;

import X.C1029840cnT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.model.PromotionVisitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes18.dex */
public class BaseDetailPromotion implements Serializable {
    public static final C1029840cnT Companion = new Object() { // from class: X.0cnT
    };

    @SerializedName("brand_icon")
    public UrlModel brandIcon;

    @SerializedName("buy_button")
    public CommerceButton buyBtn;

    @SerializedName("elastic_type")
    public int elasticType;

    @SerializedName("open_app_url")
    public String jumpToAppUrl;

    @SerializedName("market_price")
    public Integer marketPrice;

    @SerializedName("max_price")
    public Integer maxPrice;

    @SerializedName("min_price")
    public int minPrice;

    @SerializedName("price")
    public int price;

    @SerializedName("small_app_url")
    public String smallAppUrl;

    @SerializedName("tags")
    public List<String> tags;

    @SerializedName("taobao")
    public TaoBao taobao;

    @SerializedName("toutiao")
    public PromotionToutiao toutiao;

    @SerializedName("visitor")
    public PromotionVisitor visitor;

    @SerializedName("promotion_id")
    public String promotionId = "";

    @SerializedName("product_id")
    public String productId = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("detail_url")
    public String detailUrl = "";

    @SerializedName("elastic_title")
    public String elasticTitle = "";

    @SerializedName("elastic_introduction")
    public String elasticIntroduction = "";

    @SerializedName("status")
    public int status = 2;

    @SerializedName("promotion_source")
    public long promotionSource = SourceType.UNKNOWN.getType();

    @SerializedName("sales")
    public int sales = -1;

    @SerializedName("images")
    public List<? extends UrlModel> images = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("elastic_images")
    public List<? extends UrlModel> elasticImages = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("label")
    public List<String> labels = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("goods_source")
    public String goodsSource = "";
    public final long commodityType = this.promotionSource;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SourceType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SourceType[] $VALUES;
        public static final SourceType EASY_GO;
        public static final SourceType EASY_GO_SELECTED;
        public static final SourceType GAME;
        public static final SourceType JINGDONG;
        public static final SourceType KAOLA;
        public static final SourceType TAOBAO;
        public static final SourceType TAOBAO_COMMAND;
        public static final SourceType TAOBAO_PHONE;
        public static final SourceType UNKNOWN;
        public static final SourceType XIAO_DIAN;
        public final long type;

        public static EnumEntries<SourceType> getEntries() {
            return $ENTRIES;
        }

        public final long getType() {
            return this.type;
        }

        public static SourceType[] values() {
            return (SourceType[]) $VALUES.clone();
        }

        static {
            SourceType sourceType = new SourceType("TAOBAO", 0, 1L);
            TAOBAO = sourceType;
            SourceType sourceType2 = new SourceType("GAME", 1, 2L);
            GAME = sourceType2;
            SourceType sourceType3 = new SourceType("EASY_GO", 2, 3L);
            EASY_GO = sourceType3;
            SourceType sourceType4 = new SourceType("EASY_GO_SELECTED", 3, 4L);
            EASY_GO_SELECTED = sourceType4;
            SourceType sourceType5 = new SourceType("TAOBAO_PHONE", 4, 5L);
            TAOBAO_PHONE = sourceType5;
            SourceType sourceType6 = new SourceType("XIAO_DIAN", 5, 6L);
            XIAO_DIAN = sourceType6;
            SourceType sourceType7 = new SourceType("TAOBAO_COMMAND", 6, 7L);
            TAOBAO_COMMAND = sourceType7;
            SourceType sourceType8 = new SourceType("JINGDONG", 7, 8L);
            JINGDONG = sourceType8;
            SourceType sourceType9 = new SourceType("KAOLA", 8, 9L);
            KAOLA = sourceType9;
            SourceType sourceType10 = new SourceType("UNKNOWN", 9, -1L);
            UNKNOWN = sourceType10;
            SourceType[] sourceTypeArr = {sourceType, sourceType2, sourceType3, sourceType4, sourceType5, sourceType6, sourceType7, sourceType8, sourceType9, sourceType10};
            $VALUES = sourceTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sourceTypeArr);
        }

        public static SourceType valueOf(String str) {
            return (SourceType) Enum.valueOf(SourceType.class, str);
        }

        public SourceType(String str, int i, long j) {
            this.type = j;
        }
    }

    public final UrlModel getBrandIcon() {
        return this.brandIcon;
    }

    public final CommerceButton getBuyBtn() {
        return this.buyBtn;
    }

    public final long getCommodityType() {
        return this.commodityType;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public final List<UrlModel> getElasticImages() {
        return this.elasticImages;
    }

    public final String getElasticIntroduction() {
        return this.elasticIntroduction;
    }

    public final String getElasticTitle() {
        return this.elasticTitle;
    }

    public final int getElasticType() {
        return this.elasticType;
    }

    public final String getGoodsSource() {
        return this.goodsSource;
    }

    public final List<UrlModel> getImages() {
        return this.images;
    }

    public final String getJumpToAppUrl() {
        return this.jumpToAppUrl;
    }

    public final List<String> getLabels() {
        return this.labels;
    }

    public final Integer getMarketPrice() {
        return this.marketPrice;
    }

    public final Integer getMaxPrice() {
        return this.maxPrice;
    }

    public final int getMinPrice() {
        return this.minPrice;
    }

    public final int getPrice() {
        return this.price;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final long getPromotionSource() {
        return this.promotionSource;
    }

    public final int getSales() {
        return this.sales;
    }

    public final String getSmallAppUrl() {
        return this.smallAppUrl;
    }

    public final int getStatus() {
        return this.status;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final TaoBao getTaobao() {
        return this.taobao;
    }

    public final String getTitle() {
        return this.title;
    }

    public final PromotionToutiao getToutiao() {
        return this.toutiao;
    }

    public final PromotionVisitor getVisitor() {
        return this.visitor;
    }

    public final void setBrandIcon(UrlModel urlModel) {
        this.brandIcon = urlModel;
    }

    public final void setBuyBtn(CommerceButton commerceButton) {
        this.buyBtn = commerceButton;
    }

    public final void setDetailUrl(String str) {
        this.detailUrl = str;
    }

    public final void setElasticImages(List<? extends UrlModel> list) {
        this.elasticImages = list;
    }

    public final void setElasticIntroduction(String str) {
        this.elasticIntroduction = str;
    }

    public final void setElasticTitle(String str) {
        this.elasticTitle = str;
    }

    public final void setElasticType(int i) {
        this.elasticType = i;
    }

    public final void setGoodsSource(String str) {
        this.goodsSource = str;
    }

    public final void setImages(List<? extends UrlModel> list) {
        this.images = list;
    }

    public final void setJumpToAppUrl(String str) {
        this.jumpToAppUrl = str;
    }

    public final void setLabels(List<String> list) {
        this.labels = list;
    }

    public final void setMarketPrice(Integer num) {
        this.marketPrice = num;
    }

    public final void setMaxPrice(Integer num) {
        this.maxPrice = num;
    }

    public final void setMinPrice(int i) {
        this.minPrice = i;
    }

    public final void setPrice(int i) {
        this.price = i;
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

    public final void setSales(int i) {
        this.sales = i;
    }

    public final void setSmallAppUrl(String str) {
        this.smallAppUrl = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setTaobao(TaoBao taoBao) {
        this.taobao = taoBao;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setToutiao(PromotionToutiao promotionToutiao) {
        this.toutiao = promotionToutiao;
    }

    public final void setVisitor(PromotionVisitor promotionVisitor) {
        this.visitor = promotionVisitor;
    }
}
