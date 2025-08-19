package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureCameraMusic implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraMusic> CREATOR = new Creator();

    @SerializedName("deleteable")
    public Boolean deleteable;
    public Boolean disableStartPreplay;

    @SerializedName("editable")
    public Boolean editable;

    @SerializedName("enable")
    public EnableMode enable;

    @SerializedName("enable_default_music")
    public Boolean enableDefaultMusic;

    @SerializedName("enable_search")
    public Boolean enableSearch;

    @SerializedName("panel_source")
    public Integer panelSource;

    @SerializedName("tabs")
    public FeatureCameraMusicTabs tabs;

    public static final class Creator implements Parcelable.Creator<FeatureCameraMusic> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraMusic createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf5 = null;
            EnableMode enableModeValueOf = parcel.readInt() == 0 ? null : EnableMode.valueOf(parcel.readString());
            FeatureCameraMusicTabs featureCameraMusicTabs = (FeatureCameraMusicTabs) parcel.readParcelable(FeatureCameraMusic.class.getClassLoader());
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
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureCameraMusic(enableModeValueOf, featureCameraMusicTabs, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, numValueOf, boolValueOf5);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraMusic[] newArray(int i) {
            return new FeatureCameraMusic[i];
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
        dest.writeParcelable(this.tabs, i);
        Boolean bool = this.enableSearch;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.editable;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.deleteable;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.enableDefaultMusic;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Integer num = this.panelSource;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool5 = this.disableStartPreplay;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getDeleteable() {
        return this.deleteable;
    }

    public final Boolean getDisableStartPreplay() {
        return this.disableStartPreplay;
    }

    public final Boolean getEditable() {
        return this.editable;
    }

    public final EnableMode getEnable() {
        return this.enable;
    }

    public final Boolean getEnableDefaultMusic() {
        return this.enableDefaultMusic;
    }

    public final Boolean getEnableSearch() {
        return this.enableSearch;
    }

    public final Integer getPanelSource() {
        return this.panelSource;
    }

    public final FeatureCameraMusicTabs getTabs() {
        return this.tabs;
    }

    public FeatureCameraMusic() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setDeleteable(Boolean bool) {
        this.deleteable = bool;
    }

    public final void setDisableStartPreplay(Boolean bool) {
        this.disableStartPreplay = bool;
    }

    public final void setEditable(Boolean bool) {
        this.editable = bool;
    }

    public final void setEnable(EnableMode enableMode) {
        this.enable = enableMode;
    }

    public final void setEnableDefaultMusic(Boolean bool) {
        this.enableDefaultMusic = bool;
    }

    public final void setEnableSearch(Boolean bool) {
        this.enableSearch = bool;
    }

    public final void setPanelSource(Integer num) {
        this.panelSource = num;
    }

    public final void setTabs(FeatureCameraMusicTabs featureCameraMusicTabs) {
        this.tabs = featureCameraMusicTabs;
    }

    public FeatureCameraMusic(EnableMode enableMode, FeatureCameraMusicTabs featureCameraMusicTabs, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Integer num, Boolean bool5) {
        this.enable = enableMode;
        this.tabs = featureCameraMusicTabs;
        this.enableSearch = bool;
        this.editable = bool2;
        this.deleteable = bool3;
        this.enableDefaultMusic = bool4;
        this.panelSource = num;
        this.disableStartPreplay = bool5;
    }
}
