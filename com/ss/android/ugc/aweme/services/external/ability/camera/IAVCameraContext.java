package com.ss.android.ugc.aweme.services.external.ability.camera;

/* loaded from: classes9.dex */
public interface IAVCameraContext {
    boolean getCameraAutoOpenOrCloseByLifecycle();

    AVCameraModeType getCameraModeType();

    int[] getCameraRenderSize();

    AVCameraFacing getDefaultCameraFacing();

    boolean getDontUseVendorCameraType();
}
