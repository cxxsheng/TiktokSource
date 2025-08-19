package com.bytedance.bdp.serviceapi.hostimpl.bpea;

import android.hardware.Camera;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;

/* loaded from: classes30.dex */
public interface BdpBpeaCameraService extends BdpBpeaService {
    void closeCamera2(CameraDevice cameraDevice, String str);

    Camera openCamera(int i, String str);

    void openCamera2(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler, String str2);

    void releaseCamera(Camera camera, String str);
}
