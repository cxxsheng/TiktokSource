package com.bytedance.common.util;

import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes41.dex */
public class KitKatV19Compat {
    public static BaseImpl mImpl = new KitKatImpl();

    public static class BaseImpl {
        public void setWebContentsDebuggingEnabled(boolean z) {
        }

        public BaseImpl() {
        }
    }

    public static class KitKatImpl extends BaseImpl {
        public KitKatImpl() {
            super();
        }

        @Override // com.bytedance.common.util.KitKatV19Compat.BaseImpl
        public void setWebContentsDebuggingEnabled(boolean z) {
            try {
                WebView.setWebContentsDebuggingEnabled(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti.KitKatV19Compat$KitKatImpl", "setWebContentsDebuggingEnabled", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        mImpl.setWebContentsDebuggingEnabled(z);
    }
}
