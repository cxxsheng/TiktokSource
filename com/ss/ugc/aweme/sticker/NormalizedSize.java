package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.NormalizedSize;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class NormalizedSize implements Parcelable, Serializable {
    public static final Parcelable.Creator<NormalizedSize> CREATOR = new Parcelable.Creator<NormalizedSize>() { // from class: X.0LE9
        @Override // android.os.Parcelable.Creator
        public final NormalizedSize[] newArray(int i) {
            return new NormalizedSize[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NormalizedSize createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NormalizedSize(parcel.readFloat(), parcel.readFloat());
        }
    };

    @SerializedName("height")
    public float height;

    @SerializedName("width")
    public float width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.width);
        dest.writeFloat(this.height);
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getWidth() {
        return this.width;
    }

    public NormalizedSize() {
        this(-1.0f, -1.0f);
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public NormalizedSize(float f, float f2) {
        this.width = f;
        this.height = f2;
    }
}
