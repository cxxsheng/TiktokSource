package com.ss.android.vesdk.camera;

import X.C0RM2;
import X.C1763180vsH;
import X.C632030Oju;
import X.InterfaceC1764150vtq;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEFocusSettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESize;

/* loaded from: classes30.dex */
public interface ICameraCapture extends ICameraPreview {
    boolean LIZIZ();

    float LIZJ();

    int LIZLLL();

    void LJ(C1763180vsH c1763180vsH);

    int LJFF(InterfaceC1764150vtq interfaceC1764150vtq);

    void LJI();

    int LJII(int i);

    int LJIIIIZZ(VECameraSettings.CAMERA_FACING_ID camera_facing_id);

    int LJIIIZ(VECameraSettings.CAMERA_FLASH_MODE camera_flash_mode);

    int LJIIJ();

    void LJIIJJI();

    void LJIIL();

    void LLIIZ(C0RM2 c0rm2);

    boolean LLILL(VESize vESize);

    int focusAtPoint(VEFocusSettings vEFocusSettings);

    C632030Oju getCameraECInfo();

    VECameraSettings.CAMERA_FACING_ID getCameraFacing();

    void setCameraStateListener(VEListener.VECameraStateExtListener vECameraStateExtListener);

    void setExposureCompensation(int i);

    void setZoomListener(VERecorder.VECameraZoomListener vECameraZoomListener);

    int startZoom(float f);

    int stopPreview();

    int switchCamera();

    int switchTorch(boolean z);
}
