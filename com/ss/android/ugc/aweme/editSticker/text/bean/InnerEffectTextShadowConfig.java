package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextShadowConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InnerEffectTextShadowConfig implements Parcelable {
    public static final Parcelable.Creator<InnerEffectTextShadowConfig> CREATOR = new Parcelable.Creator<InnerEffectTextShadowConfig>() { // from class: X.0voh
        @Override // android.os.Parcelable.Creator
        public final InnerEffectTextShadowConfig[] newArray(int i) {
            return new InnerEffectTextShadowConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InnerEffectTextShadowConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InnerEffectTextShadowConfig(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readInt());
        }
    };
    public final int color;
    public final float offsetX;
    public final float offsetY;
    public final float radius;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.radius), Float.valueOf(this.offsetX), Float.valueOf(this.offsetY), Integer.valueOf(this.color)};
    }

    public final InnerEffectTextShadowConfig copy(float f, float f2, float f3, int i) {
        return new InnerEffectTextShadowConfig(f, f2, f3, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InnerEffectTextShadowConfig) {
            return CheckNpe.checkEqual(((InnerEffectTextShadowConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InnerEffectTextShadowConfig:%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.radius);
        dest.writeFloat(this.offsetX);
        dest.writeFloat(this.offsetY);
        dest.writeInt(this.color);
    }

    public final int getColor() {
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

    public InnerEffectTextShadowConfig() {
        this(0.0f, 0.0f, 0.0f, -7829368);
    }

    public final InnerEffectTextShadowConfig genInstance(float f) {
        return new InnerEffectTextShadowConfig(this.radius * f, this.offsetX * f, this.offsetY * f, this.color);
    }

    public InnerEffectTextShadowConfig(float f, float f2, float f3, int i) {
        this.radius = f;
        this.offsetX = f2;
        this.offsetY = f3;
        this.color = i;
    }
}
