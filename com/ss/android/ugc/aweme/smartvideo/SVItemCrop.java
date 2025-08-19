package com.ss.android.ugc.aweme.smartvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.smartvideo.SVItemCrop;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SVItemCrop implements Parcelable {
    public static final Parcelable.Creator<SVItemCrop> CREATOR = new Parcelable.Creator<SVItemCrop>() { // from class: X.0eYb
        @Override // android.os.Parcelable.Creator
        public final SVItemCrop[] newArray(int i) {
            return new SVItemCrop[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SVItemCrop createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SVItemCrop(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        }
    };

    @SerializedName(alternate = {"LIZJ", "d"}, value = "lowerRightX")
    public final float lowerRightX;

    @SerializedName(alternate = {"LIZLLL", "e"}, value = "lowerRightY")
    public final float lowerRightY;

    @SerializedName(alternate = {"LIZ", "b"}, value = "upperLeftX")
    public final float upperLeftX;

    @SerializedName(alternate = {"LIZIZ", "c"}, value = "upperLeftY")
    public final float upperLeftY;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.upperLeftX);
        dest.writeFloat(this.upperLeftY);
        dest.writeFloat(this.lowerRightX);
        dest.writeFloat(this.lowerRightY);
    }

    public final float getLowerRightX() {
        return this.lowerRightX;
    }

    public final float getLowerRightY() {
        return this.lowerRightY;
    }

    public final float getUpperLeftX() {
        return this.upperLeftX;
    }

    public final float getUpperLeftY() {
        return this.upperLeftY;
    }

    public SVItemCrop() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public SVItemCrop(float f, float f2, float f3, float f4) {
        this.upperLeftX = f;
        this.upperLeftY = f2;
        this.lowerRightX = f3;
        this.lowerRightY = f4;
    }
}
