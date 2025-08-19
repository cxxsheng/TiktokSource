package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay;

import android.os.MessageQueue;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MainThreadIdleWorker {
    public static MessageQueue LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(884));

    public static void LIZ(MessageQueue.IdleHandler r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (LIZ == null) {
            MessageQueue queue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue();
            Intrinsics.checkNotNullExpressionValue(queue, "getQueue(...)");
            LIZ = queue;
        }
        MessageQueue messageQueue = LIZ;
        if (messageQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageQueue");
            messageQueue = null;
        }
        messageQueue.addIdleHandler(r);
    }
}
