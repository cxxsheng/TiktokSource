package com.xiaomi.camera.sdk;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.xiaomi.camera.sdk.MiCamera;
import com.xiaomi.camera.sdk.bean.BeautyConfig;
import com.xiaomi.camera.sdk.bean.MiHFpsInfo;
import com.xiaomi.camera.sdk.bean.Mode;
import com.xiaomi.extensions.MiCameraDeviceWrapper;
import com.xiaomi.extensions.MiCustomFpsRange;
import com.xiaomi.extensions.vendortag.CameraCharacteristicsVendorTags;
import com.xiaomi.extensions.vendortag.CaptureRequestVendorTags;
import com.xiaomi.extensions.vendortag.CaptureResultVendorTags;
import com.xiaomi.extensions.vendortag.VendorTag;
import com.xiaomi.extensions.vendortag.VendorTagHelper;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes30.dex */
public class MiCamera {
    public static int mLibExtensionVersion;
    public MiCameraDeviceWrapper mCameraDevices;
    public String mCameraID;
    public CameraManager mCameraManager;
    public DefaultSizeContainer mDefaultSizeContainer;
    public int mMode;

    public static void android_hardware_camera2_CameraManager_fork_by_transmit_openCamera(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler) throws CameraAccessException {
        if (stateCallback != null) {
            CallbackContextCarrier.captureAndSet(stateCallback);
        }
        com_xiaomi_camera_sdk_MiCamera_334231529_android_hardware_camera2_CameraManager_openCamera(cameraManager, str, stateCallback, handler);
    }

    public static void com_xiaomi_camera_sdk_MiCamera_334231529_android_hardware_camera2_CameraManager_openCamera(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler) throws CameraAccessException {
        if (HeliosOptimize.shouldSkip(100206, cameraManager)) {
            cameraManager.openCamera(str, stateCallback, handler);
            return;
        }
        Object[] objArr = {str, stateCallback, handler};
        if (HeliosOptimize.shouldSkip(100206, cameraManager, objArr)) {
            cameraManager.openCamera(str, stateCallback, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(334231529);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            cameraManager.openCamera(str, stateCallback, handler);
            heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, null, extraInfo, true);
        }
    }

    private boolean isCurrentModeIgnoreParam() {
        return false;
    }

    public static int getMultiCameraOperation() {
        return MultiCameraCapabilities.getMultiCameraOperation();
    }

    public List<Integer> getSupportedAlgoList() {
        return getSupportedAlgoList(this.mMode, this.mCameraID);
    }

    public boolean isSdkEnable() {
        MiCameraDeviceWrapper miCameraDeviceWrapper = this.mCameraDevices;
        if (miCameraDeviceWrapper != null && miCameraDeviceWrapper.isAlgoEnable()) {
            return true;
        }
        return false;
    }

