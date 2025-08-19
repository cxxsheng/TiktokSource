package com.ss.bytertc.base.media.camera;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.SystemClock;
import android.util.AndroidException;
import android.util.Range;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.ss.bytertc.base.media.Size;
import com.ss.bytertc.base.media.camera.CameraEnumerationAndroid;
import com.ss.bytertc.base.media.camera.CameraVideoCapturer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes30.dex */
public class Camera2Enumerator implements CameraEnumerator {
    public static final Map<String, List<CameraEnumerationAndroid.CaptureFormat>> cachedSupportedFormats = new HashMap();
    public final CameraManager cameraManager;
    public final Context context;

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public String[] getDeviceNames() {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager != null) {
                return cameraManager.getCameraIdList();
            }
        } catch (AndroidException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.Camera2Enumerator", "getDeviceNames", "android/util/AndroidException", ProfileManager.VERSION);
            RXLogging.e("Camera2Enumerator", "Camera access exception: " + e);
        }
        return new String[0];
    }

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(String str) {
        return getSupportedFormats(this.context, str);
    }

    public Camera2Enumerator(Context context) {
        this.context = context;
        this.cameraManager = (CameraManager) context.getSystemService("camera");
    }

    public static List<Size> convertSizes(android.util.Size[] sizeArr) {
        ArrayList arrayList = new ArrayList();
        for (android.util.Size size : sizeArr) {
            arrayList.add(new Size(size.getWidth(), size.getHeight()));
        }
        return arrayList;
    }

    public static int getFpsUnitFactor(Range<Integer>[] rangeArr) {
        if (rangeArr.length == 0 || ((Integer) rangeArr[0].getUpper()).intValue() < 1000) {
            return 1000;
        }
        return 1;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public int getDeviceOrientation(String str) {
        return ((Integer) getCameraCharacteristics(str).get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
    }

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public boolean isBackFacing(String str) {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(str);
        if (cameraCharacteristics != null && ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public boolean isFrontFacing(String str) {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(str);
        if (cameraCharacteristics != null && ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return true;
        }
        return false;
    }

    private CameraCharacteristics getCameraCharacteristics(String str) {
        try {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager != null) {
                return cameraManager.getCameraCharacteristics(str);
            }
            return null;
        } catch (AndroidException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.Camera2Enumerator", "getCameraCharacteristics", "android/util/AndroidException", ProfileManager.VERSION);
            RXLogging.e("Camera2Enumerator", "Camera access exception: " + e);
            return null;
        }
    }

    public static List<Size> getSupportedSizes(CameraCharacteristics cameraCharacteristics) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        ((Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue();
        android.util.Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
        if (outputSizes == null) {
            return null;
        }
        return convertSizes(outputSizes);
    }

    public static boolean isSupported(Context context) throws CameraAccessException {
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        try {
            for (String str : cameraManager.getCameraIdList()) {
                if (((Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2) {
                    return false;
                }
            }
            return true;
        } catch (AndroidException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.Camera2Enumerator", "isSupported", "android/util/AndroidException", ProfileManager.VERSION);
            RXLogging.e("Camera2Enumerator", "Camera access exception: " + e);
            return false;
        }
    }

    @Override // com.ss.bytertc.base.media.camera.CameraEnumerator
    public CameraVideoCapturer createCapturer(String str, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler) {
        return new Camera2Capturer(this.context, str, cameraEventsHandler);
    }

    public static List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(Context context, String str) {
        return getSupportedFormats((CameraManager) context.getSystemService("camera"), str);
    }

    public static List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> convertFramerates(Range<Integer>[] rangeArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (Range<Integer> range : rangeArr) {
            arrayList.add(new CameraEnumerationAndroid.CaptureFormat.FramerateRange(((Integer) range.getLower()).intValue() * i, ((Integer) range.getUpper()).intValue() * i));
        }
        return arrayList;
    }

    public static List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(CameraManager cameraManager, String str) {
        long outputMinFrameDuration;
        int iRound;
        Map<String, List<CameraEnumerationAndroid.CaptureFormat>> map = cachedSupportedFormats;
        synchronized (map) {
            if (map.containsKey(str)) {
                return map.get(str);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Get supported formats for camera index ");
            sb.append(str);
            sb.append(".");
            RXLogging.i("Camera2Enumerator", StringBuilderCache.release(sb));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> listConvertFramerates = convertFramerates(rangeArr, getFpsUnitFactor(rangeArr));
                List<Size> supportedSizes = getSupportedSizes(cameraCharacteristics);
                Iterator<CameraEnumerationAndroid.CaptureFormat.FramerateRange> it = listConvertFramerates.iterator();
                int iMax = 0;
                while (it.hasNext()) {
                    iMax = Math.max(iMax, it.next().max);
                }
                ArrayList arrayList = new ArrayList();
                for (Size size : supportedSizes) {
                    try {
                        outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(SurfaceTexture.class, new android.util.Size(size.width, size.height));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.Camera2Enumerator", "getSupportedFormats", "java/lang/Exception", ProfileManager.VERSION);
                        outputMinFrameDuration = 0;
                    }
                    if (outputMinFrameDuration == 0) {
                        iRound = iMax;
                    } else {
                        iRound = ((int) Math.round(1.0E9d / outputMinFrameDuration)) * 1000;
                    }
                    arrayList.add(new CameraEnumerationAndroid.CaptureFormat(size.width, size.height, 0, iRound));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Format: ");
                    sb2.append(size.width);
                    sb2.append("x");
                    sb2.append(size.height);
                    sb2.append("@");
                    sb2.append(iRound);
                    RXLogging.i("Camera2Enumerator", StringBuilderCache.release(sb2));
                }
                cachedSupportedFormats.put(str, arrayList);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Get supported formats for camera index ");
                sb3.append(str);
                sb3.append(" done. Time spent: ");
                sb3.append(jElapsedRealtime2 - jElapsedRealtime);
                sb3.append(" ms.");
                RXLogging.i("Camera2Enumerator", StringBuilderCache.release(sb3));
                return arrayList;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.ba.med.cam1.Camera2Enumerator", "getSupportedFormats", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getCameraCharacteristics(): ");
                sb4.append(e2);
                RXLogging.e("Camera2Enumerator", StringBuilderCache.release(sb4));
                return new ArrayList();
            }
        }
    }
}
