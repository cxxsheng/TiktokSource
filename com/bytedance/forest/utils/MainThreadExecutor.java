package com.bytedance.forest.utils;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class MainThreadExecutor {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MainThreadExecutor$handler$2) new Function0<Handler>() { // from class: com.bytedance.forest.utils.MainThreadExecutor$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MainThreadExecutor$handler$2_invoke");
            return transmitHandler;
        }
    });
    public final ConcurrentLinkedQueue<Runnable> LIZIZ = new ConcurrentLinkedQueue<>();
}
