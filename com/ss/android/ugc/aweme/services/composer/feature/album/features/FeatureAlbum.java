package com.ss.android.ugc.aweme.services.composer.feature.album.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumColor;
import com.ss.android.ugc.aweme.services.composer.feature.album.MultiMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class FeatureAlbum implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureAlbum> CREATOR = new Creator();
    public Integer addButtonBackground;
    public Boolean addLivePhotoTab;
    public AlbumColor albumColor;
    public Boolean disableAlbumPunishedPrompt;
    public Boolean disableNotes;

    @SerializedName("enable_album_bottom_docker")
    public Boolean enableAlbumBottomDocker;
    public boolean enableAllTab;
    public Boolean enableDraft;
    public Boolean enableLivePhoto;

    @SerializedName("enable_preview_bottom_docker")
    public Boolean enablePreviewBottomDocker;
    public boolean hideBottomBarWhenEnter;
    public Boolean initMultiSelect;

    @SerializedName("init_tab")
    public String initTab;
    public boolean isSupportDirectPublishFromAlbum;
    public MultiMode multiMode;
    public Integer nextButtonBackground;
    public Boolean resetVolume;
    public Boolean showMultiSelectContainer;
    public boolean showStyleWithJX;

    public static final class Creator implements Parcelable.Creator<FeatureAlbum> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureAlbum createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            Boolean boolValueOf6;
            Boolean boolValueOf7;
            Boolean boolValueOf8;
            Boolean boolValueOf9;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Boolean boolValueOf10 = null;
            MultiMode multiModeValueOf = parcel.readInt() == 0 ? null : MultiMode.valueOf(parcel.readString());
            AlbumColor albumColorValueOf = parcel.readInt() == 0 ? null : AlbumColor.valueOf(parcel.readString());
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
            boolean z = parcel.readInt() != 0;
            boolean z2 = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            boolean z3 = parcel.readInt() != 0;
            boolean z4 = parcel.readInt() != 0;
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
            if (parcel.readInt() == 0) {
                boolValueOf6 = null;
            } else {
                boolValueOf6 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf7 = null;
            } else {
                boolValueOf7 = Boolean.valueOf(parcel.readInt() != 0);
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                boolValueOf8 = null;
            } else {
                boolValueOf8 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf9 = null;
            } else {
                boolValueOf9 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf10 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureAlbum(string, multiModeValueOf, albumColorValueOf, boolValueOf, boolValueOf2, z, z2, boolValueOf3, z3, z4, boolValueOf4, boolValueOf5, boolValueOf6, boolValueOf7, numValueOf, numValueOf2, boolValueOf8, boolValueOf9, boolValueOf10);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureAlbum[] newArray(int i) {
            return new FeatureAlbum[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.initTab);
        MultiMode multiMode = this.multiMode;
        if (multiMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(multiMode.name());
        }
        AlbumColor albumColor = this.albumColor;
        if (albumColor == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(albumColor.name());
        }
        Boolean bool = this.addLivePhotoTab;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.enableLivePhoto;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.isSupportDirectPublishFromAlbum ? 1 : 0);
        dest.writeInt(this.showStyleWithJX ? 1 : 0);
        Boolean bool3 = this.enableDraft;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.enableAllTab ? 1 : 0);
        dest.writeInt(this.hideBottomBarWhenEnter ? 1 : 0);
        Boolean bool4 = this.showMultiSelectContainer;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.initMultiSelect;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Boolean bool6 = this.enableAlbumBottomDocker;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        Boolean bool7 = this.enablePreviewBottomDocker;
        if (bool7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool7.booleanValue() ? 1 : 0);
        }
        Integer num = this.nextButtonBackground;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.addButtonBackground;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool8 = this.disableNotes;
        if (bool8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool8.booleanValue() ? 1 : 0);
        }
        Boolean bool9 = this.resetVolume;
        if (bool9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool9.booleanValue() ? 1 : 0);
        }
        Boolean bool10 = this.disableAlbumPunishedPrompt;
        if (bool10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool10.booleanValue() ? 1 : 0);
        }
    }

    public final Integer getAddButtonBackground() {
        return this.addButtonBackground;
    }

    public final Boolean getAddLivePhotoTab() {
        return this.addLivePhotoTab;
    }

    public final AlbumColor getAlbumColor() {
        return this.albumColor;
    }

    public final Boolean getDisableAlbumPunishedPrompt() {
        return this.disableAlbumPunishedPrompt;
    }

    public final Boolean getDisableNotes() {
        return this.disableNotes;
    }

    public final Boolean getEnableAlbumBottomDocker() {
        return this.enableAlbumBottomDocker;
    }

    public final boolean getEnableAllTab() {
        return this.enableAllTab;
    }

    public final Boolean getEnableDraft() {
        return this.enableDraft;
    }

    public final Boolean getEnableLivePhoto() {
        return this.enableLivePhoto;
    }

    public final Boolean getEnablePreviewBottomDocker() {
        return this.enablePreviewBottomDocker;
    }

    public final boolean getHideBottomBarWhenEnter() {
        return this.hideBottomBarWhenEnter;
    }

    public final Boolean getInitMultiSelect() {
        return this.initMultiSelect;
    }

    public final String getInitTab() {
        return this.initTab;
    }

    public final MultiMode getMultiMode() {
        return this.multiMode;
    }

    public final Integer getNextButtonBackground() {
        return this.nextButtonBackground;
    }

    public final Boolean getResetVolume() {
        return this.resetVolume;
    }

    public final Boolean getShowMultiSelectContainer() {
        return this.showMultiSelectContainer;
    }

    public final boolean getShowStyleWithJX() {
        return this.showStyleWithJX;
    }

    public final boolean isSupportDirectPublishFromAlbum() {
        return this.isSupportDirectPublishFromAlbum;
    }

    public FeatureAlbum() {
        this(null, null, null, null, null, false, false, null, false, false, null, null, null, null, null, null, null, null, null);
    }

    public final void setAddButtonBackground(Integer num) {
        this.addButtonBackground = num;
    }

    public final void setAddLivePhotoTab(Boolean bool) {
        this.addLivePhotoTab = bool;
    }

    public final void setAlbumColor(AlbumColor albumColor) {
        this.albumColor = albumColor;
    }

    public final void setDisableAlbumPunishedPrompt(Boolean bool) {
        this.disableAlbumPunishedPrompt = bool;
    }

    public final void setDisableNotes(Boolean bool) {
        this.disableNotes = bool;
    }

    public final void setEnableAlbumBottomDocker(Boolean bool) {
        this.enableAlbumBottomDocker = bool;
    }

    public final void setEnableAllTab(boolean z) {
        this.enableAllTab = z;
    }

    public final void setEnableDraft(Boolean bool) {
        this.enableDraft = bool;
    }

    public final void setEnableLivePhoto(Boolean bool) {
        this.enableLivePhoto = bool;
    }

    public final void setEnablePreviewBottomDocker(Boolean bool) {
        this.enablePreviewBottomDocker = bool;
    }

    public final void setHideBottomBarWhenEnter(boolean z) {
        this.hideBottomBarWhenEnter = z;
    }

    public final void setInitMultiSelect(Boolean bool) {
        this.initMultiSelect = bool;
    }

    public final void setInitTab(String str) {
        this.initTab = str;
    }

    public final void setMultiMode(MultiMode multiMode) {
        this.multiMode = multiMode;
    }

    public final void setNextButtonBackground(Integer num) {
        this.nextButtonBackground = num;
    }

    public final void setResetVolume(Boolean bool) {
        this.resetVolume = bool;
    }

    public final void setShowMultiSelectContainer(Boolean bool) {
        this.showMultiSelectContainer = bool;
    }

    public final void setShowStyleWithJX(boolean z) {
        this.showStyleWithJX = z;
    }

    public final void setSupportDirectPublishFromAlbum(boolean z) {
        this.isSupportDirectPublishFromAlbum = z;
    }

    public FeatureAlbum(String str, MultiMode multiMode, AlbumColor albumColor, Boolean bool, Boolean bool2, boolean z, boolean z2, Boolean bool3, boolean z3, boolean z4, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Integer num, Integer num2, Boolean bool8, Boolean bool9, Boolean bool10) {
        this.initTab = str;
        this.multiMode = multiMode;
        this.albumColor = albumColor;
        this.addLivePhotoTab = bool;
        this.enableLivePhoto = bool2;
        this.isSupportDirectPublishFromAlbum = z;
        this.showStyleWithJX = z2;
        this.enableDraft = bool3;
        this.enableAllTab = z3;
        this.hideBottomBarWhenEnter = z4;
        this.showMultiSelectContainer = bool4;
        this.initMultiSelect = bool5;
        this.enableAlbumBottomDocker = bool6;
        this.enablePreviewBottomDocker = bool7;
        this.nextButtonBackground = num;
        this.addButtonBackground = num2;
        this.disableNotes = bool8;
        this.resetVolume = bool9;
        this.disableAlbumPunishedPrompt = bool10;
    }
}
