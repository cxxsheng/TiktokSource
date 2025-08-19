package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorInfoSticker implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorInfoSticker> CREATOR = new Creator();

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("enable_dynamic_sticker")
    public Boolean enableDynamicSticker;

    public static final class Creator implements Parcelable.Creator<FeatureEditorInfoSticker> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorInfoSticker createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf = null;
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEditorInfoSticker(enableModeValueOf, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorInfoSticker[] newArray(int i) {
            return new FeatureEditorInfoSticker[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EnableMode enableMode = this.enable;
        if (enableMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enableMode.name());
        }
        Boolean bool = this.enableDynamicSticker;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Boolean getEnableDynamicSticker() {
        return this.enableDynamicSticker;
    }

    public FeatureEditorInfoSticker() {
        this(null, null);
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setEnableDynamicSticker(Boolean bool) {
        this.enableDynamicSticker = bool;
    }

    public FeatureEditorInfoSticker(EnableMode enableMode, Boolean bool) {
        this.enable = enableMode;
        this.enableDynamicSticker = bool;
    }
}
