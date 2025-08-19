package com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes12.dex */
public final class JobDisperser {
    public static final TransmitHandler LIZ;
    public static final JobDisperser$taskQueue$1 LIZIZ;
    public static boolean LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "JobDisperser_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LIZIZ = new JobDisperser$taskQueue$1();
    }
}
