package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEncodeSetting;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraFlash;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PageCameraFeatureDSL extends FeatureCamera implements Slab {
    public static final Parcelable.Creator<PageCameraFeatureDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<PageCameraFeatureDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageCameraFeatureDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PageCameraFeatureDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PageCameraFeatureDSL[] newArray(int i) {
            return new PageCameraFeatureDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public PageCameraFeatureDSL() {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final FeatureCameraSettingsDSL advanceSettings(Function1<? super FeatureCameraSettingsDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraSettingsDSL featureCameraSettingsDSL = new FeatureCameraSettingsDSL();
        init.invoke(featureCameraSettingsDSL);
        setAdvanceSettings(featureCameraSettingsDSL);
        return featureCameraSettingsDSL;
    }

    public final FeatureCameraAlbumDSL album(Function1<? super FeatureCameraAlbumDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraAlbumDSL featureCameraAlbumDSL = new FeatureCameraAlbumDSL();
        init.invoke(featureCameraAlbumDSL);
        setAlbum(featureCameraAlbumDSL);
        return featureCameraAlbumDSL;
    }

    public final FeatureCameraBeautyDSL beauty(Function1<? super FeatureCameraBeautyDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraBeautyDSL featureCameraBeautyDSL = new FeatureCameraBeautyDSL();
        init.invoke(featureCameraBeautyDSL);
        setBeauty(featureCameraBeautyDSL);
        return featureCameraBeautyDSL;
    }

    public final CameraPromptDSL cameraPrompt(Function1<? super CameraPromptDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CameraPromptDSL cameraPromptDSL = new CameraPromptDSL();
        init.invoke(cameraPromptDSL);
        setCameraPrompt(cameraPromptDSL);
        return cameraPromptDSL;
    }

    public final FeatureCameraCountDownDSL countDown(Function1<? super FeatureCameraCountDownDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraCountDownDSL featureCameraCountDownDSL = new FeatureCameraCountDownDSL();
        init.invoke(featureCameraCountDownDSL);
        setCountDown(featureCameraCountDownDSL);
        return featureCameraCountDownDSL;
    }

    public final FeatureCameraCustomStorageDSL customStorage(Function1<? super FeatureCameraCustomStorageDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraCustomStorageDSL featureCameraCustomStorageDSL = new FeatureCameraCustomStorageDSL();
        init.invoke(featureCameraCustomStorageDSL);
        setCustomStorage(featureCameraCustomStorageDSL);
        return featureCameraCustomStorageDSL;
    }

    public final FeatureCameraEffectDSL effect(Function1<? super FeatureCameraEffectDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraEffectDSL featureCameraEffectDSL = new FeatureCameraEffectDSL();
        init.invoke(featureCameraEffectDSL);
        setEffect(featureCameraEffectDSL);
        return featureCameraEffectDSL;
    }

    public final FeatureCameraEncodeSetting encodeSetting(Function1<? super FeatureCameraEncodeSettingDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraEncodeSettingDSL featureCameraEncodeSettingDSL = new FeatureCameraEncodeSettingDSL();
        init.invoke(featureCameraEncodeSettingDSL);
        setEncodeSetting(featureCameraEncodeSettingDSL);
        return featureCameraEncodeSettingDSL;
    }

    public final FeatureCameraFilterDSL filter(Function1<? super FeatureCameraFilterDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraFilterDSL featureCameraFilterDSL = new FeatureCameraFilterDSL();
        init.invoke(featureCameraFilterDSL);
        setFilter(featureCameraFilterDSL);
        return featureCameraFilterDSL;
    }

    public final FeatureCameraFlash flash(Function1<? super FeatureCameraFlashDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraFlashDSL featureCameraFlashDSL = new FeatureCameraFlashDSL();
        init.invoke(featureCameraFlashDSL);
        setFlash(featureCameraFlashDSL);
        return featureCameraFlashDSL;
    }

    public final FeatureLivePhotoDSL livePhoto(Function1<? super FeatureLivePhotoDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureLivePhotoDSL featureLivePhotoDSL = new FeatureLivePhotoDSL();
        init.invoke(featureLivePhotoDSL);
        setLivePhoto(featureLivePhotoDSL);
        return featureLivePhotoDSL;
    }

    public final FeatureCameraMobDSL mob(Function1<? super FeatureCameraMobDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraMobDSL featureCameraMobDSL = new FeatureCameraMobDSL();
        init.invoke(featureCameraMobDSL);
        setMob(featureCameraMobDSL);
        return featureCameraMobDSL;
    }

    public final FeatureCameraMusicDSL music(Function1<? super FeatureCameraMusicDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraMusicDSL featureCameraMusicDSL = new FeatureCameraMusicDSL();
        init.invoke(featureCameraMusicDSL);
        setMusic(featureCameraMusicDSL);
        return featureCameraMusicDSL;
    }

    public final FeatureCameraRatioDSL ratio(Function1<? super FeatureCameraRatioDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraRatioDSL featureCameraRatioDSL = new FeatureCameraRatioDSL();
        init.invoke(featureCameraRatioDSL);
        setRatio(featureCameraRatioDSL);
        return featureCameraRatioDSL;
    }

    public final FeatureCameraScanDSL scan(Function1<? super FeatureCameraScanDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraScanDSL featureCameraScanDSL = new FeatureCameraScanDSL();
        init.invoke(featureCameraScanDSL);
        setScan(featureCameraScanDSL);
        return featureCameraScanDSL;
    }

    public final FeatureCameraSpeedDSL speed(Function1<? super FeatureCameraSpeedDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraSpeedDSL featureCameraSpeedDSL = new FeatureCameraSpeedDSL();
        init.invoke(featureCameraSpeedDSL);
        setSpeed(featureCameraSpeedDSL);
        return featureCameraSpeedDSL;
    }

    public final FeatureCameraTabDSL tab(Function1<? super FeatureCameraTabDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraTabDSL featureCameraTabDSL = new FeatureCameraTabDSL();
        init.invoke(featureCameraTabDSL);
        setTab(featureCameraTabDSL);
        return featureCameraTabDSL;
    }

    public final FeatureCameraToolbarDSL toolbar(Function1<? super FeatureCameraToolbarDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraToolbarDSL featureCameraToolbarDSL = new FeatureCameraToolbarDSL();
        init.invoke(featureCameraToolbarDSL);
        setToolbar(featureCameraToolbarDSL);
        return featureCameraToolbarDSL;
    }

    public final UIAdjustDSL uiAdjust(Function1<? super UIAdjustDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        UIAdjustDSL uIAdjustDSL = new UIAdjustDSL();
        init.invoke(uIAdjustDSL);
        setUiAdjust(uIAdjustDSL);
        return uIAdjustDSL;
    }

    public final FeatureCameraZoomDSL zoom(Function1<? super FeatureCameraZoomDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FeatureCameraZoomDSL featureCameraZoomDSL = new FeatureCameraZoomDSL();
        init.invoke(featureCameraZoomDSL);
        setZoom(featureCameraZoomDSL);
        return featureCameraZoomDSL;
    }
}
