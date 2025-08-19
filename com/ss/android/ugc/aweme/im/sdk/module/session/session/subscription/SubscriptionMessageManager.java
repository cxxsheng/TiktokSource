package com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription;

import X.AbstractC1861480yQp;
import X.C1859830yOA;
import X.C503630JiI;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SubscriptionBoxSessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SubscriptionMessageManager implements WeakHandler.IHandler {
    public static final SubscriptionMessageManager a = new SubscriptionMessageManager();
    public static final WeakHandler b;
    public static long c;
    public static boolean d;
    public static final SubscriptionMessageManager$runnable$1 e;

    static {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), a);
        QmiHandler.setName2(weakHandler, "SubscriptionMessageManager_<clinit>_handler");
        b = weakHandler;
        e = SubscriptionMessageManager$runnable$1.a;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 233) {
            if (!d) {
                C503630JiI.LIZIZ("SubscriptionMessageManager_checkIfShouldRequest", AFLambdaS339S0000000_41.get$arr$(411));
            }
            WeakHandler weakHandler = b;
            Message messageObtain = Message.obtain();
            messageObtain.what = 233;
            weakHandler.sendMessageDelayed(messageObtain, 180000L);
        }
    }

    public static void LIZ(String source, boolean z) {
        SubscriptionBoxSessionInteract subscriptionBoxSessionInteract;
        Intrinsics.checkNotNullParameter(source, "source");
        d = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMuteState to ");
        sb.append(z);
        sb.append(",source:");
        sb.append(source);
        IMLog.i("SubscriptionMessageMG", StringBuilderCache.release(sb));
        C1859830yOA.LJIIIIZZ().getClass();
        AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("subscription_message");
        if ((abstractC1861480yQpLJII instanceof SubscriptionBoxSessionInteract) && (subscriptionBoxSessionInteract = (SubscriptionBoxSessionInteract) abstractC1861480yQpLJII) != null) {
            subscriptionBoxSessionInteract.f10759m = z;
            subscriptionBoxSessionInteract.LJIIZILJ();
        }
    }
}
