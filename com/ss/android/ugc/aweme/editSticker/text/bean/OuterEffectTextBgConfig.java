package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBgNinePatch;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextBgConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OuterEffectTextBgConfig implements Parcelable {
    public static final Parcelable.Creator<OuterEffectTextBgConfig> CREATOR = new Parcelable.Creator<OuterEffectTextBgConfig>() { // from class: X.0voW
        @Override // android.os.Parcelable.Creator
        public final OuterEffectTextBgConfig[] newArray(int i) {
            return new OuterEffectTextBgConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OuterEffectTextBgConfig createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new OuterEffectTextBgConfig(string, z, EffectTextBgNinePatch.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("bg_name")
    public final String bgName;

    @SerializedName("dimen_mode_height")
    public final int dimenModeHeight;

    @SerializedName("dimen_mode_width")
    public final int dimenModeWidth;

    @SerializedName("gravity")
    public final int gravity;

    @SerializedName("height")
    public final int height;

    @SerializedName("is_nine_patch")
    public final boolean isNinePatch;

    @SerializedName("margin_bottom")
    public final int marginBottom;

    @SerializedName("margin_end")
    public final int marginEnd;

    @SerializedName("margin_start")
    public final int marginStart;

    @SerializedName("margin_top")
    public final int marginTop;

    @SerializedName("nine_patch_info")
    public final EffectTextBgNinePatch ninePatchInfo;

    @SerializedName("width")
    public final int width;

    private Object[] getObjects() {
        return new Object[]{this.bgName, Boolean.valueOf(this.isNinePatch), this.ninePatchInfo, Integer.valueOf(this.gravity), Integer.valueOf(this.dimenModeWidth), Integer.valueOf(this.dimenModeHeight), Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.marginStart), Integer.valueOf(this.marginEnd), Integer.valueOf(this.marginTop), Integer.valueOf(this.marginBottom)};
    }

    public final OuterEffectTextBgConfig copy(String bgName, boolean z, EffectTextBgNinePatch ninePatchInfo, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Intrinsics.checkNotNullParameter(bgName, "bgName");
        Intrinsics.checkNotNullParameter(ninePatchInfo, "ninePatchInfo");
        return new OuterEffectTextBgConfig(bgName, z, ninePatchInfo, i, i2, i3, i4, i5, i6, i7, i8, i9);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OuterEffectTextBgConfig) {
            return CheckNpe.checkEqual(((OuterEffectTextBgConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OuterEffectTextBgConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.bgName);
        dest.writeInt(this.isNinePatch ? 1 : 0);
        this.ninePatchInfo.writeToParcel(dest, i);
        dest.writeInt(this.gravity);
        dest.writeInt(this.dimenModeWidth);
        dest.writeInt(this.dimenModeHeight);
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

    public final int getDimenModeHeight() {
        return this.dimenModeHeight;
    }

    public final int getDimenModeWidth() {
        return this.dimenModeWidth;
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

    public OuterEffectTextBgConfig() {
        this("", false, new EffectTextBgNinePatch(new ArrayList(), new ArrayList(), 0, 0, 0, 0), EffectTextDrawGravity.LEFT.getGravity() | EffectTextDrawGravity.TOP.getGravity(), EffectTextDimenMode.MATCH_PARENT.getMode(), EffectTextDimenMode.MATCH_PARENT.getMode(), 0, 0, 0, 0, 0, 0);
    }

    public OuterEffectTextBgConfig(String bgName, boolean z, EffectTextBgNinePatch ninePatchInfo, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Intrinsics.checkNotNullParameter(bgName, "bgName");
        Intrinsics.checkNotNullParameter(ninePatchInfo, "ninePatchInfo");
        this.bgName = bgName;
        this.isNinePatch = z;
        this.ninePatchInfo = ninePatchInfo;
        this.gravity = i;
        this.dimenModeWidth = i2;
        this.dimenModeHeight = i3;
        this.width = i4;
        this.height = i5;
        this.marginStart = i6;
        this.marginEnd = i7;
        this.marginTop = i8;
        this.marginBottom = i9;
    }
}
