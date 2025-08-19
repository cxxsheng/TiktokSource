package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RoomInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<RoomInfo> CREATOR = new C445510HSg(RoomInfo.class);

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("product_info")
    public final ProductInfo productInfo;

    @SerializedName("style")
    public final int style;

    public RoomInfo(Parcel parcel) {
        this.jumpUrl = parcel.readString();
        this.productInfo = (ProductInfo) parcel.readParcelable(ProductInfo.class.getClassLoader());
        this.style = parcel.readInt();
    }

    public final Object[] LIZ() {
        return new Object[]{this.jumpUrl, this.productInfo, Integer.valueOf(this.style)};
    }

    public final RoomInfo copy(String jumpUrl, ProductInfo productInfo, int i) {
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        return new RoomInfo(jumpUrl, productInfo, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RoomInfo) {
            return CheckNpe.checkEqual(((RoomInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RoomInfo:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.jumpUrl);
        parcel.writeParcelable(this.productInfo, i);
        parcel.writeInt(this.style);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final ProductInfo getProductInfo() {
        return this.productInfo;
    }

    public final int getStyle() {
        return this.style;
    }

    public RoomInfo(String jumpUrl, ProductInfo productInfo, int i) {
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        this.jumpUrl = jumpUrl;
        this.productInfo = productInfo;
        this.style = i;
    }
}
