package com.ss.android.ugc.aweme.feed.model.productcard;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public final class ProductCard implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProductCard> CREATOR = new C445510HSg(ProductCard.class);

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("desc")
    public String desc;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra extra;

    @SerializedName("id")
    public String id;

    @SerializedName("kol_id")
    public String kolId;

    @SerializedName("link")
    public String link;

    @SerializedName("price")
    public ProductPrice priceModel;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("promotion_id")
    public String promotionId;

    @SerializedName("promotion_source")
    public long promotionSource;

    @SerializedName("sec_kol_id")
    public String secKolId;

    @SerializedName("sec_shop_id")
    public String secShopId;

    @SerializedName("share_link")
    public String shareLink;

    @SerializedName("tags")
    public List<Tag> tags;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("visitor_count")
    public int visitorCount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.productId);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeParcelable(this.cover, i);
        parcel.writeParcelable(this.priceModel, i);
        parcel.writeTypedList(this.tags);
        parcel.writeString(this.link);
        parcel.writeString(this.promotionId);
        parcel.writeString(this.kolId);
        parcel.writeString(this.secKolId);
        parcel.writeString(this.secShopId);
        parcel.writeParcelable(this.extra, i);
        parcel.writeInt(this.visitorCount);
        parcel.writeLong(this.promotionSource);
        parcel.writeString(this.shareLink);
    }

    public ProductCard() {
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final String getId() {
        return this.id;
    }

    public final String getKolId() {
        return this.kolId;
    }

    public final String getLink() {
        return this.link;
    }

    public final ProductPrice getPriceModel() {
        return this.priceModel;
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

    public final String getSecKolId() {
        return this.secKolId;
    }

    public final String getSecShopId() {
        return this.secShopId;
    }

    public final String getShareLink() {
        return this.shareLink;
    }

    public final List<Tag> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVisitorCount() {
        return this.visitorCount;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setExtra(Extra extra) {
        this.extra = extra;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setKolId(String str) {
        this.kolId = str;
    }

    public final void setLink(String str) {
        this.link = str;
    }

    public final void setPriceModel(ProductPrice productPrice) {
        this.priceModel = productPrice;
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

    public final void setSecKolId(String str) {
        this.secKolId = str;
    }

    public final void setSecShopId(String str) {
        this.secShopId = str;
    }

    public final void setShareLink(String str) {
        this.shareLink = str;
    }

    public final void setTags(List<Tag> list) {
        this.tags = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVisitorCount(int i) {
        this.visitorCount = i;
    }

    public ProductCard(Parcel parcel) {
        this.id = parcel.readString();
        this.productId = parcel.readString();
        this.title = parcel.readString();
        this.desc = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.priceModel = (ProductPrice) parcel.readParcelable(ProductPrice.class.getClassLoader());
        this.tags = parcel.createTypedArrayList(Tag.CREATOR);
        this.link = parcel.readString();
        this.promotionId = parcel.readString();
        this.kolId = parcel.readString();
        this.secKolId = parcel.readString();
        this.secShopId = parcel.readString();
        this.extra = (Extra) parcel.readParcelable(Extra.class.getClassLoader());
        this.visitorCount = parcel.readInt();
        this.promotionSource = parcel.readLong();
        this.shareLink = parcel.readString();
    }
}
