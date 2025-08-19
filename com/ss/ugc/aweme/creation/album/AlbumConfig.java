package com.ss.ugc.aweme.creation.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.album.AlbumConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class AlbumConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<AlbumConfig> CREATOR = new Parcelable.Creator<AlbumConfig>() { // from class: X.0vnh
        @Override // android.os.Parcelable.Creator
        public final AlbumConfig[] newArray(int i) {
            return new AlbumConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AlbumConfig createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z3 = true;
            Boolean boolValueOf3 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            return new AlbumConfig(boolValueOf, boolValueOf2, boolValueOf3);
        }
    };

    @SerializedName("enable_multi_select")
    public Boolean enableMultiSelect;

    @SerializedName("enable_preview")
    public Boolean enablePreview;

    @SerializedName("enable_switch_multi_select")
    public Boolean enableSwitchMultiSelect;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.enableMultiSelect;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.enableSwitchMultiSelect;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.enablePreview;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getEnableMultiSelect() {
        return this.enableMultiSelect;
    }

    public final Boolean getEnablePreview() {
        return this.enablePreview;
    }

    public final Boolean getEnableSwitchMultiSelect() {
        return this.enableSwitchMultiSelect;
    }

    public AlbumConfig() {
        this(null, null, null);
    }

    public final void setEnableMultiSelect(Boolean bool) {
        this.enableMultiSelect = bool;
    }

    public final void setEnablePreview(Boolean bool) {
        this.enablePreview = bool;
    }

    public final void setEnableSwitchMultiSelect(Boolean bool) {
        this.enableSwitchMultiSelect = bool;
    }

    public AlbumConfig(Boolean bool, Boolean bool2, Boolean bool3) {
        this.enableMultiSelect = bool;
        this.enableSwitchMultiSelect = bool2;
        this.enablePreview = bool3;
    }
}
