package com.ss.android.ugc.aweme.services.camera;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentCameraInitConfig {
    public final Context activityContext;
    public MomentCameraSetting cameraSetting;
    public String certCloseCamera;
    public String certOpenCamera;
    public String certSwitchCamera;
    public boolean disableRefactorRecorder;
    public boolean displayFill;
    public boolean enableTitian;
    public final LifecycleOwner lifecycleOwner;
    public Function2<? super Integer, ? super SingleCameraDeviceInfo, Unit> onCameraInfoGet;
    public long shootFlashDuration;
    public long shootFlashOnDelay;
    public boolean useTextureView;
    public boolean useVideoCameraMode;

    public final Context getActivityContext() {
        return this.activityContext;
    }

    public final MomentCameraSetting getCameraSetting() {
        return this.cameraSetting;
    }

    public final String getCertCloseCamera() {
        return this.certCloseCamera;
    }

    public final String getCertOpenCamera() {
        return this.certOpenCamera;
    }

    public final String getCertSwitchCamera() {
        return this.certSwitchCamera;
    }

    public final boolean getDisableRefactorRecorder() {
        return this.disableRefactorRecorder;
    }

    public final boolean getDisplayFill() {
        return this.displayFill;
    }

    public final boolean getEnableTitian() {
        return this.enableTitian;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final Function2<Integer, SingleCameraDeviceInfo, Unit> getOnCameraInfoGet() {
        return this.onCameraInfoGet;
    }

    public final long getShootFlashDuration() {
        return this.shootFlashDuration;
    }

    public final long getShootFlashOnDelay() {
        return this.shootFlashOnDelay;
    }

    public final boolean getUseTextureView() {
        return this.useTextureView;
    }

    public final boolean getUseVideoCameraMode() {
        return this.useVideoCameraMode;
    }

    public final void setDisableRefactorRecorder(boolean z) {
        this.disableRefactorRecorder = z;
    }

    public final void setDisplayFill(boolean z) {
        this.displayFill = z;
    }

    public final void setEnableTitian(boolean z) {
        this.enableTitian = z;
    }

    public final void setOnCameraInfoGet(Function2<? super Integer, ? super SingleCameraDeviceInfo, Unit> function2) {
        this.onCameraInfoGet = function2;
    }

    public final void setShootFlashDuration(long j) {
        this.shootFlashDuration = j;
    }

    public final void setShootFlashOnDelay(long j) {
        this.shootFlashOnDelay = j;
    }

    public final void setUseTextureView(boolean z) {
        this.useTextureView = z;
    }

    public final void setUseVideoCameraMode(boolean z) {
        this.useVideoCameraMode = z;
    }

    public final void setCameraSetting(MomentCameraSetting momentCameraSetting) {
        Intrinsics.checkNotNullParameter(momentCameraSetting, "<set-?>");
        this.cameraSetting = momentCameraSetting;
    }

    public final void setCertCloseCamera(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.certCloseCamera = str;
    }

    public final void setCertOpenCamera(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.certOpenCamera = str;
    }

    public final void setCertSwitchCamera(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.certSwitchCamera = str;
    }

    public MomentCameraInitConfig(Context activityContext, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.activityContext = activityContext;
        this.lifecycleOwner = lifecycleOwner;
        this.cameraSetting = new MomentCameraSetting();
        this.shootFlashOnDelay = 500L;
        this.shootFlashDuration = 800L;
        this.certOpenCamera = "";
        this.certCloseCamera = "";
        this.certSwitchCamera = "";
    }
}
