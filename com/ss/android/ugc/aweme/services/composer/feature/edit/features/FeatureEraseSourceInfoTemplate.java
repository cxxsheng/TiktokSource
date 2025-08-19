package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class FeatureEraseSourceInfoTemplate implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEraseSourceInfoTemplate> CREATOR = new Creator();

    @SerializedName("disable_auto_erase")
    public Boolean disableAutoErase;

    @SerializedName("disable_manual_erase")
    public Boolean disableManualErase;

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("init_select_tab")
    public Integer initSelectTab;

    public static final class Creator implements Parcelable.Creator<FeatureEraseSourceInfoTemplate> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEraseSourceInfoTemplate createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEraseSourceInfoTemplate(enableModeValueOf, boolValueOf, boolValueOf2, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEraseSourceInfoTemplate[] newArray(int i) {
            return new FeatureEraseSourceInfoTemplate[i];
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
        Boolean bool = this.disableManualErase;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.disableAutoErase;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num = this.initSelectTab;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final Boolean getDisableAutoErase() {
        return this.disableAutoErase;
    }

    public final Boolean getDisableManualErase() {
        return this.disableManualErase;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Integer getInitSelectTab() {
        return this.initSelectTab;
    }

    public FeatureEraseSourceInfoTemplate() {
        this(null, null, null, null);
    }

    public final void setDisableAutoErase(Boolean bool) {
        this.disableAutoErase = bool;
    }

    public final void setDisableManualErase(Boolean bool) {
        this.disableManualErase = bool;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setInitSelectTab(Integer num) {
        this.initSelectTab = num;
    }

    public FeatureEraseSourceInfoTemplate(EnableMode enableMode, Boolean bool, Boolean bool2, Integer num) {
        this.enable = enableMode;
        this.disableManualErase = bool;
        this.disableAutoErase = bool2;
        this.initSelectTab = num;
    }
}
