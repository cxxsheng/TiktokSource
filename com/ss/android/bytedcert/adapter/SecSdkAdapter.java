package com.ss.android.bytedcert.adapter;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cert.manager.ablity.ISecSdkConfig;
import com.ss.android.common.applog.AppLog;

/* loaded from: classes3.dex */
public class SecSdkAdapter implements ISecSdkConfig {
    @Override // com.ss.android.cert.manager.ablity.ISecSdkConfig
    public void report(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                str = String.valueOf(AppLog.getAppId());
            }
            MSManagerUtils.get(str).report(str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.bytedcert.ada.SecSdkAdapter", "r", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0HFz] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0HFz] */
    @Override // com.ss.android.cert.manager.ablity.ISecSdkConfig
    public void postEventMessage(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                str = String.valueOf(AppLog.getAppId());
            }
            MSManager mSManager = MSManagerUtils.get(str);
            int iHashCode = str2.hashCode();
            if (iHashCode != -1594493098) {
                if (iHashCode == 763582638 && str2.equals("camera_preview")) {
                    try {
                        mSManager.postEventMessage(new Object() { // from class: X.0HFz
                        });
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.bytedcert.ada.SecSdkAdapter", "postEventMessage", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return;
                    }
                }
                return;
            }
            if (str2.equals("camera_create")) {
                try {
                    mSManager.postEventMessage(new Object() { // from class: X.0HFz
                    });
                    return;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.bytedcert.ada.SecSdkAdapter", "postEventMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    return;
                }
            }
            return;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.bytedcert.ada.SecSdkAdapter", "postEventMessage", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
        }
        CatcherTrace.reportThrowable(th3, "c.s.a.bytedcert.ada.SecSdkAdapter", "postEventMessage", "java/lang/Throwable", ProfileManager.VERSION);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
    }
}
