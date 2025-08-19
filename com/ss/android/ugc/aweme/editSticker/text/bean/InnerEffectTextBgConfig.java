package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBgNinePatch;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextDimenMode;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextBgConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InnerEffectTextBgConfig implements Parcelable {
    public static final Parcelable.Creator<InnerEffectTextBgConfig> CREATOR = new Parcelable.Creator<InnerEffectTextBgConfig>() { // from class: X.0vob
        @Override // android.os.Parcelable.Creator
        public final InnerEffectTextBgConfig[] newArray(int i) {
            return new InnerEffectTextBgConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InnerEffectTextBgConfig createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new InnerEffectTextBgConfig(string, z, EffectTextBgNinePatch.CREATOR.createFromParcel(parcel), parcel.readInt(), EffectTextDimenMode.valueOf(parcel.readString()), EffectTextDimenMode.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }
    };
    public final String bgName;
    public final EffectTextDimenMode dimensionModeHeight;
    public final EffectTextDimenMode dimensionModeWidth;
    public final int gravity;
    public final int height;
    public final boolean isNinePatch;
    public final int marginBottom;
    public final int marginEnd;
    public final int marginStart;
    public final int marginTop;
    public final EffectTextBgNinePatch ninePatchInfo;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{this.bgName, Boolean.valueOf(this.isNinePatch), this.ninePatchInfo, Integer.valueOf(this.gravity), this.dimensionModeWidth, this.dimensionModeHeight, Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.marginStart), Integer.valueOf(this.marginEnd), Integer.valueOf(this.marginTop), Integer.valueOf(this.marginBottom)};
    }

    public final InnerEffectTextBgConfig copy(String bgName, boolean z, EffectTextBgNinePatch ninePatchInfo, int i, EffectTextDimenMode dimensionModeWidth, EffectTextDimenMode dimensionModeHeight, int i2, int i3, int i4, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(bgName, "bgName");
        Intrinsics.checkNotNullParameter(ninePatchInfo, "ninePatchInfo");
        Intrinsics.checkNotNullParameter(dimensionModeWidth, "dimensionModeWidth");
        Intrinsics.checkNotNullParameter(dimensionModeHeight, "dimensionModeHeight");
        return new InnerEffectTextBgConfig(bgName, z, ninePatchInfo, i, dimensionModeWidth, dimensionModeHeight, i2, i3, i4, i5, i6, i7);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InnerEffectTextBgConfig) {
            return CheckNpe.checkEqual(((InnerEffectTextBgConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InnerEffectTextBgConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.bgName);
        dest.writeInt(this.isNinePatch ? 1 : 0);
        this.ninePatchInfo.writeToParcel(dest, i);
        dest.writeInt(this.gravity);
        dest.writeString(this.dimensionModeWidth.name());
        dest.writeString(this.dimensionModeHeight.name());
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeInt(this.marginStart);
        dest.writeInt(this.marginEnd);
        dest.writeInt(this.marginTop);
        dest.writeInt(this.marginBottom);
    }

    public final String getBgName() {
        return this.bgName;
    }

    public final EffectTextDimenMode getDimensionModeHeight() {
        return this.dimensionModeHeight;
    }

    public final EffectTextDimenMode getDimensionModeWidth() {
        return this.dimensionModeWidth;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getMarginBottom() {
        return this.marginBottom;
    }

    public final int getMarginEnd() {
        return this.marginEnd;
    }

    public final int getMarginStart() {
        return this.marginStart;
    }

    public final int getMarginTop() {
        return this.marginTop;
    }

    public final EffectTextBgNinePatch getNinePatchInfo() {
        return this.ninePatchInfo;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isNinePatch() {
        return this.isNinePatch;
    }

    public InnerEffectTextBgConfig() {
        this("", false, new EffectTextBgNinePatch(new ArrayList(), new ArrayList(), 0, 0, 0, 0), EffectTextDrawGravity.LEFT.getGravity() | EffectTextDrawGravity.TOP.getGravity(), EffectTextDimenMode.MATCH_PARENT, EffectTextDimenMode.MATCH_PARENT, 0, 0, 0, 0, 0, 0);
    }

    public InnerEffectTextBgConfig(String bgName, boolean z, EffectTextBgNinePatch ninePatchInfo, int i, EffectTextDimenMode dimensionModeWidth, EffectTextDimenMode dimensionModeHeight, int i2, int i3, int i4, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(bgName, "bgName");
        Intrinsics.checkNotNullParameter(ninePatchInfo, "ninePatchInfo");
        Intrinsics.checkNotNullParameter(dimensionModeWidth, "dimensionModeWidth");
        Intrinsics.checkNotNullParameter(dimensionModeHeight, "dimensionModeHeight");
        this.bgName = bgName;
        this.isNinePatch = z;
        this.ninePatchInfo = ninePatchInfo;
        this.gravity = i;
        this.dimensionModeWidth = dimensionModeWidth;
        this.dimensionModeHeight = dimensionModeHeight;
        this.width = i2;
        this.height = i3;
        this.marginStart = i4;
        this.marginEnd = i5;
        this.marginTop = i6;
        this.marginBottom = i7;
    }
}
