package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextStrokeConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InnerEffectTextStrokeConfig implements Parcelable {
    public static final Parcelable.Creator<InnerEffectTextStrokeConfig> CREATOR = new Parcelable.Creator<InnerEffectTextStrokeConfig>() { // from class: X.0voU
        @Override // android.os.Parcelable.Creator
        public final InnerEffectTextStrokeConfig[] newArray(int i) {
            return new InnerEffectTextStrokeConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InnerEffectTextStrokeConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InnerEffectTextStrokeConfig(parcel.readFloat(), parcel.readInt(), Paint.Join.valueOf(parcel.readString()));
        }
    };
    public final int strokeColor;
    public final Paint.Join strokeJoin;
    public final float strokeWidth;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.strokeWidth), Integer.valueOf(this.strokeColor), this.strokeJoin};
    }

    public final InnerEffectTextStrokeConfig copy(float f, int i, Paint.Join strokeJoin) {
        Intrinsics.checkNotNullParameter(strokeJoin, "strokeJoin");
        return new InnerEffectTextStrokeConfig(f, i, strokeJoin);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InnerEffectTextStrokeConfig) {
            return CheckNpe.checkEqual(((InnerEffectTextStrokeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InnerEffectTextStrokeConfig:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.strokeWidth);
        dest.writeInt(this.strokeColor);
        dest.writeString(this.strokeJoin.name());
    }

    public final int getStrokeColor() {
        return this.strokeColor;
    }

    public final Paint.Join getStrokeJoin() {
        return this.strokeJoin;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public InnerEffectTextStrokeConfig() {
        this(0.0f, ViewCompat.MEASURED_STATE_MASK, Paint.Join.ROUND);
    }

    public InnerEffectTextStrokeConfig(float f, int i, Paint.Join strokeJoin) {
        Intrinsics.checkNotNullParameter(strokeJoin, "strokeJoin");
        this.strokeWidth = f;
        this.strokeColor = i;
        this.strokeJoin = strokeJoin;
    }
}
