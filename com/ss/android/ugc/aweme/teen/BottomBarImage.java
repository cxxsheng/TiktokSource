package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class BottomBarImage implements Serializable, Parcelable {
    public static final Parcelable.Creator<BottomBarImage> CREATOR = new C445510HSg(BottomBarImage.class);

    @SerializedName("bottom")
    public final int bottom;

    @SerializedName("corner_radius")
    public final int cornerRadius;

    @SerializedName("has_layer")
    public final boolean hasLayer;

    @SerializedName("left")
    public final int left;

    @SerializedName("right")
    public final int right;

    @SerializedName("top")
    public final int top;

    @SerializedName("url_info")
    public final UrlModel urlInfo;

    public final BottomBarImage copy(int i, int i2, int i3, int i4, int i5, boolean z, UrlModel urlModel) {
        return new BottomBarImage(i, i2, i3, i4, i5, z, urlModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomBarImage)) {
            return false;
        }
        BottomBarImage bottomBarImage = (BottomBarImage) obj;
        return this.top == bottomBarImage.top && this.bottom == bottomBarImage.bottom && this.left == bottomBarImage.left && this.right == bottomBarImage.right && this.cornerRadius == bottomBarImage.cornerRadius && this.hasLayer == bottomBarImage.hasLayer && Intrinsics.areEqual(this.urlInfo, bottomBarImage.urlInfo);
    }

    public int hashCode() {
        int i = ((((((((((this.top * 31) + this.bottom) * 31) + this.left) * 31) + this.right) * 31) + this.cornerRadius) * 31) + (this.hasLayer ? 1231 : 1237)) * 31;
        UrlModel urlModel = this.urlInfo;
        return i + (urlModel == null ? 0 : urlModel.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarImage(top=");
        sb.append(this.top);
        sb.append(", bottom=");
        sb.append(this.bottom);
        sb.append(", left=");
        sb.append(this.left);
        sb.append(", right=");
        sb.append(this.right);
        sb.append(", cornerRadius=");
        sb.append(this.cornerRadius);
        sb.append(", hasLayer=");
        sb.append(this.hasLayer);
        sb.append(", urlInfo=");
        sb.append(this.urlInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.top);
        parcel.writeInt(this.bottom);
        parcel.writeInt(this.left);
        parcel.writeInt(this.right);
        parcel.writeInt(this.cornerRadius);
        parcel.writeByte(this.hasLayer ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.urlInfo, i);
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getCornerRadius() {
        return this.cornerRadius;
    }

    public final boolean getHasLayer() {
        return this.hasLayer;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getRight() {
        return this.right;
    }

    public final int getTop() {
        return this.top;
    }

    public final UrlModel getUrlInfo() {
        return this.urlInfo;
    }

    public BottomBarImage() {
        this(10, 10, 12, 4, 4, false, null);
    }

    public BottomBarImage(Parcel parcel) {
        boolean z;
        this(10, 10, 12, 4, 4, false, null);
        this.top = parcel.readInt();
        this.bottom = parcel.readInt();
        this.left = parcel.readInt();
        this.right = parcel.readInt();
        this.cornerRadius = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasLayer = z;
        this.urlInfo = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public BottomBarImage(int i, int i2, int i3, int i4, int i5, boolean z, UrlModel urlModel) {
        this.top = i;
        this.bottom = i2;
        this.left = i3;
        this.right = i4;
        this.cornerRadius = i5;
        this.hasLayer = z;
        this.urlInfo = urlModel;
    }
}
