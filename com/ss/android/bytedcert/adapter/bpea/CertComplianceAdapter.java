package com.ss.android.bytedcert.adapter.bpea;

import android.app.Activity;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioRecord;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.audiorecord.AudioRecordEntry;
import com.bytedance.bpea.entry.api.camera.Camera1Entry;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.bpea.entry.api.permission.PermissionEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cert.manager.ablity.ICertCompliance;

/* loaded from: classes30.dex */
public class CertComplianceAdapter implements ICertCompliance {
    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public Camera openCamera() {
        try {
            return Camera1Entry.open(TokenCert.with("bpea-cert_take_photo_and_video"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.bytedcert.ada.bp.CertComplianceAdapter$CameraCompliance", "opcam", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public void releaseCamera(Camera camera) {
        if (camera != null) {
            try {
                Camera1Entry.release(camera, TokenCert.with("bpea-cert_take_photo_and_video"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.bytedcert.ada.bp.CertComplianceAdapter$CameraCompliance", "releaseCamera", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public void releaseRecord(AudioRecord audioRecord) {
        if (audioRecord != null) {
            try {
                AudioRecordEntry.release(audioRecord, TokenCert.with("bpea-cert_record_audio"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.bytedcert.ada.bp.CertComplianceAdapter$AudioRecordCompliance", "releaseRecord", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public void startRecord(AudioRecord audioRecord) {
        if (audioRecord != null) {
            try {
                AudioRecordEntry.startRecording(audioRecord, TokenCert.with("bpea-cert_record_audio"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.bytedcert.ada.bp.CertComplianceAdapter$AudioRecordCompliance", "strec", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public void stopRecord(AudioRecord audioRecord) {
        if (audioRecord != null) {
            try {
                AudioRecordEntry.stop(audioRecord, TokenCert.with("bpea-cert_record_audio"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.bytedcert.ada.bp.CertComplianceAdapter$AudioRecordCompliance", "storec", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public Camera openCamera(int i) {
        try {
            return Camera1Entry.open(i, TokenCert.with("bpea-cert_take_photo_and_video"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.bytedcert.ada.bp.CertComplianceAdapter$CameraCompliance", "opcam", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public Sensor getDefaultSensor(SensorManager sensorManager, int i) {
        Sensor defaultSensor = null;
        if (sensorManager != null) {
            try {
                defaultSensor = SensorEntry.Companion.getDefaultSensor(sensorManager, i, TokenCert.with("bpea-cert_sensor_get_phone_orientation"));
                return defaultSensor;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.bytedcert.ada.bp.CertComplianceAdapter$DeviceCompliance", "getDefaultSensor", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return defaultSensor;
    }

    @Override // com.ss.android.cert.manager.ablity.ICertCompliance
    public void requestPermissions(Activity activity, String[] strArr, int i) {
        try {
            PermissionEntry.requestPermissionsByActivityCompat(activity, strArr, i, TokenCert.with("bpea-cert_request_camera_permission"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.bytedcert.ada.bp.CertComplianceAdapter$PermissionCompliance", "reper4", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
