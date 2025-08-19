package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.Point;
import com.ss.ugc.aweme.sticker.NormalizedLocation;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class NormalizedLocation implements Parcelable, Serializable {
    public static final Parcelable.Creator<NormalizedLocation> CREATOR = new Parcelable.Creator<NormalizedLocation>() { // from class: X.0LE6
        @Override // android.os.Parcelable.Creator
        public final NormalizedLocation[] newArray(int i) {
            return new NormalizedLocation[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NormalizedLocation createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            float f4 = parcel.readFloat();
            Point point = (Point) parcel.readParcelable(NormalizedLocation.class.getClassLoader());
            Point point2 = (Point) parcel.readParcelable(NormalizedLocation.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new NormalizedLocation(f, f2, f3, f4, point, point2, boolValueOf);
        }
    };

    @SerializedName("align_point")
    public com.ss.ugc.aweme.creation.base.Point alignPoint;

    @SerializedName("align_position")
    public com.ss.ugc.aweme.creation.base.Point alignPosition;

    @SerializedName("persistent_align")
    public Boolean persistentAlign;

    @SerializedName("rotation")
    public float rotation;

    @SerializedName("scale")
    public float scale;

    @SerializedName("x")
    public float x;

    @SerializedName("y")
    public float y;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.x);
        dest.writeFloat(this.y);
        dest.writeFloat(this.scale);
        dest.writeFloat(this.rotation);
        dest.writeParcelable(this.alignPoint, i);
        dest.writeParcelable(this.alignPosition, i);
        Boolean bool = this.persistentAlign;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final com.ss.ugc.aweme.creation.base.Point getAlignPoint() {
        return this.alignPoint;
    }

    public final com.ss.ugc.aweme.creation.base.Point getAlignPosition() {
        return this.alignPosition;
    }

    public final Boolean getPersistentAlign() {
        return this.persistentAlign;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final float getScale() {
        return this.scale;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public NormalizedLocation() {
        this(0.5f, 0.5f, 1.0f, 0.0f, null, null, null);
    }

    public final void setAlignPoint(com.ss.ugc.aweme.creation.base.Point point) {
        this.alignPoint = point;
    }

    public final void setAlignPosition(com.ss.ugc.aweme.creation.base.Point point) {
        this.alignPosition = point;
    }

    public final void setPersistentAlign(Boolean bool) {
        this.persistentAlign = bool;
    }

    public final void setRotation(float f) {
        this.rotation = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public NormalizedLocation(float f, float f2, float f3, float f4, com.ss.ugc.aweme.creation.base.Point point, com.ss.ugc.aweme.creation.base.Point point2, Boolean bool) {
        this.x = f;
        this.y = f2;
        this.scale = f3;
        this.rotation = f4;
        this.alignPoint = point;
        this.alignPosition = point2;
        this.persistentAlign = bool;
    }
}
