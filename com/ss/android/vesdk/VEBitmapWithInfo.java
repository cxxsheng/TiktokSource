package com.ss.android.vesdk;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.vesdk.VEBitmapWithInfo;

/* loaded from: classes30.dex */
public class VEBitmapWithInfo implements Parcelable {
    public static final Parcelable.Creator<VEBitmapWithInfo> CREATOR = new Parcelable.Creator<VEBitmapWithInfo>() { // from class: X.0vgX
        @Override // android.os.Parcelable.Creator
        public final VEBitmapWithInfo[] newArray(int i) {
            return new VEBitmapWithInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEBitmapWithInfo createFromParcel(Parcel parcel) {
            return new VEBitmapWithInfo(parcel);
        }
    };
    public Bitmap bitmap;
    public int colorPrimary;
    public int colorSpace;
    public int colorTransfer;

    public enum COLOR_TYPE {
        UNKNOWN,
        BT601,
        BT709,
        BT2020_PQ,
        BT2020_HLG
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VEBitmapWithInfo(Bitmap bitmap) {
        this.bitmap = bitmap;
        COLOR_TYPE color_type = COLOR_TYPE.UNKNOWN;
        this.colorSpace = color_type.ordinal();
        this.colorPrimary = color_type.ordinal();
        this.colorTransfer = color_type.ordinal();
    }

    public VEBitmapWithInfo(Parcel parcel) {
        this.colorSpace = parcel.readInt();
        this.colorPrimary = parcel.readInt();
        this.colorTransfer = parcel.readInt();
        this.bitmap = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.colorSpace);
        parcel.writeInt(this.colorPrimary);
        parcel.writeInt(this.colorTransfer);
        parcel.writeParcelable(this.bitmap, i);
    }

    public void setColorInfo(int i, int i2, int i3) {
        this.colorSpace = i;
        this.colorPrimary = i2;
        this.colorTransfer = i3;
    }

    public VEBitmapWithInfo(Bitmap bitmap, int i, int i2, int i3) {
        this.bitmap = bitmap;
        this.colorSpace = i;
        this.colorPrimary = i2;
        this.colorTransfer = i3;
    }
}
