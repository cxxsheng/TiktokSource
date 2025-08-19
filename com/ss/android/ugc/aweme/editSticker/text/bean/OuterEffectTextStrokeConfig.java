package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextStrokeConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OuterEffectTextStrokeConfig implements Parcelable {
    public static final Parcelable.Creator<OuterEffectTextStrokeConfig> CREATOR = new Parcelable.Creator<OuterEffectTextStrokeConfig>() { // from class: X.0voQ
        @Override // android.os.Parcelable.Creator
        public final OuterEffectTextStrokeConfig[] newArray(int i) {
            return new OuterEffectTextStrokeConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OuterEffectTextStrokeConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OuterEffectTextStrokeConfig(parcel.readFloat(), parcel.readString(), parcel.readInt());
        }
    };

    @SerializedName("stroke_color")
    public final String strokeColor;

    @SerializedName("stroke_join")
    public final int strokeJoin;

    @SerializedName("stroke_width")
    public final float strokeWidth;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.strokeWidth), this.strokeColor, Integer.valueOf(this.strokeJoin)};
    }

    public final OuterEffectTextStrokeConfig copy(float f, String strokeColor, int i) {
        Intrinsics.checkNotNullParameter(strokeColor, "strokeColor");
        return new OuterEffectTextStrokeConfig(f, strokeColor, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OuterEffectTextStrokeConfig) {
            return CheckNpe.checkEqual(((OuterEffectTextStrokeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OuterEffectTextStrokeConfig:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.strokeWidth);
        dest.writeString(this.strokeColor);
        dest.writeInt(this.strokeJoin);
    }

    public final String getStrokeColor() {
        return this.strokeColor;
    }

    public final int getStrokeJoin() {
        return this.strokeJoin;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public OuterEffectTextStrokeConfig() {
        this(0.0f, "#ff000000", Paint.Join.ROUND.ordinal());
    }

    public OuterEffectTextStrokeConfig(float f, String strokeColor, int i) {
        Intrinsics.checkNotNullParameter(strokeColor, "strokeColor");
        this.strokeWidth = f;
        this.strokeColor = strokeColor;
        this.strokeJoin = i;
    }
}
