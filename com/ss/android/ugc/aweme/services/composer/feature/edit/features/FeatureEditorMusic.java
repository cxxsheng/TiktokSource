package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorMusic implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorMusic> CREATOR = new Creator();

    @SerializedName("auto_load_music_on_sticker_add")
    public Boolean autoLoadMusicOnStickerAdd;

    @SerializedName("deleteable")
    public Boolean deleteable;

    @SerializedName("disable_music_beat")
    public Boolean disableMusicBeatEntrance;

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
    public FeatureEditorMusicTabs tabs;

    public static final class Creator implements Parcelable.Creator<FeatureEditorMusic> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorMusic createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf6 = null;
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
            FeatureEditorMusicTabs featureEditorMusicTabs = (FeatureEditorMusicTabs) parcel.readParcelable(FeatureEditorMusic.class.getClassLoader());
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf6 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEditorMusic(enableModeValueOf, boolValueOf, boolValueOf2, featureEditorMusicTabs, boolValueOf3, numValueOf, boolValueOf4, boolValueOf5, boolValueOf6);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorMusic[] newArray(int i) {
            return new FeatureEditorMusic[i];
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
        Boolean bool = this.editable;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.deleteable;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.tabs, i);
        Boolean bool3 = this.enableSearch;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num = this.panelSource;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool4 = this.enableDefaultMusic;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.autoLoadMusicOnStickerAdd;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Boolean bool6 = this.disableMusicBeatEntrance;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getAutoLoadMusicOnStickerAdd() {
        return this.autoLoadMusicOnStickerAdd;
    }

    public final Boolean getDeleteable() {
        return this.deleteable;
    }

    public final Boolean getDisableMusicBeatEntrance() {
        return this.disableMusicBeatEntrance;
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

    public final FeatureEditorMusicTabs getTabs() {
        return this.tabs;
    }

    public FeatureEditorMusic() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void setAutoLoadMusicOnStickerAdd(Boolean bool) {
        this.autoLoadMusicOnStickerAdd = bool;
    }

    public final void setDeleteable(Boolean bool) {
        this.deleteable = bool;
    }

    public final void setDisableMusicBeatEntrance(Boolean bool) {
        this.disableMusicBeatEntrance = bool;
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

    public final void setTabs(FeatureEditorMusicTabs featureEditorMusicTabs) {
        this.tabs = featureEditorMusicTabs;
    }

    public FeatureEditorMusic(EnableMode enableMode, Boolean bool, Boolean bool2, FeatureEditorMusicTabs featureEditorMusicTabs, Boolean bool3, Integer num, Boolean bool4, Boolean bool5, Boolean bool6) {
        this.enable = enableMode;
        this.editable = bool;
        this.deleteable = bool2;
        this.tabs = featureEditorMusicTabs;
        this.enableSearch = bool3;
        this.panelSource = num;
        this.enableDefaultMusic = bool4;
        this.autoLoadMusicOnStickerAdd = bool5;
        this.disableMusicBeatEntrance = bool6;
    }
}
