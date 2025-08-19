package com.ss.android.ugc.aweme.im.extension;

import X.RunnableC503540Ji9;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ThreadExtensionKt {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadExtensionKt_<clinit>_mainHandler");
        LIZ = transmitHandler;
    }

    public static final void postOnUiThread(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZ.post(new RunnableC503540Ji9(block));
    }

    public static final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            block.invoke();
        } else {
            LIZ.post(new RunnableC503540Ji9(block));
        }
    }
}