    public static int getLibExtensionsVersion() throws NoSuchFieldException, SecurityException {
        int i = mLibExtensionVersion;
        if (i > 0) {
            return i;
        }
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        try {
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.xiaomi.extensions.BuildConfig");
            } catch (ClassNotFoundException unused) {
            }
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                try {
                    clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.camera.extensions.impl.BuildConfig");
                } catch (ClassNotFoundException unused2) {
                }
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                    return 0;
                }
            }
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("VERSION_CODE");
            if (declaredField != null) {
                try {
                    declaredField.setAccessible(true);
                    mLibExtensionVersion = declaredField.getInt(BuildConfig.class);
                } catch (IllegalAccessException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return mLibExtensionVersion;
            }
        } catch (NoSuchFieldException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return 0;
    }

    public List<String> getFNubmer() {
        return Arrays.asList("1.0", HTTP.VERSION, "1.2", "1.4", "1.6", "1.8", "2", "2.2", "2.5", "2.8", "3.2", "3.5", "4", "4.5", "5.0", "5.6", "6.3", "7.1", "8", GeckoXAdapter.DEFAULT_BUCKET_ID, "10", "11", "13", "14", "16");
    }

    public List<Integer> getSupportedModeList() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        for (Field field : Mode.class.getFields()) {
            try {
                int i = field.getInt(Mode.class);
                if (isModeSupported(i)) {
                    arrayList.add(Integer.valueOf(i));
                }
            } catch (IllegalAccessException unused) {
            }
        }
        return arrayList;
    }

    public int getCameraLensType(String str) {
        if (!isSdkEnable()) {
            return -1;
        }
        return this.mCameraDevices.getCameraLensType(str);
    }

    private int getFacing(String str) {
        try {
            Integer num = (Integer) this.mCameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
            if (num != null) {
                return num.intValue();
            }
            return 1;
        } catch (CameraAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 1;
        }
    }

    public static boolean isHDRDetected(CaptureResult captureResult) {
        Byte b;
        if (getLibExtensionsVersion() <= 40 || (b = (Byte) VendorTagHelper.getValueQuietly(captureResult, CaptureResultVendorTags.HDR_DETECTED)) == null || b.byteValue() == 0) {
            return false;
        }
        return true;
    }

    public static boolean isHDREffected(CaptureResult captureResult) {
        Integer num;
        if (getLibExtensionsVersion() <= 40 || (num = (Integer) VendorTagHelper.getValueQuietly(captureResult, CaptureResultVendorTags.HDR_MODE)) == null || num.intValue() == 0) {
            return false;
        }
        return true;
    }

    public void applyCommonParam(CaptureRequest.Builder builder) {
        if (isSdkEnable() && this.mMode >= 65290) {
            VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.SESSION_OPERATION, Integer.valueOf(this.mMode));
        }
    }

    public boolean isAlgoSupported(int i) {
        return isAlgoSupported(this.mMode, this.mCameraID, i);
    }

    public MiCamera(Context context) {
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        this.mCameraManager = cameraManager;
        try {
            VendorTagHelper.getValueSafely(cameraManager.getCameraCharacteristics("0"), CameraCharacteristicsVendorTags.MIVI_VERSION);
            this.mCameraDevices = new MiCameraDeviceWrapper(context);
            if (getLibExtensionsVersion() <= 41) {
                this.mDefaultSizeContainer = new DefaultSizeContainer(context);
            }
        } catch (CameraAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (NoClassDefFoundError unused) {
        }
    }

    public String getCameraIdByType(int i) throws CameraAccessException {
        if (!isSdkEnable()) {
            return null;
        }
        if (getLibExtensionsVersion() > 50) {
            return this.mCameraDevices.getCameraIdByType(i);
        }
        try {
            for (String str : this.mCameraManager.getCameraIdList()) {
                if (getCameraLensType(str) == i) {
                    return str;
                }
            }
        } catch (CameraAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }

    public boolean isModeSupported(int i) throws CameraAccessException {
        try {
            for (String str : this.mCameraManager.getCameraIdList()) {
                if (isModeSupported(i, str)) {
                    return true;
                }
            }
        } catch (CameraAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return false;
    }

    public List<MiHFpsInfo> getSupportedHFpsRange(String str) {
        if (!isSdkEnable()) {
            return new ArrayList();
        }
        List<MiCustomFpsRange> hFpsRanges = this.mCameraDevices.getHFpsRanges(str);
        if (hFpsRanges == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (MiCustomFpsRange miCustomFpsRange : hFpsRanges) {
            if (miCustomFpsRange != null) {
                arrayList.add(new MiHFpsInfo(miCustomFpsRange.getWidth(), miCustomFpsRange.getHeight(), miCustomFpsRange.getFpsMax()));
            }
        }
        return arrayList;
    }

    public void applyBokehFNumble(CaptureRequest.Builder builder, String str) {
        applyBokehFNumber(builder, str);
    }

    public void applyBokehFNumber(CaptureRequest.Builder builder, String str) {
        if (getLibExtensionsVersion() <= 41 || !isSdkEnable()) {
            return;
        }
        applyCommonParam(builder);
        if (isCurrentModeIgnoreParam()) {
            return;
        }
        VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.BOKEH_F_NUMBER, str);
    }

    public List<Size> getCaptureSize(int i, String str) {
        if (getLibExtensionsVersion() > 41) {
            return this.mCameraDevices.getCaptureSize(i, str);
        }
        return this.mDefaultSizeContainer.getCaptureSize(i, str);
    }

    public List<Size> getContinuousYUVSize(int i, String str) {
        if (getLibExtensionsVersion() > 41) {
            return this.mCameraDevices.getContinueYuvSize(i, str);
        }
        return this.mDefaultSizeContainer.getContinueYuvSize(i, str);
    }

    public List<Size> getPreviewSize(int i, String str) {
        if (getLibExtensionsVersion() > 41) {
            return this.mCameraDevices.getPreviewSize(i, str);
        }
        return this.mDefaultSizeContainer.getPreviewSize(i, str);
    }

    public List<Integer> getSupportedAlgoList(int i, String str) {
        if (!isSdkEnable()) {
            return new ArrayList();
        }
        return this.mCameraDevices.getSupportedAlgoList(i, str);
    }

    public List<Size> getVideoSize(int i, String str) {
        if (getLibExtensionsVersion() > 41) {
            return this.mCameraDevices.getVideoSize(i, str);
        }
        return this.mDefaultSizeContainer.getVideoSize(i, str);
    }

    public boolean isAlgoConflict(int i, int i2) {
        if (!isSdkEnable()) {
            return false;
        }
        return isAlgoConflict(this.mMode, i, i2);
    }

    public boolean isModeSupported(int i, String str) {
        if (getLibExtensionsVersion() > 41) {
            return this.mCameraDevices.isModeSupported(i, str);
        }
        return false;
    }

    public void applyBeauty(CaptureRequest.Builder builder, BeautyConfig beautyConfig) {
        if (!isSdkEnable()) {
            return;
        }
        applyCommonParam(builder);
        if (beautyConfig == null || isCurrentModeIgnoreParam()) {
            return;
        }
        int skinSmooth = beautyConfig.getSkinSmooth();
        int faceSlimRatio = beautyConfig.getFaceSlimRatio();
        if (!isAlgoSupported(2)) {
            skinSmooth = 0;
            faceSlimRatio = 0;
        }
        VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.BEAUTY_SKIN_SMOOTH, Integer.valueOf(skinSmooth));
        VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.BEAUTY_SLIM_FACE_RATIO, Integer.valueOf(faceSlimRatio));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    public void applyBokehFront(CaptureRequest.Builder builder, boolean z) {
        if (!isSdkEnable()) {
            return;
        }
        applyCommonParam(builder);
        if (isCurrentModeIgnoreParam()) {
            return;
        }
        ?? r4 = z;
        if (!isAlgoSupported(4)) {
            r4 = 0;
        }
        VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.BOKEH_ENABLE, Integer.valueOf((int) r4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void applyDepurpleParam(CaptureRequest.Builder builder, boolean z) {
        if (!isSdkEnable() || isCurrentModeIgnoreParam()) {
            return;
        }
        byte b = z;
        if (!isAlgoSupported(64)) {
            b = 0;
        }
        VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.DEPURPLE_ENBALE, Byte.valueOf(b));
    }

    public void applyDeviceOrientation(CaptureRequest.Builder builder, int i) {
        if (getLibExtensionsVersion() <= 41 || !isSdkEnable()) {
            return;
        }
        applyCommonParam(builder);
        if (isCurrentModeIgnoreParam()) {
            return;
        }
        VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.DEVICE_ORIENTATION, Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    public void applyHDR(CaptureRequest.Builder builder, boolean z) {
        if (!isSdkEnable()) {
            return;
        }
        applyCommonParam(builder);
        if (isCurrentModeIgnoreParam()) {
            return;
        }
        ?? r4 = z;
        if (!isAlgoSupported(1)) {
            r4 = 0;
        } else if (z) {
            r4 = z;
            if (Build.VERSION.SDK_INT >= 26) {
                builder.set(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
                r4 = z;
            }
        }
        VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.HDR_MODE, Integer.valueOf((int) r4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    public void applyMFNR(CaptureRequest.Builder builder, boolean z) {
        if (!isSdkEnable()) {
            return;
        }
        applyCommonParam(builder);
        if (isCurrentModeIgnoreParam()) {
            return;
        }
        ?? r4 = z;
        if (!isAlgoSupported(32)) {
            r4 = 0;
        } else if (z) {
            r4 = z;
            if (Build.VERSION.SDK_INT >= 26) {
                builder.set(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
                r4 = z;
            }
        }
        VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.MFNR_ENBALE, Integer.valueOf((int) r4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    public void applyNightMode(CaptureRequest.Builder builder, boolean z) {
        if (!isSdkEnable()) {
            return;
        }
        applyCommonParam(builder);
        if (isCurrentModeIgnoreParam()) {
            return;
        }
        ?? r4 = z;
        if (!isAlgoSupported(8)) {
            r4 = 0;
        } else if (z) {
            r4 = z;
            if (Build.VERSION.SDK_INT >= 26) {
                builder.set(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
                r4 = z;
            }
        }
        VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.NIGHT_ENABLE, Integer.valueOf((int) r4));
    }

    public void applyVideoHDR10(CaptureRequest.Builder builder, boolean z) {
        byte b;
        if (getLibExtensionsVersion() <= 41 || !isSdkEnable() || isCurrentModeIgnoreParam()) {
            return;
        }
        VendorTag vendorTag = CaptureRequestVendorTags.HDR_VIDEO_MODE;
        if (z) {
            b = 2;
        } else {
            b = 0;
        }
        VendorTagHelper.setValueSafely(builder, vendorTag, Byte.valueOf(b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    public void applyVideoStabilization(CaptureRequest.Builder builder, boolean z) {
        if (!isSdkEnable()) {
            return;
        }
        applyCommonParam(builder);
        if (isCurrentModeIgnoreParam()) {
            return;
        }
        ?? r4 = z;
        if (!isAlgoSupported(16)) {
            r4 = 0;
        }
        builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, Integer.valueOf((int) r4));
    }

    public void applyVideoBokeh(CaptureRequest.Builder builder, float f) {
        boolean z;
        if (getLibExtensionsVersion() <= 41 || !isSdkEnable() || isCurrentModeIgnoreParam()) {
            return;
        }
        int i = 0;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (f >= 0.0f && f <= 100.0f) {
            if (getFacing(this.mCameraID) != 0) {
                VendorTag vendorTag = CaptureRequestVendorTags.VIDEO_BOKEH_REAR_ENBALE;
                if (z) {
                    i = 6;
                }
                VendorTagHelper.setValueSafely(builder, vendorTag, Integer.valueOf(i));
                VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.VIDEO_BOKEH_REAR_PARAM, Integer.valueOf((int) f));
                return;
            }
            VendorTag vendorTag2 = CaptureRequestVendorTags.VIDEO_BOKEH_FRONT_ENBALE;
            if (z) {
                i = 6;
            }
            VendorTagHelper.setValueSafely(builder, vendorTag2, Integer.valueOf(i));
            VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.VIDEO_BOKEH_FRONT_PARAM, Float.valueOf(f));
        }
    }

    public void openCamera(String str, CameraDevice.StateCallback stateCallback, Handler handler) throws CameraAccessException {
        this.mCameraID = str;
        android_hardware_camera2_CameraManager_fork_by_transmit_openCamera(this.mCameraManager, str, stateCallback, handler);
    }

    public boolean isAlgoConflict(int i, int i2, int i3) {
        if (!isSdkEnable()) {
            return false;
        }
        return this.mCameraDevices.isAlgoConflict(i, i2, i3);
    }

    public boolean isAlgoSupported(int i, String str, int i2) {
        if (!isSdkEnable()) {
            return false;
        }
        return this.mCameraDevices.isAlgoSupported(i, str, i2);
    }

    public static /* synthetic */ void lambda$createCaptureSession$0(CameraDevice cameraDevice, List list, CameraCaptureSession.StateCallback stateCallback) throws CameraAccessException {
        try {
            TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
            QmiHandler.setName2(transmitHandler, "MiCamera_lambda$createCaptureSession$0");
            cameraDevice.createCaptureSession(list, stateCallback, transmitHandler);
        } catch (CameraAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static /* synthetic */ void lambda$createCaptureSession$1(CameraDevice cameraDevice, List list, CameraCaptureSession.StateCallback stateCallback) throws CameraAccessException {
        try {
            TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
            QmiHandler.setName2(transmitHandler, "MiCamera_lambda$createCaptureSession$1");
            cameraDevice.createCaptureSession(list, stateCallback, transmitHandler);
        } catch (CameraAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void createCaptureSession(int i, final CameraDevice cameraDevice, CaptureRequest.Builder builder, final List<Surface> list, Executor executor, final CameraCaptureSession.StateCallback stateCallback) throws CameraAccessException {
        if (cameraDevice != null) {
            if (Build.VERSION.SDK_INT < 28) {
                executor.execute(new Runnable() { // from class: X.0w2L
                    @Override // java.lang.Runnable
                    public final void run() throws CameraAccessException {
                        MiCamera.lambda$createCaptureSession$0(cameraDevice, list, stateCallback);
                    }
                });
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Surface> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new OutputConfiguration(it.next()));
            }
            if (i >= 65290) {
                this.mMode = i;
            }
            SessionConfiguration sessionConfiguration = new SessionConfiguration(0, arrayList, executor, stateCallback);
            if (isSdkEnable()) {
                if (this.mMode >= 65290) {
                    VendorTagHelper.setValueSafely(builder, CaptureRequestVendorTags.SESSION_OPERATION, Integer.valueOf(this.mMode));
                }
                sessionConfiguration.setSessionParameters(builder.build());
            }
            cameraDevice.createCaptureSession(sessionConfiguration);
            return;
        }
        throw new IllegalArgumentException("cameraDevice can not be null!");
    }

    public void createCaptureSession(int i, final CameraDevice cameraDevice, int i2, int i3, final List<Surface> list, Executor executor, final CameraCaptureSession.StateCallback stateCallback) throws CameraAccessException {
        if (cameraDevice != null) {
            CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i2);
            if (Build.VERSION.SDK_INT < 28) {
                executor.execute(new Runnable() { // from class: X.0w2M
                    @Override // java.lang.Runnable
                    public final void run() throws CameraAccessException {
                        MiCamera.lambda$createCaptureSession$1(cameraDevice, list, stateCallback);
                    }
                });
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Surface> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new OutputConfiguration(it.next()));
            }
            if (i >= 65290) {
                this.mMode = i;
            }
            SessionConfiguration sessionConfiguration = new SessionConfiguration(i3, arrayList, executor, stateCallback);
            if (isSdkEnable()) {
                if (this.mMode >= 65290) {
                    VendorTagHelper.setValueSafely(builderCreateCaptureRequest, CaptureRequestVendorTags.SESSION_OPERATION, Integer.valueOf(this.mMode));
                }
                sessionConfiguration.setSessionParameters(builderCreateCaptureRequest.build());
            }
            cameraDevice.createCaptureSession(sessionConfiguration);
            return;
        }
        throw new IllegalArgumentException("cameraDevice can not be null!");
    }
}
