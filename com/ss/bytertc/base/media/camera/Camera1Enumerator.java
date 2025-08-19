package com.ss.bytertc.base.media.camera;

import android.hardware.Camera;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.ss.bytertc.base.media.Size;
import com.ss.bytertc.base.media.camera.CameraEnumerationAndroid;
import com.ss.bytertc.base.media.camera.CameraVideoCapturer;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class Camera1Enumerator implements CameraEnumerator {
    public static List<List<CameraEnumerationAndroid.CaptureFormat>> cachedSupportedFormats;
    public final boolean captureToTexture;
    public final boolean isDesktopMode;

    public static Camera com_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_open(int i) {
        if (HeliosOptimize.shouldSkip(100100, Camera.class)) {
            return Camera.open(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100100, Camera.class, objArr)) {
            return Camera.open(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Landroid/hardware/Camera;");
        extraInfo.setHashTokenValue(1246460393);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, "android.hardware.Camera", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Camera) resultPreInvoke.getReturnValue();
        }
        Camera cameraOpen = Camera.open(i);
        heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, cameraOpen, extraInfo, true);
        return cameraOpen;
    }

    public static void com_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_release(Camera camera) {
        if (HeliosOptimize.shouldSkip(100101, camera)) {
            camera.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100101, camera, objArr)) {
            camera.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1246460393);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            camera.release();
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, null, extraInfo, true);
        }
    }

    public Camera1Enumerator() {
        this(true, false);
    }

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public String[] getDeviceNames() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
            String deviceName = getDeviceName(i);
            if (deviceName != null) {
                arrayList.add(deviceName);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Index: ");
                sb.append(i);
                sb.append(". ");
                sb.append(deviceName);
                RXLogging.w("Camera1Enumerator", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Index: ");
                sb2.append(i);
                sb2.append(". Failed to query camera name.");
                RXLogging.e("Camera1Enumerator", StringBuilderCache.release(sb2));
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public int getDeviceOrientation(String str) {
        return getCameraInfo(getCameraIndex(str)).orientation;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(String str) {
        return getSupportedFormats(getCameraIndex(str));
    }

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public boolean isBackFacing(String str) {
        Camera.CameraInfo cameraInfo = getCameraInfo(getCameraIndex(str));
        if (cameraInfo != null && cameraInfo.facing == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public boolean isFrontFacing(String str) {
        Camera.CameraInfo cameraInfo = getCameraInfo(getCameraIndex(str));
        if (cameraInfo != null && cameraInfo.facing == 1) {
            return true;
        }
        return false;
    }

    public static List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> convertFramerates(List<int[]> list) {
        ArrayList arrayList = new ArrayList();
        for (int[] iArr : list) {
            arrayList.add(new CameraEnumerationAndroid.CaptureFormat.FramerateRange(iArr[0], iArr[1]));
        }
        return arrayList;
    }

    public static List<Size> convertSizes(List<Camera.Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size : list) {
            arrayList.add(new Size(size.width, size.height));
        }
        return arrayList;
    }

    public static int getCameraIndex(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCameraIndex: ");
        sb.append(str);
        RXLogging.w("Camera1Enumerator", StringBuilderCache.release(sb));
        for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
            if (str.equals(getDeviceName(i))) {
                return i;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("No such camera: ");
        sb2.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public static Camera.CameraInfo getCameraInfo(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
            return cameraInfo;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.Camera1Enumerator", "getCameraInfo", "java/lang/Exception", ProfileManager.VERSION);
            RXLogging.e("Camera1Enumerator", "getCameraInfo failed on index " + i, e);
            return null;
        }
    }

    public static String getDeviceName(int i) {
        String str;
        Camera.CameraInfo cameraInfo = getCameraInfo(i);
        if (cameraInfo == null) {
            return null;
        }
        if (cameraInfo.facing == 1) {
            str = "front";
        } else {
            str = "back";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Camera ");
        sb.append(i);
        sb.append(", Facing ");
        sb.append(str);
        sb.append(", Orientation ");
        sb.append(cameraInfo.orientation);
        return StringBuilderCache.release(sb);
    }

    public static synchronized List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(int i) {
        if (cachedSupportedFormats == null) {
            cachedSupportedFormats = new ArrayList();
            for (int i2 = 0; i2 < Camera.getNumberOfCameras(); i2++) {
                cachedSupportedFormats.add(enumerateFormats(i2));
            }
        }
        return cachedSupportedFormats.get(i);
    }

    public static List<CameraEnumerationAndroid.CaptureFormat> enumerateFormats(int i) {
        int i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get supported formats for camera index ");
        sb.append(i);
        sb.append(".");
        RXLogging.w("Camera1Enumerator", StringBuilderCache.release(sb));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Camera cameraCom_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_open = null;
        try {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Opening camera with index ");
                sb2.append(i);
                RXLogging.w("Camera1Enumerator", StringBuilderCache.release(sb2));
                cameraCom_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_open = com_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_open(i);
                Camera.Parameters parameters = cameraCom_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_open.getParameters();
                com_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_release(cameraCom_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_open);
                ArrayList arrayList = new ArrayList();
                if (parameters != null) {
                    try {
                        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
                        int i3 = 0;
                        if (supportedPreviewFpsRange != null) {
                            int[] iArr = supportedPreviewFpsRange.get(supportedPreviewFpsRange.size() - 1);
                            i3 = iArr[0];
                            i2 = iArr[1];
                        } else {
                            i2 = 0;
                        }
                        for (Camera.Size size : parameters.getSupportedPreviewSizes()) {
                            arrayList.add(new CameraEnumerationAndroid.CaptureFormat(size.width, size.height, i3, i2));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.Camera1Enumerator", "enumerateFormats", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getSupportedFormats() failed on camera index ");
                        sb3.append(i);
                        RXLogging.e("Camera1Enumerator", StringBuilderCache.release(sb3), e);
                    }
                }
                RXLogging.w("Camera1Enumerator", "Get supported formats for camera index " + i + " done. Time spent: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms.");
                return arrayList;
            } catch (RuntimeException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.ba.med.cam1.Camera1Enumerator", "enumerateFormats", "java/lang/RuntimeException", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Open camera failed on camera index ");
                sb4.append(i);
                RXLogging.e("Camera1Enumerator", StringBuilderCache.release(sb4), e2);
                ArrayList arrayList2 = new ArrayList();
                if (cameraCom_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_open != null) {
                    com_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_release(cameraCom_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_open);
                }
                return arrayList2;
            }
        } catch (Throwable th) {
            if (cameraCom_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_open != null) {
                com_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_release(cameraCom_ss_bytertc_base_media_camera_Camera1Enumerator_1246460393_android_hardware_Camera_open);
            }
            throw th;
        }
    }

    public Camera1Enumerator(boolean z, boolean z2) {
        this.captureToTexture = z;
        this.isDesktopMode = z2;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public CameraVideoCapturer createCapturer(String str, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler) {
        return new Camera1Capturer(str, cameraEventsHandler, this.captureToTexture, this.isDesktopMode);
    }
}
