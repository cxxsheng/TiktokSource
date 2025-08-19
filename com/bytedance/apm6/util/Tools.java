package com.bytedance.apm6.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public final class Tools {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Tools_<clinit>_sHandler");
        LIZ = transmitHandler;
    }

    public static void runOnUiThread(Runnable runnable) {
        LIZ.post(runnable);
    }

    public static byte[] LIZ(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    return str.getBytes("UTF-8");
                }
                return null;
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.uti.Tools", "safeGetBytes", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                return str.getBytes();
            }
        }
        return null;
    }
}
