package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextLayoutConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OuterEffectTextLayoutConfig implements Parcelable {
    public static final Parcelable.Creator<OuterEffectTextLayoutConfig> CREATOR = new Parcelable.Creator<OuterEffectTextLayoutConfig>() { // from class: X.0voG
        @Override // android.os.Parcelable.Creator
        public final OuterEffectTextLayoutConfig[] newArray(int i) {
            return new OuterEffectTextLayoutConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OuterEffectTextLayoutConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            float f = parcel.readFloat();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList.add(OuterEffectTextConfig.CREATOR.createFromParcel(parcel));
            }
            return new OuterEffectTextLayoutConfig(i, i2, f, i3, i4, i5, i6, arrayList);
        }
    };

    @SerializedName("layout_type")
    public final int layoutType;

    @SerializedName("orientation")
    public final int orientation;

    @SerializedName("padding_bottom")
    public final int paddingBottom;

    @SerializedName("padding_end")
    public final int paddingEnd;

    @SerializedName("padding_start")
    public final int paddingStart;

    @SerializedName("padding_top")
    public final int paddingTop;

    @SerializedName("rotation")
    public final float rotation;

    @SerializedName("text_configs")
    public final List<OuterEffectTextConfig> textConfigs;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.layoutType), Integer.valueOf(this.orientation), Float.valueOf(this.rotation), Integer.valueOf(this.paddingStart), Integer.valueOf(this.paddingEnd), Integer.valueOf(this.paddingTop), Integer.valueOf(this.paddingBottom), this.textConfigs};
    }

    public final OuterEffectTextLayoutConfig copy(int i, int i2, float f, int i3, int i4, int i5, int i6, List<OuterEffectTextConfig> textConfigs) {
        Intrinsics.checkNotNullParameter(textConfigs, "textConfigs");
        return new OuterEffectTextLayoutConfig(i, i2, f, i3, i4, i5, i6, textConfigs);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OuterEffectTextLayoutConfig) {
            return CheckNpe.checkEqual(((OuterEffectTextLayoutConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OuterEffectTextLayoutConfig:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.layoutType);
        dest.writeInt(this.orientation);
        dest.writeFloat(this.rotation);
        dest.writeInt(this.paddingStart);
        dest.writeInt(this.paddingEnd);
        dest.writeInt(this.paddingTop);
        dest.writeInt(this.paddingBottom);
        List<OuterEffectTextConfig> list = this.textConfigs;
        dest.writeInt(list.size());
        Iterator<OuterEffectTextConfig> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final int getLayoutType() {
        return this.layoutType;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final int getPaddingBottom() {
        return this.paddingBottom;
    }

    public final int getPaddingEnd() {
        return this.paddingEnd;
    }

    public final int getPaddingStart() {
        return this.paddingStart;
    }

    public final int getPaddingTop() {
        return this.paddingTop;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final List<OuterEffectTextConfig> getTextConfigs() {
        return this.textConfigs;
    }

    public OuterEffectTextLayoutConfig() {
        this(EffectTextLayoutType.LINEAR.getType(), 1, 0.0f, 0, 0, 0, 0, new ArrayList());
    }

    public OuterEffectTextLayoutConfig(int i, int i2, float f, int i3, int i4, int i5, int i6, List<OuterEffectTextConfig> textConfigs) {
        Intrinsics.checkNotNullParameter(textConfigs, "textConfigs");
        this.layoutType = i;
        this.orientation = i2;
        this.rotation = f;
        this.paddingStart = i3;
        this.paddingEnd = i4;
        this.paddingTop = i5;
        this.paddingBottom = i6;
        this.textConfigs = textConfigs;
    }
}
