package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.StickerOffsetFromCanvas;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class StickerOffsetFromCanvas implements Parcelable, Serializable {
    public static final Parcelable.Creator<StickerOffsetFromCanvas> CREATOR = new Parcelable.Creator<StickerOffsetFromCanvas>() { // from class: X.0LDW
        @Override // android.os.Parcelable.Creator
        public final StickerOffsetFromCanvas[] newArray(int i) {
            return new StickerOffsetFromCanvas[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StickerOffsetFromCanvas createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StickerOffsetFromCanvas(parcel.readFloat(), parcel.readFloat());
        }
    };

    @SerializedName("x")
    public float x;

    @SerializedName("y")
    public float y;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.x);
        dest.writeFloat(this.y);
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public StickerOffsetFromCanvas() {
        this(0.0f, 0.0f);
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public StickerOffsetFromCanvas(float f, float f2) {
        this.x = f;
        this.y = f2;
    }
}
