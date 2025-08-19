package com.bytedance.pangle.download;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class b {
    public static volatile b e;
    public final Map<String, Long> a = new ConcurrentHashMap();
    public final Handler b;
    public final Map<String, Runnable> c;
    public final Map<String, Runnable> d;

    public static b a() {
        if (e == null) {
            synchronized (b.class) {
                if (e == null) {
                    e = new b();
                }
            }
        }
        return e;
    }

    public b() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "b_<init>_b");
        this.b = transmitHandler;
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
    }
}
