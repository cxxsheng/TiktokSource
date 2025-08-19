package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Product implements Serializable, Parcelable {
    public static final Parcelable.Creator<Product> CREATOR = new C445510HSg(Product.class);

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName("is_showing")
    public final boolean isShowing;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("origin_price")
    public final String originPrice;

    @SerializedName("price")
    public final String price;

    @SerializedName("product_name")
    public final String productName;

    public Product(Parcel parcel) {
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.isShowing = parcel.readByte() != 0;
        this.jumpUrl = parcel.readString();
        this.originPrice = parcel.readString();
        this.price = parcel.readString();
        this.productName = parcel.readString();
    }

    public final Object[] LIZ() {
        return new Object[]{this.cover, Boolean.valueOf(this.isShowing), this.jumpUrl, this.originPrice, this.price, this.productName};
    }

    public final Product copy(UrlModel cover, boolean z, String jumpUrl, String originPrice, String price, String productName) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(originPrice, "originPrice");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(productName, "productName");
        return new Product(cover, z, jumpUrl, originPrice, price, productName);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Product) {
            return CheckNpe.checkEqual(((Product) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Product:%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.cover, i);
        parcel.writeByte(this.isShowing ? (byte) 1 : (byte) 0);
        parcel.writeString(this.jumpUrl);
        parcel.writeString(this.originPrice);
        parcel.writeString(this.price);
        parcel.writeString(this.productName);
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getOriginPrice() {
        return this.originPrice;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final boolean isShowing() {
        return this.isShowing;
    }

    public Product(UrlModel cover, boolean z, String jumpUrl, String originPrice, String price, String productName) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(originPrice, "originPrice");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(productName, "productName");
        this.cover = cover;
        this.isShowing = z;
        this.jumpUrl = jumpUrl;
        this.originPrice = originPrice;
        this.price = price;
        this.productName = productName;
    }
}
