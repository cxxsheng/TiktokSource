package com.ss.android.ugc.aweme.infoSticker.customsticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.infoSticker.customsticker.model.CustomStickerExtra;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CustomStickerExtra implements Parcelable {
    public static final Parcelable.Creator<CustomStickerExtra> CREATOR = new Parcelable.Creator<CustomStickerExtra>() { // from class: X.0RMD
        @Override // android.os.Parcelable.Creator
        public final CustomStickerExtra[] newArray(int i) {
            return new CustomStickerExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CustomStickerExtra createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CustomStickerExtra(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("upload_gif_count")
    public final int gifCountLimit;

    @SerializedName("upload_image_max")
    public final int gifSizeLimit;

    @SerializedName("image_input_height")
    public final int uploadHeightLimit;

    @SerializedName("image_input_width")
    public final int uploadWidthLimit;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.gifSizeLimit), Integer.valueOf(this.gifCountLimit), Integer.valueOf(this.uploadWidthLimit), Integer.valueOf(this.uploadHeightLimit)};
    }

    public final CustomStickerExtra copy(int i, int i2, int i3, int i4) {
        return new CustomStickerExtra(i, i2, i3, i4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CustomStickerExtra) {
            return CheckNpe.checkEqual(((CustomStickerExtra) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CustomStickerExtra:%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.gifSizeLimit);
        dest.writeInt(this.gifCountLimit);
        dest.writeInt(this.uploadWidthLimit);
        dest.writeInt(this.uploadHeightLimit);
    }

    public final int getGifCountLimit() {
        return this.gifCountLimit;
    }

    public final int getGifSizeLimit() {
        return this.gifSizeLimit;
    }

    public final int getUploadHeightLimit() {
        return this.uploadHeightLimit;
    }

    public final int getUploadWidthLimit() {
        return this.uploadWidthLimit;
    }

    public CustomStickerExtra(int i, int i2, int i3, int i4) {
        this.gifSizeLimit = i;
        this.gifCountLimit = i2;
        this.uploadWidthLimit = i3;
        this.uploadHeightLimit = i4;
    }
}
