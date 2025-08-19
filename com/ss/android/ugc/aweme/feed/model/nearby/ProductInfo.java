package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ProductInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProductInfo> CREATOR = new C445510HSg(ProductInfo.class);

    @SerializedName("products")
    public final List<Product> products;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public ProductInfo(Parcel parcel) {
        this.products = parcel.createTypedArrayList(Product.CREATOR);
        this.title = parcel.readString();
    }

    public final Object[] LIZ() {
        return new Object[]{this.products, this.title};
    }

    public final ProductInfo copy(List<Product> products, String title) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(title, "title");
        return new ProductInfo(products, title);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProductInfo) {
            return CheckNpe.checkEqual(((ProductInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ProductInfo:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.products);
        parcel.writeString(this.title);
    }

    public final List<Product> getProducts() {
        return this.products;
    }

    public final String getTitle() {
        return this.title;
    }

    public ProductInfo(List<Product> products, String title) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(title, "title");
        this.products = products;
        this.title = title;
    }
}
