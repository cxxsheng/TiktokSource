package com.lynx.canvas.camera;

import X.C1765450vvw;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonCamera;
import com.lynx.canvas.KryptonCameraService;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.SurfaceTextureWrapper;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* loaded from: classes30.dex */
public class CameraContext {
    public KryptonCamera LIZ;

    public static native void nativeOnCameraCallback(long j, CameraContext cameraContext, int i, int i2);

    public static native void nativeOnCameraErrorCallback(long j, String str);

    public void pause() {
        this.LIZ.pause();
    }

    public void play() {
        this.LIZ.play();
    }

    public void release() {
        KryptonLLog.i("CameraContext", "CameraContext release");
        this.LIZ.release();
        this.LIZ = null;
    }

    public CameraContext(KryptonCamera kryptonCamera) {
        this.LIZ = kryptonCamera;
    }

    public void setupPreviewTexture(SurfaceTextureWrapper surfaceTextureWrapper) {
        this.LIZ.setupPreviewTexture(surfaceTextureWrapper.getSurfaceTexture());
    }

    public static void requestCamera(KryptonApp kryptonApp, long j, String str, String str2, String str3, boolean z) {
        requestCameraWithCustomSize(kryptonApp, j, str, str2, str3, z, 0, 0);
    }

    public static void requestCameraWithCustomSize(KryptonApp kryptonApp, long j, String str, String str2, String str3, boolean z, int i, int i2) {
        KryptonCamera.Config config = new KryptonCamera.Config();
        config.faceMode = str;
        config.resolution = str2;
        config.LIZ = str3;
        config.LIZIZ = new C1765450vvw(i, i2);
        config.LIZJ = z;
        KryptonCameraService kryptonCameraService = (KryptonCameraService) kryptonApp.LIZIZ(KryptonCameraService.class);
        if (kryptonCameraService == null) {
            KryptonLLog.e("CameraContext", "camera service not found");
            nativeOnCameraErrorCallback(j, "camera service not found");
            return;
        }
        KryptonCamera kryptonCameraCreateCamera = kryptonCameraService.createCamera();
        if (kryptonCameraCreateCamera == null) {
            KryptonLLog.e("CameraContext", "service create camera return null");
            nativeOnCameraErrorCallback(j, "service create camera return null");
            return;
        }
        if (!kryptonCameraCreateCamera.requestWithConfig(config)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camera request error with config: ");
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(" ");
            sb.append(str3);
            String strRelease = StringBuilderCache.release(sb);
            KryptonLLog.e("CameraContext", strRelease);
            nativeOnCameraErrorCallback(j, strRelease);
            return;
        }
        CameraContext cameraContext = new CameraContext(kryptonCameraCreateCamera);
        int width = kryptonCameraCreateCamera.getWidth();
        int height = kryptonCameraCreateCamera.getHeight();
        if (width == 0 || height == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("downgrade size origin w: ");
            sb2.append(width);
            sb2.append(" h: ");
            sb2.append(height);
            sb2.append(" resolution: ");
            sb2.append(str2);
            KryptonLLog.i("CameraContext", StringBuilderCache.release(sb2));
            if (str2.equals("low")) {
                width = 288;
                height = 352;
            } else if (!str2.equals("medium") && str2.equals("high")) {
                width = OpenOptimizeTakePhotoMaxW.OPTION_W;
                height = OpenOptimizeTakePhotoMaxH.OPTION_H;
            } else {
                height = 640;
                width = 480;
            }
        }
        nativeOnCameraCallback(j, cameraContext, width, height);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("request camera success with config: ");
        sb3.append(str);
        sb3.append(" ");
        sb3.append(str2);
        sb3.append(" ");
        sb3.append(str3);
        KryptonLLog.i("CameraContext", StringBuilderCache.release(sb3));
    }
}
