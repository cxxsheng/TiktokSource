package com.ss.android.ugc.aweme.services.share_story.layout;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class Constraints implements Parcelable, Serializable {
    public static final Parcelable.Creator<Constraints> CREATOR = new Creator();

    @SerializedName("bottom")
    public Align bottom;

    @SerializedName("centerX")
    public Align centerX;

    @SerializedName("centerY")
    public Align centerY;

    @SerializedName("height")
    public Float height;

    @SerializedName("left")
    public Align left;

    @SerializedName("minHeight")
    public Float minHeight;

    @SerializedName("right")
    public Align right;

    @SerializedName("top")
    public Align top;

    @SerializedName("width")
    public Float width;

    public static final class Creator implements Parcelable.Creator<Constraints> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Constraints createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new Constraints();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Constraints[] newArray(int i) {
            return new Constraints[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Align getBottom() {
        return this.bottom;
    }

    public final Align getCenterX() {
        return this.centerX;
    }

    public final Align getCenterY() {
        return this.centerY;
    }

    public final Float getHeight() {
        return this.height;
    }

    public final Align getLeft() {
        return this.left;
    }

    public final Float getMinHeight() {
        return this.minHeight;
    }

    public final Align getRight() {
        return this.right;
    }

    public final Align getTop() {
        return this.top;
    }

    public final Float getWidth() {
        return this.width;
    }

    public final void setBottom(Align align) {
        this.bottom = align;
    }

    public final void setCenterX(Align align) {
        this.centerX = align;
    }

    public final void setCenterY(Align align) {
        this.centerY = align;
    }

    public final void setHeight(Float f) {
        this.height = f;
    }

    public final void setLeft(Align align) {
        this.left = align;
    }

    public final void setMinHeight(Float f) {
        this.minHeight = f;
    }

    public final void setRight(Align align) {
        this.right = align;
    }

    public final void setTop(Align align) {
        this.top = align;
    }

    public final void setWidth(Float f) {
        this.width = f;
    }
}
