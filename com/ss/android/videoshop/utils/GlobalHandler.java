package com.ss.android.videoshop.utils;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes16.dex */
public class GlobalHandler {
    public static TransmitHandler LIZ;

    public static Handler getMainHandler() {
        if (LIZ == null) {
            synchronized (GlobalHandler.class) {
                if (LIZ == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "GlobalHandler_getMainHandler_sMainHandler");
                    LIZ = transmitHandler;
                }
            }
        }
        return LIZ;
    }
}
