package com.ss.android.ugc.aweme.collection;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CollectionGood implements Serializable {

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("favorite_count")
    public Long favoriteCount;

    @SerializedName("groupon_info")
    public CollectionGrouponInfo grouponInfo;

    @SerializedName("item_type")
    public Integer itemType;

    @SerializedName("meta_param")
    public String metaParam;

    @SerializedName("on_sale")
    public boolean onSale;

    @SerializedName("price")
    public Integer price;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("promotion_id")
    public String promotionId;

    @SerializedName("promotion_source")
    public String promotionSource;

    @SerializedName("schema")
    public String schema;

    @SerializedName("score")
    public Integer score;

    @SerializedName("sec_author_id")
    public String secAuthorId;

    @SerializedName("seed_info")
    public WillingListItemSeed seedInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final CollectionGood copy(String str, String str2, String str3, String str4, String str5, UrlModel urlModel, Integer num, Long l, boolean z, String str6, String str7, String str8, Integer num2, Integer num3, WillingListItemSeed willingListItemSeed, CollectionGrouponInfo collectionGrouponInfo) {
        return new CollectionGood(str, str2, str3, str4, str5, urlModel, num, l, z, str6, str7, str8, num2, num3, willingListItemSeed, collectionGrouponInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionGood)) {
            return false;
        }
        CollectionGood collectionGood = (CollectionGood) obj;
        return Intrinsics.areEqual(this.promotionId, collectionGood.promotionId) && Intrinsics.areEqual(this.productId, collectionGood.productId) && Intrinsics.areEqual(this.authorId, collectionGood.authorId) && Intrinsics.areEqual(this.secAuthorId, collectionGood.secAuthorId) && Intrinsics.areEqual(this.title, collectionGood.title) && Intrinsics.areEqual(this.cover, collectionGood.cover) && Intrinsics.areEqual(this.price, collectionGood.price) && Intrinsics.areEqual(this.favoriteCount, collectionGood.favoriteCount) && this.onSale == collectionGood.onSale && Intrinsics.areEqual(this.schema, collectionGood.schema) && Intrinsics.areEqual(this.promotionSource, collectionGood.promotionSource) && Intrinsics.areEqual(this.metaParam, collectionGood.metaParam) && Intrinsics.areEqual(this.score, collectionGood.score) && Intrinsics.areEqual(this.itemType, collectionGood.itemType) && Intrinsics.areEqual(this.seedInfo, collectionGood.seedInfo) && Intrinsics.areEqual(this.grouponInfo, collectionGood.grouponInfo);
    }

    public int hashCode() {
        String str = this.promotionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secAuthorId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UrlModel urlModel = this.cover;
        int iHashCode6 = (iHashCode5 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Integer num = this.price;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.favoriteCount;
        int iHashCode8 = (((iHashCode7 + (l == null ? 0 : l.hashCode())) * 31) + (this.onSale ? 1231 : 1237)) * 31;
        String str6 = this.schema;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.promotionSource;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.metaParam;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num2 = this.score;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.itemType;
        int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        WillingListItemSeed willingListItemSeed = this.seedInfo;
        int iHashCode14 = (iHashCode13 + (willingListItemSeed == null ? 0 : willingListItemSeed.hashCode())) * 31;
        CollectionGrouponInfo collectionGrouponInfo = this.grouponInfo;
        return iHashCode14 + (collectionGrouponInfo != null ? collectionGrouponInfo.hashCode() : 0);
    }

    public String toString() {
        return "CollectionGood(promotionId=" + this.promotionId + ", productId=" + this.productId + ", authorId=" + this.authorId + ", secAuthorId=" + this.secAuthorId + ", title=" + this.title + ", cover=" + this.cover + ", price=" + this.price + ", favoriteCount=" + this.favoriteCount + ", onSale=" + this.onSale + ", schema=" + this.schema + ", promotionSource=" + this.promotionSource + ", metaParam=" + this.metaParam + ", score=" + this.score + ", itemType=" + this.itemType + ", seedInfo=" + this.seedInfo + ", grouponInfo=" + this.grouponInfo + ')';
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final Long getFavoriteCount() {
        return this.favoriteCount;
    }

    public final CollectionGrouponInfo getGrouponInfo() {
        return this.grouponInfo;
    }

    public final Integer getItemType() {
        return this.itemType;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final boolean getOnSale() {
        return this.onSale;
    }

    public final Integer getPrice() {
        return this.price;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getPromotionSource() {
        return this.promotionSource;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getScore() {
        return this.score;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final WillingListItemSeed getSeedInfo() {
        return this.seedInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public CollectionGood() {
        this(null, null, null, null, null, null, null, null, true, null, null, null, null, null, null, null);
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setFavoriteCount(Long l) {
        this.favoriteCount = l;
    }

    public final void setGrouponInfo(CollectionGrouponInfo collectionGrouponInfo) {
        this.grouponInfo = collectionGrouponInfo;
    }

    public final void setItemType(Integer num) {
        this.itemType = num;
    }

    public final void setMetaParam(String str) {
        this.metaParam = str;
    }

    public final void setOnSale(boolean z) {
        this.onSale = z;
    }

    public final void setPrice(Integer num) {
        this.price = num;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setPromotionSource(String str) {
        this.promotionSource = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setScore(Integer num) {
        this.score = num;
    }

    public final void setSecAuthorId(String str) {
        this.secAuthorId = str;
    }

    public final void setSeedInfo(WillingListItemSeed willingListItemSeed) {
        this.seedInfo = willingListItemSeed;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public CollectionGood(String str, String str2, String str3, String str4, String str5, UrlModel urlModel, Integer num, Long l, boolean z, String str6, String str7, String str8, Integer num2, Integer num3, WillingListItemSeed willingListItemSeed, CollectionGrouponInfo collectionGrouponInfo) {
        this.promotionId = str;
        this.productId = str2;
        this.authorId = str3;
        this.secAuthorId = str4;
        this.title = str5;
        this.cover = urlModel;
        this.price = num;
        this.favoriteCount = l;
        this.onSale = z;
        this.schema = str6;
        this.promotionSource = str7;
        this.metaParam = str8;
        this.score = num2;
        this.itemType = num3;
        this.seedInfo = willingListItemSeed;
        this.grouponInfo = collectionGrouponInfo;
    }
}
