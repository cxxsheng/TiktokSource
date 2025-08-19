package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextShadowConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OuterEffectTextShadowConfig implements Parcelable {
    public static final Parcelable.Creator<OuterEffectTextShadowConfig> CREATOR = new Parcelable.Creator<OuterEffectTextShadowConfig>() { // from class: X.0voT
        @Override // android.os.Parcelable.Creator
        public final OuterEffectTextShadowConfig[] newArray(int i) {
            return new OuterEffectTextShadowConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OuterEffectTextShadowConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OuterEffectTextShadowConfig(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readString());
        }
    };

    @SerializedName("color")
    public final String color;

    @SerializedName("offsetX")
    public final float offsetX;

    @SerializedName("offsetY")
    public final float offsetY;

    @SerializedName("radius")
    public final float radius;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.radius), Float.valueOf(this.offsetX), Float.valueOf(this.offsetY), this.color};
    }

    public final OuterEffectTextShadowConfig copy(float f, float f2, float f3, String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        return new OuterEffectTextShadowConfig(f, f2, f3, color);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OuterEffectTextShadowConfig) {
            return CheckNpe.checkEqual(((OuterEffectTextShadowConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OuterEffectTextShadowConfig:%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.radius);
        dest.writeFloat(this.offsetX);
        dest.writeFloat(this.offsetY);
        dest.writeString(this.color);
    }

    public final String getColor() {
        return this.color;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final float getRadius() {
        return this.radius;
    }

    public OuterEffectTextShadowConfig() {
        this(0.0f, 0.0f, 0.0f, "#FF888888");
    }

    public OuterEffectTextShadowConfig(float f, float f2, float f3, String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.radius = f;
        this.offsetX = f2;
        this.offsetY = f3;
        this.color = color;
    }
}
