package com.ss.android.ugc.aweme.feed.cache;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class FeedCacheRequestShunt {
    public static final TransmitHandler LIZ;
    public static final AtomicInteger LIZIZ;
    public static final Lazy LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedCacheRequestShunt_<clinit>_handler");
        LIZ = transmitHandler;
        LIZIZ = new AtomicInteger(0);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(811));
    }
}
