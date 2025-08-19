package com.ss.android.cert.manager.bpea;

import android.app.Activity;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioRecord;
import androidx.core.app.ActivityCompat;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.cert.manager.ablity.ICertCompliance;
import com.xiaomi.push.BuildConfig;

/* loaded from: classes14.dex */
public class DefaultCertCompliance implements ICertCompliance {
    /* renamed from: com_ss_android_cert_manager_bpea_DefaultCertCompliance_-1054725069_android_hardware_Camera_release, reason: not valid java name */
    public static void m753x400e6c1(Camera camera) {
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
        extraInfo.setHashTokenValue(-1054725069);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            camera.release();
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_ss_android_cert_manager_bpea_DefaultCertCompliance_-1064703638_android_media_AudioRecord_stop, reason: not valid java name */
    public static void m754xda2b2a51(AudioRecord audioRecord) throws IllegalStateException {
        if (HeliosOptimize.shouldSkip(100401, audioRecord)) {
            audioRecord.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100401, audioRecord, objArr)) {
            audioRecord.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1064703638);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.stop();
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_ss_android_cert_manager_bpea_DefaultCertCompliance_-1221269335_android_hardware_Camera_open, reason: not valid java name */
    public static Camera m755x831f8187(int i) {
        if (HeliosOptimize.shouldSkip(100100, Camera.class)) {
            return Camera.open(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100100, Camera.class, objArr)) {
            return Camera.open(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Landroid/hardware/Camera;");
        extraInfo.setHashTokenValue(-1221269335);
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

    /* renamed from: com_ss_android_cert_manager_bpea_DefaultCertCompliance_-1290233616_android_hardware_Camera_open, reason: not valid java name */
    public static Camera m756x5d753806() {
        if (HeliosOptimize.shouldSkip(100100, Camera.class)) {
            return Camera.open();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100100, Camera.class, objArr)) {
            return Camera.open();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/hardware/Camera;");
        extraInfo.setHashTokenValue(-1290233616);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, "android.hardware.Camera", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Camera) resultPreInvoke.getReturnValue();
        }
        Camera cameraOpen = Camera.open();
        heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, cameraOpen, extraInfo, true);
        return cameraOpen;
    }

    /* renamed from: com_ss_android_cert_manager_bpea_DefaultCertCompliance_-1581785654_android_media_AudioRecord_startRecording, reason: not valid java name */
    public static void m757xdc0efb3e(AudioRecord audioRecord) throws IllegalStateException {
        if (HeliosOptimize.shouldSkip(100400, audioRecord)) {
            audioRecord.startRecording();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100400, audioRecord, objArr)) {
            audioRecord.startRecording();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1581785654);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.startRecording();
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_ss_android_cert_manager_bpea_DefaultCertCompliance_-855887441_android_media_AudioRecord_release, reason: not valid java name */
    public static void m758x3ac63842(AudioRecord audioRecord) {
        if (HeliosOptimize.shouldSkip(100403, audioRecord)) {
            audioRecord.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100403, audioRecord, objArr)) {
            audioRecord.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-855887441);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.release();
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, null, extraInfo, true);
        }
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public Camera openCamera() {
        return m756x5d753806();
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public void releaseCamera(Camera camera) {
        if (camera == null) {
            return;
        }
        m753x400e6c1(camera);
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public void releaseRecord(AudioRecord audioRecord) {
        if (audioRecord == null) {
            return;
        }
        m758x3ac63842(audioRecord);
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public void startRecord(AudioRecord audioRecord) throws IllegalStateException {
        if (audioRecord == null) {
            return;
        }
        m757xdc0efb3e(audioRecord);
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public void stopRecord(AudioRecord audioRecord) throws IllegalStateException {
        if (audioRecord == null) {
            return;
        }
        m754xda2b2a51(audioRecord);
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public Camera openCamera(int i) {
        return m755x831f8187(i);
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public Sensor getDefaultSensor(SensorManager sensorManager, int i) {
        if (sensorManager == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, i);
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public void requestPermissions(Activity activity, String[] strArr, int i) {
        ActivityCompat.requestPermissions(activity, strArr, i);
    }
}
