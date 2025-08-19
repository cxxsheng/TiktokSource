package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.camera.CameraPrompt;
import com.ss.android.ugc.aweme.services.composer.feature.camera.UIAdjust;
import com.ss.ugc.aweme.creation.settings.FeatureCameraCustomStorage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class FeatureCamera implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCamera> CREATOR = new Creator();
    public Boolean aIGCEnableShootMode;

    @SerializedName("advance_settings")
    public FeatureCameraSettings advanceSettings;

    @SerializedName("album")
    public FeatureCameraAlbum album;

    @SerializedName("beauty")
    public FeatureCameraBeauty beauty;
    public Boolean blockShowMicPermission;

    @SerializedName("camera_prompt")
    public CameraPrompt cameraPrompt;
    public Boolean canUseGlCache;

    @SerializedName("count_down")
    public FeatureCameraCountDown countDown;

    @SerializedName("custom_storage")
    public FeatureCameraCustomStorage customStorage;

    @SerializedName("disable_camera_gl")
    public Boolean disableCameraGl;
    public Boolean disableRecordDockerTips;

    @SerializedName("effect")
    public FeatureCameraEffect effect;

    @SerializedName("encode_setting")
    public FeatureCameraEncodeSetting encodeSetting;

    @SerializedName("filter")
    public FeatureCameraFilter filter;

    @SerializedName("flash")
    public FeatureCameraFlash flash;
    public Boolean forceSetPhotoRecordMode;
    public Boolean handsFreeChangeRecordDuration;

    @SerializedName("live_photo")
    public FeatureLivePhoto livePhoto;

    @SerializedName("mob")
    public FeatureCameraMob mob;

    @SerializedName("music")
    public FeatureCameraMusic music;
    public Boolean needRestoreFromCrash;

    @SerializedName("ratio")
    public FeatureCameraRatio ratio;

    @SerializedName("rotateContent")
    public Boolean rotateContent;

    @SerializedName("scan")
    public FeatureCameraScan scan;

    @SerializedName("speed")
    public FeatureCameraSpeed speed;

    @SerializedName("tab")
    public FeatureCameraTab tab;

    @SerializedName("toolbar")
    public FeatureCameraToolbar toolbar;

    @SerializedName("ui_adjust")
    public UIAdjust uiAdjust;

    @SerializedName("zoom")
    public FeatureCameraZoom zoom;

    public static final class Creator implements Parcelable.Creator<FeatureCamera> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCamera createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            Boolean boolValueOf6;
            Boolean boolValueOf7;
            Boolean boolValueOf8;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            FeatureCameraMusic featureCameraMusic = (FeatureCameraMusic) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraEffect featureCameraEffect = (FeatureCameraEffect) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraAlbum featureCameraAlbum = (FeatureCameraAlbum) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraCountDown featureCameraCountDown = (FeatureCameraCountDown) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraBeauty featureCameraBeauty = (FeatureCameraBeauty) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraFilter featureCameraFilter = (FeatureCameraFilter) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraScan featureCameraScan = (FeatureCameraScan) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraSpeed featureCameraSpeed = (FeatureCameraSpeed) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureLivePhoto featureLivePhoto = (FeatureLivePhoto) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraSettings featureCameraSettings = (FeatureCameraSettings) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraToolbar featureCameraToolbar = (FeatureCameraToolbar) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraTab featureCameraTab = (FeatureCameraTab) parcel.readSerializable();
            Boolean boolValueOf9 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            FeatureCameraCustomStorage featureCameraCustomStorage = (FeatureCameraCustomStorage) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraRatio featureCameraRatio = (FeatureCameraRatio) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraZoom featureCameraZoom = (FeatureCameraZoom) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            FeatureCameraMob featureCameraMob = (FeatureCameraMob) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            CameraPrompt cameraPrompt = (CameraPrompt) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            UIAdjust uIAdjust = (UIAdjust) parcel.readParcelable(FeatureCamera.class.getClassLoader());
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
            if (parcel.readInt() == 0) {
                boolValueOf8 = null;
            } else {
                boolValueOf8 = Boolean.valueOf(parcel.readInt() != 0);
            }
            FeatureCameraFlash featureCameraFlash = (FeatureCameraFlash) parcel.readParcelable(FeatureCamera.class.getClassLoader());
            if (parcel.readInt() != 0) {
                boolValueOf9 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureCamera(featureCameraMusic, featureCameraEffect, featureCameraAlbum, featureCameraCountDown, featureCameraBeauty, featureCameraFilter, featureCameraScan, featureCameraSpeed, featureLivePhoto, featureCameraSettings, featureCameraToolbar, featureCameraTab, boolValueOf, featureCameraCustomStorage, featureCameraRatio, featureCameraZoom, featureCameraMob, cameraPrompt, uIAdjust, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, boolValueOf7, boolValueOf8, featureCameraFlash, boolValueOf9, (FeatureCameraEncodeSetting) parcel.readParcelable(FeatureCamera.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCamera[] newArray(int i) {
            return new FeatureCamera[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.music, i);
        dest.writeParcelable(this.effect, i);
        dest.writeParcelable(this.album, i);
        dest.writeParcelable(this.countDown, i);
        dest.writeParcelable(this.beauty, i);
        dest.writeParcelable(this.filter, i);
        dest.writeParcelable(this.scan, i);
        dest.writeParcelable(this.speed, i);
        dest.writeParcelable(this.livePhoto, i);
        dest.writeParcelable(this.advanceSettings, i);
        dest.writeParcelable(this.toolbar, i);
        dest.writeSerializable(this.tab);
        Boolean bool = this.rotateContent;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.customStorage, i);
        dest.writeParcelable(this.ratio, i);
        dest.writeParcelable(this.zoom, i);
        dest.writeParcelable(this.mob, i);
        dest.writeParcelable(this.cameraPrompt, i);
        dest.writeParcelable(this.uiAdjust, i);
        Boolean bool2 = this.canUseGlCache;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.needRestoreFromCrash;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.blockShowMicPermission;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.aIGCEnableShootMode;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Boolean bool6 = this.handsFreeChangeRecordDuration;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        Boolean bool7 = this.forceSetPhotoRecordMode;
        if (bool7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool7.booleanValue() ? 1 : 0);
        }
        Boolean bool8 = this.disableRecordDockerTips;
        if (bool8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool8.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.flash, i);
        Boolean bool9 = this.disableCameraGl;
        if (bool9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool9.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.encodeSetting, i);
    }

    public final Boolean getAIGCEnableShootMode() {
        return this.aIGCEnableShootMode;
    }

    public final FeatureCameraSettings getAdvanceSettings() {
        return this.advanceSettings;
    }

    public final FeatureCameraAlbum getAlbum() {
        return this.album;
    }

    public final FeatureCameraBeauty getBeauty() {
        return this.beauty;
    }

    public final Boolean getBlockShowMicPermission() {
        return this.blockShowMicPermission;
    }

    public final CameraPrompt getCameraPrompt() {
        return this.cameraPrompt;
    }

    public final Boolean getCanUseGlCache() {
        return this.canUseGlCache;
    }

    public final FeatureCameraCountDown getCountDown() {
        return this.countDown;
    }

    public final FeatureCameraCustomStorage getCustomStorage() {
        return this.customStorage;
    }

    public final Boolean getDisableCameraGl() {
        return this.disableCameraGl;
    }

    public final Boolean getDisableRecordDockerTips() {
        return this.disableRecordDockerTips;
    }

    public final FeatureCameraEffect getEffect() {
        return this.effect;
    }

    public final FeatureCameraEncodeSetting getEncodeSetting() {
        return this.encodeSetting;
    }

    public final FeatureCameraFilter getFilter() {
        return this.filter;
    }

    public final FeatureCameraFlash getFlash() {
        return this.flash;
    }

    public final Boolean getForceSetPhotoRecordMode() {
        return this.forceSetPhotoRecordMode;
    }

    public final Boolean getHandsFreeChangeRecordDuration() {
        return this.handsFreeChangeRecordDuration;
    }

    public final FeatureLivePhoto getLivePhoto() {
        return this.livePhoto;
    }

    public final FeatureCameraMob getMob() {
        return this.mob;
    }

    public final FeatureCameraMusic getMusic() {
        return this.music;
    }

    public final Boolean getNeedRestoreFromCrash() {
        return this.needRestoreFromCrash;
    }

    public final FeatureCameraRatio getRatio() {
        return this.ratio;
    }

    public final Boolean getRotateContent() {
        return this.rotateContent;
    }

    public final FeatureCameraScan getScan() {
        return this.scan;
    }

    public final FeatureCameraSpeed getSpeed() {
        return this.speed;
    }

    public final FeatureCameraTab getTab() {
        return this.tab;
    }

    public final FeatureCameraToolbar getToolbar() {
        return this.toolbar;
    }

    public final UIAdjust getUiAdjust() {
        return this.uiAdjust;
    }

    public final FeatureCameraZoom getZoom() {
        return this.zoom;
    }

    public FeatureCamera() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAIGCEnableShootMode(Boolean bool) {
        this.aIGCEnableShootMode = bool;
    }

    public final void setAdvanceSettings(FeatureCameraSettings featureCameraSettings) {
        this.advanceSettings = featureCameraSettings;
    }

    public final void setAlbum(FeatureCameraAlbum featureCameraAlbum) {
        this.album = featureCameraAlbum;
    }

    public final void setBeauty(FeatureCameraBeauty featureCameraBeauty) {
        this.beauty = featureCameraBeauty;
    }

    public final void setBlockShowMicPermission(Boolean bool) {
        this.blockShowMicPermission = bool;
    }

    public final void setCameraPrompt(CameraPrompt cameraPrompt) {
        this.cameraPrompt = cameraPrompt;
    }

    public final void setCanUseGlCache(Boolean bool) {
        this.canUseGlCache = bool;
    }

    public final void setCountDown(FeatureCameraCountDown featureCameraCountDown) {
        this.countDown = featureCameraCountDown;
    }

    public final void setCustomStorage(FeatureCameraCustomStorage featureCameraCustomStorage) {
        this.customStorage = featureCameraCustomStorage;
    }

    public final void setDisableCameraGl(Boolean bool) {
        this.disableCameraGl = bool;
    }

    public final void setDisableRecordDockerTips(Boolean bool) {
        this.disableRecordDockerTips = bool;
    }

    public final void setEffect(FeatureCameraEffect featureCameraEffect) {
        this.effect = featureCameraEffect;
    }

    public final void setEncodeSetting(FeatureCameraEncodeSetting featureCameraEncodeSetting) {
        this.encodeSetting = featureCameraEncodeSetting;
    }

    public final void setFilter(FeatureCameraFilter featureCameraFilter) {
        this.filter = featureCameraFilter;
    }

    public final void setFlash(FeatureCameraFlash featureCameraFlash) {
        this.flash = featureCameraFlash;
    }

    public final void setForceSetPhotoRecordMode(Boolean bool) {
        this.forceSetPhotoRecordMode = bool;
    }

    public final void setHandsFreeChangeRecordDuration(Boolean bool) {
        this.handsFreeChangeRecordDuration = bool;
    }

    public final void setLivePhoto(FeatureLivePhoto featureLivePhoto) {
        this.livePhoto = featureLivePhoto;
    }

    public final void setMob(FeatureCameraMob featureCameraMob) {
        this.mob = featureCameraMob;
    }

    public final void setMusic(FeatureCameraMusic featureCameraMusic) {
        this.music = featureCameraMusic;
    }

    public final void setNeedRestoreFromCrash(Boolean bool) {
        this.needRestoreFromCrash = bool;
    }

    public final void setRatio(FeatureCameraRatio featureCameraRatio) {
        this.ratio = featureCameraRatio;
    }

    public final void setRotateContent(Boolean bool) {
        this.rotateContent = bool;
    }

    public final void setScan(FeatureCameraScan featureCameraScan) {
        this.scan = featureCameraScan;
    }

    public final void setSpeed(FeatureCameraSpeed featureCameraSpeed) {
        this.speed = featureCameraSpeed;
    }

    public final void setTab(FeatureCameraTab featureCameraTab) {
        this.tab = featureCameraTab;
    }

    public final void setToolbar(FeatureCameraToolbar featureCameraToolbar) {
        this.toolbar = featureCameraToolbar;
    }

    public final void setUiAdjust(UIAdjust uIAdjust) {
        this.uiAdjust = uIAdjust;
    }

    public final void setZoom(FeatureCameraZoom featureCameraZoom) {
        this.zoom = featureCameraZoom;
    }

    public FeatureCamera(FeatureCameraMusic featureCameraMusic, FeatureCameraEffect featureCameraEffect, FeatureCameraAlbum featureCameraAlbum, FeatureCameraCountDown featureCameraCountDown, FeatureCameraBeauty featureCameraBeauty, FeatureCameraFilter featureCameraFilter, FeatureCameraScan featureCameraScan, FeatureCameraSpeed featureCameraSpeed, FeatureLivePhoto featureLivePhoto, FeatureCameraSettings featureCameraSettings, FeatureCameraToolbar featureCameraToolbar, FeatureCameraTab featureCameraTab, Boolean bool, FeatureCameraCustomStorage featureCameraCustomStorage, FeatureCameraRatio featureCameraRatio, FeatureCameraZoom featureCameraZoom, FeatureCameraMob featureCameraMob, CameraPrompt cameraPrompt, UIAdjust uIAdjust, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, FeatureCameraFlash featureCameraFlash, Boolean bool9, FeatureCameraEncodeSetting featureCameraEncodeSetting) {
        this.music = featureCameraMusic;
        this.effect = featureCameraEffect;
        this.album = featureCameraAlbum;
        this.countDown = featureCameraCountDown;
        this.beauty = featureCameraBeauty;
        this.filter = featureCameraFilter;
        this.scan = featureCameraScan;
        this.speed = featureCameraSpeed;
        this.livePhoto = featureLivePhoto;
        this.advanceSettings = featureCameraSettings;
        this.toolbar = featureCameraToolbar;
        this.tab = featureCameraTab;
        this.rotateContent = bool;
        this.customStorage = featureCameraCustomStorage;
        this.ratio = featureCameraRatio;
        this.zoom = featureCameraZoom;
        this.mob = featureCameraMob;
        this.cameraPrompt = cameraPrompt;
        this.uiAdjust = uIAdjust;
        this.canUseGlCache = bool2;
        this.needRestoreFromCrash = bool3;
        this.blockShowMicPermission = bool4;
        this.aIGCEnableShootMode = bool5;
        this.handsFreeChangeRecordDuration = bool6;
        this.forceSetPhotoRecordMode = bool7;
        this.disableRecordDockerTips = bool8;
        this.flash = featureCameraFlash;
        this.disableCameraGl = bool9;
        this.encodeSetting = featureCameraEncodeSetting;
    }
}
