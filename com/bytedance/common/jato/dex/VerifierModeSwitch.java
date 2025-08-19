package com.bytedance.common.jato.dex;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.bytedance.common.jato.JatoFeatureReporter;
import com.bytedance.common.jato.util.DeviceInfoUtils;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class VerifierModeSwitch {
    public static int sCurrentSdkVersion;
    public static volatile boolean sIsInit;
    public static int sTargetSdkVersion;

    public static void enableVerifier() {
        boolean z;
        if (!sIsInit) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (DeviceInfoUtils.getPreviewVersion() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (i >= 35 || (z && i >= 34)) {
            DexTricksNativeHolder.verifyEnable15();
        } else {
            DexTricksNativeHolder.verifyEnable();
        }
    }

    public static void disableVerifier() {
        boolean z;
        int iVerifyNone15;
        if (!sIsInit) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (DeviceInfoUtils.getPreviewVersion() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (i >= 35 || (z && i >= 34)) {
            iVerifyNone15 = DexTricksNativeHolder.verifyNone15();
        } else {
            iVerifyNone15 = DexTricksNativeHolder.verifyNone(sTargetSdkVersion, sCurrentSdkVersion);
        }
        if (JatoFeatureReporter.isEnabled()) {
            JSONObject jSONObject = new JSONObject();
            JatoFeatureReporter.putExtra(jSONObject, "sdkVersion", Integer.valueOf(i));
            JatoFeatureReporter.putExtra(jSONObject, "isPreview", Boolean.valueOf(z));
            JatoFeatureReporter.reportResult("NonVerify", iVerifyNone15, 0L, jSONObject);
        }
    }

    public static synchronized void init(Context context) {
        if (context != null) {
            if (!DeviceInfoUtils.isEmulator() && !DeviceInfoUtils.isEmulatorTrans2Arm()) {
                if (sIsInit) {
                    return;
                }
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                sCurrentSdkVersion = Build.VERSION.SDK_INT;
                sTargetSdkVersion = applicationInfo.targetSdkVersion;
                sIsInit = true;
                return;
            }
        }
        sIsInit = false;
    }
}
