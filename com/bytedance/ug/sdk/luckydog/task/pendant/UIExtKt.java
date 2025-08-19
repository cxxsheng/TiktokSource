package com.bytedance.ug.sdk.luckydog.task.pendant;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class UIExtKt {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UIExtKt_<clinit>_HANDLER");
        LIZ = transmitHandler;
    }

    public static final void ensureMainThread(final Function0<Unit> function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            function0.invoke();
        } else {
            LuckyDogLogger.i("LuckyDogUIExt", "ensureMainThread not int main thread");
            LIZ.post(new Runnable() { // from class: X.07nl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                }
            });
        }
    }
}
