package com.ixigua.create.publish.video.coverpick.other.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ixigua.create.publish.video.coverpick.other.entity.ImageInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ImageInfo implements Parcelable {
    public static final Parcelable.Creator<ImageInfo> CREATOR = new Parcelable.Creator<ImageInfo>() { // from class: X.0w40
        @Override // android.os.Parcelable.Creator
        public final ImageInfo[] newArray(int i) {
            return new ImageInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageInfo(parcel.readInt(), parcel.readInt(), parcel.readString());
        }
    };

    @SerializedName("image_width")
    public final int a;

    @SerializedName("image_height")
    public final int b;

    @SerializedName("image_format")
    public final String c;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), this.c};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageInfo) {
            return CheckNpe.checkEqual(((ImageInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageInfo:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeString(this.c);
    }

    public ImageInfo() {
        this(0, 0, "");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ImageInfo(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i = parcel.readInt();
        int i2 = parcel.readInt();
        String string = parcel.readString();
        this(i, i2, string == null ? "" : string);
    }

    public ImageInfo(int i, int i2, String imageFormat) {
        Intrinsics.checkNotNullParameter(imageFormat, "imageFormat");
        this.a = i;
        this.b = i2;
        this.c = imageFormat;
    }
}
