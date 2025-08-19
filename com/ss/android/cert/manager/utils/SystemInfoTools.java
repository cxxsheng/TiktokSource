package com.ss.android.cert.manager.utils;

import android.content.Context;
import android.hardware.Camera;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cert.manager.CertManager;
import com.ss.android.cert.manager.ablity.ICertCompliance;
import java.lang.reflect.Field;

/* loaded from: classes30.dex */
public class SystemInfoTools {
    public static long getCurrentTime() {
        return System.currentTimeMillis();
    }

    public static boolean isCameraValid() {
        boolean z = false;
        try {
            try {
                try {
                    ICertCompliance certCompliance = CertManager.getInstance().getCertCompliance();
                    if (certCompliance != null) {
                        Camera cameraOpenCamera = certCompliance.openCamera();
                        cameraOpenCamera.setParameters(cameraOpenCamera.getParameters());
                        boolean z2 = true;
                        try {
                            Field declaredField = cameraOpenCamera.getClass().getDeclaredField("mHasPermission");
                            if (declaredField != null) {
                                declaredField.setAccessible(true);
                                Object obj = declaredField.get(cameraOpenCamera);
                                if (obj != null) {
                                    if (((Boolean) obj).booleanValue()) {
                                        z = true;
                                    }
                                }
                                z2 = z;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.SystemInfoTools", "isCameraValid", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        boolean z3 = z2;
                        ICertCompliance certCompliance2 = CertManager.getInstance().getCertCompliance();
                        if (certCompliance2 != null) {
                            certCompliance2.releaseCamera(cameraOpenCamera);
                            return z3;
                        }
                        throw new NullPointerException("cert compliance is null");
                    }
                    throw new NullPointerException("cert compliance is null");
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.cer.man.ut.SystemInfoTools", "isCameraValid", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    if (0 != 0) {
                        ICertCompliance certCompliance3 = CertManager.getInstance().getCertCompliance();
                        if (certCompliance3 != null) {
                            certCompliance3.releaseCamera(null);
                            return false;
                        }
                        throw new NullPointerException("cert compliance is null");
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        ICertCompliance certCompliance4 = CertManager.getInstance().getCertCompliance();
                        if (certCompliance4 == null) {
                            throw new NullPointerException("cert compliance is null");
                        }
                        certCompliance4.releaseCamera(null);
                        throw th;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.cer.man.ut.SystemInfoTools", "isCameraValid", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.cer.man.ut.SystemInfoTools", "isCameraValid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
    }

    public static boolean isCameraValid(Context context) {
        if (ContextCompat.checkSelfPermission(context, "android.permission.CAMERA") == 0) {
            return true;
        }
        return false;
    }
}
