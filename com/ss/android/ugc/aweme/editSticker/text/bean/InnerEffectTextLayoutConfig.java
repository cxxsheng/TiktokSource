package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextLayoutType;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectExtraConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextLayoutConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InnerEffectTextLayoutConfig implements Parcelable {
    public static final Parcelable.Creator<InnerEffectTextLayoutConfig> CREATOR = new Parcelable.Creator<InnerEffectTextLayoutConfig>() { // from class: X.0voc
        @Override // android.os.Parcelable.Creator
        public final InnerEffectTextLayoutConfig[] newArray(int i) {
            return new InnerEffectTextLayoutConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InnerEffectTextLayoutConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EffectTextLayoutType effectTextLayoutTypeValueOf = EffectTextLayoutType.valueOf(parcel.readString());
            int i = parcel.readInt();
            float f = parcel.readFloat();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i6);
            for (int i7 = 0; i7 != i6; i7++) {
                arrayList.add(InnerEffectTextConfig.CREATOR.createFromParcel(parcel));
            }
            return new InnerEffectTextLayoutConfig(effectTextLayoutTypeValueOf, i, f, i2, i3, i4, i5, arrayList, InnerEffectExtraConfig.CREATOR.createFromParcel(parcel));
        }
    };
    public final InnerEffectExtraConfig extraConfig;
    public final EffectTextLayoutType layoutType;
    public final int orientation;
    public final int paddingBottom;
    public final int paddingEnd;
    public final int paddingStart;
    public final int paddingTop;
    public final float rotation;
    public final List<InnerEffectTextConfig> textConfigs;

    private Object[] getObjects() {
        return new Object[]{this.layoutType, Integer.valueOf(this.orientation), Float.valueOf(this.rotation), Integer.valueOf(this.paddingStart), Integer.valueOf(this.paddingEnd), Integer.valueOf(this.paddingTop), Integer.valueOf(this.paddingBottom), this.textConfigs, this.extraConfig};
    }

    public final InnerEffectTextLayoutConfig copy(EffectTextLayoutType layoutType, int i, float f, int i2, int i3, int i4, int i5, List<InnerEffectTextConfig> textConfigs, InnerEffectExtraConfig extraConfig) {
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Intrinsics.checkNotNullParameter(textConfigs, "textConfigs");
        Intrinsics.checkNotNullParameter(extraConfig, "extraConfig");
        return new InnerEffectTextLayoutConfig(layoutType, i, f, i2, i3, i4, i5, textConfigs, extraConfig);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InnerEffectTextLayoutConfig) {
            return CheckNpe.checkEqual(((InnerEffectTextLayoutConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InnerEffectTextLayoutConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.layoutType.name());
        dest.writeInt(this.orientation);
        dest.writeFloat(this.rotation);
        dest.writeInt(this.paddingStart);
        dest.writeInt(this.paddingEnd);
        dest.writeInt(this.paddingTop);
        dest.writeInt(this.paddingBottom);
        List<InnerEffectTextConfig> list = this.textConfigs;
        dest.writeInt(list.size());
        Iterator<InnerEffectTextConfig> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
        this.extraConfig.writeToParcel(dest, i);
    }

    public final InnerEffectExtraConfig getExtraConfig() {
        return this.extraConfig;
    }

    public final EffectTextLayoutType getLayoutType() {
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

    public final List<InnerEffectTextConfig> getTextConfigs() {
        return this.textConfigs;
    }

    public InnerEffectTextLayoutConfig() {
        this(EffectTextLayoutType.LINEAR, 1, 0.0f, 0, 0, 0, 0, new ArrayList(), new InnerEffectExtraConfig(false));
    }

    public InnerEffectTextLayoutConfig(EffectTextLayoutType layoutType, int i, float f, int i2, int i3, int i4, int i5, List<InnerEffectTextConfig> textConfigs, InnerEffectExtraConfig extraConfig) {
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Intrinsics.checkNotNullParameter(textConfigs, "textConfigs");
        Intrinsics.checkNotNullParameter(extraConfig, "extraConfig");
        this.layoutType = layoutType;
        this.orientation = i;
        this.rotation = f;
        this.paddingStart = i2;
        this.paddingEnd = i3;
        this.paddingTop = i4;
        this.paddingBottom = i5;
        this.textConfigs = textConfigs;
        this.extraConfig = extraConfig;
    }
}
