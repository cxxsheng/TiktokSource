package com.ss.android.ugc.aweme.shortvideo.infini.sticker;

import X.C734210SkK;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.NativeStickerParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class NativeStickerParams implements Serializable, Parcelable {
    public static final C734210SkK CREATOR = new Parcelable.Creator<NativeStickerParams>() { // from class: X.0SkK
        @Override // android.os.Parcelable.Creator
        public final NativeStickerParams[] newArray(int i) {
            return new NativeStickerParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NativeStickerParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NativeStickerParams(parcel);
        }
    };

    @SerializedName("alpha")
    public float alpha;

    @SerializedName("anchorX")
    public float anchorX;

    @SerializedName("anchorY")
    public float anchorY;

    @SerializedName("endTime")
    public long endTime;

    @SerializedName("native_layer")
    public int layer;

    @SerializedName("rotation")
    public float rotation;

    @SerializedName("scale")
    public float scale;

    @SerializedName("startTime")
    public long startTime;

    @SerializedName("x")
    public float x;

    @SerializedName("y")
    public float y;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final float getAnchorX() {
        return this.anchorX;
    }

    public final float getAnchorY() {
        return this.anchorY;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final int getLayer() {
        return this.layer;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final float getScale() {
        return this.scale;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public NativeStickerParams() {
        this.endTime = -2L;
        this.x = 0.5f;
        this.y = 0.5f;
        this.anchorX = 0.5f;
        this.anchorY = 0.5f;
        this.alpha = 1.0f;
        this.scale = 1.0f;
    }

    public int renderHash() {
        int iHashCode = ((hashCode() * 31) + this.layer) * 31;
        long j = this.startTime;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.endTime;
        return ((((((((((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Float.floatToIntBits(this.x)) * 31) + Float.floatToIntBits(this.y)) * 31) + Float.floatToIntBits(this.anchorX)) * 31) + Float.floatToIntBits(this.anchorY)) * 31) + Float.floatToIntBits(this.rotation)) * 31) + Float.floatToIntBits(this.alpha)) * 31) + Float.floatToIntBits(this.scale);
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setAnchorX(float f) {
        this.anchorX = f;
    }

    public final void setAnchorY(float f) {
        this.anchorY = f;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setLayer(int i) {
        this.layer = i;
    }

    public final void setRotation(float f) {
        this.rotation = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeStickerParams(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.layer = parcel.readInt();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.x = parcel.readFloat();
        this.y = parcel.readFloat();
        this.anchorX = parcel.readFloat();
        this.anchorY = parcel.readFloat();
        this.rotation = parcel.readFloat();
        this.alpha = parcel.readFloat();
        this.scale = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.layer);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeFloat(this.x);
        parcel.writeFloat(this.y);
        parcel.writeFloat(this.anchorX);
        parcel.writeFloat(this.anchorY);
        parcel.writeFloat(this.rotation);
        parcel.writeFloat(this.alpha);
        parcel.writeFloat(this.scale);
    }
}
