package com.ss.android.ttvecamera.xmv2;

import X.C1766350vxO;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.camera.sdk.MiCamera;

/* loaded from: classes30.dex */
public class MiSDKSingleton {
    public static volatile MiSDKSingleton LIZJ;
    public final MiCamera LIZ;
    public final boolean LIZIZ;

    public static MiSDKSingleton getInstance(Context context) {
        if (LIZJ == null) {
            synchronized (MiSDKSingleton.class) {
                if (LIZJ == null) {
                    LIZJ = new MiSDKSingleton(context);
                }
            }
        }
        return LIZJ;
    }

    public MiSDKSingleton(Context context) {
        try {
            MiCamera miCamera = new MiCamera(context);
            this.LIZ = miCamera;
            boolean zIsSdkEnable = miCamera.isSdkEnable();
            this.LIZIZ = zIsSdkEnable;
            C1766350vxO.LIZLLL("MiSDKSingleton", "mMiCamera = " + miCamera + ", mbMiCameraEnable = " + zIsSdkEnable);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.xmv2.MiSDKSingleton", "<i", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZ = null;
            this.LIZIZ = false;
            C1766350vxO.LIZJ("MiSDKSingleton", "new MiCamera failed", e);
        }
    }
}
