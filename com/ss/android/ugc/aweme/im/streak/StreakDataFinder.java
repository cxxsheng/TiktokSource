package com.ss.android.ugc.aweme.im.streak;

import X.C1723450uqC;
import X.C970260bFN;
import android.os.Bundle;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS148S1100000_23;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class StreakDataFinder {
    public static final StreakDataFinder LIZ = new StreakDataFinder();

    public static void LIZIZ(final Function0 function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0Jb9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }

    public static void LIZ(String conversationId, final Function1 resultCallback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null) {
            resultCallback.invoke(conversationLJII);
        } else {
            C1723450uqC.LIZ().LJIIIIZZ(conversationId, new IRequestListener<Conversation>() { // from class: com.ss.android.ugc.aweme.im.streak.StreakDataFinder$findConversation$2$1
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    ThreadExtensionKt.LIZ(new ALambdaS842S0100000_11(resultCallback, (Function1<? super Bundle, Unit>) 478));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    ThreadExtensionKt.LIZ(new ALambdaS537S0200000_12((Function1) resultCallback, (Function1<? super Conversation, Unit>) conversation, (Conversation) 49));
                }
            });
        }
    }

    public static void LIZJ(String str, Function1 block, boolean z) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (str == null) {
            str = "";
        }
        LIZLLL(str, new ALambdaS907S0100000_23(block, (Function1<Object, ? extends Object>) 425), z);
    }

    public static void LIZLLL(String conversationId, Function1 block, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(block, "block");
        if (z) {
            LIZ(conversationId, new ALambdaS148S1100000_23(conversationId, (String) block, (Function1<? super C970260bFN, Unit>) 9));
        } else {
            LIZ(conversationId, new ALambdaS148S1100000_23(conversationId, (String) block, (Function1<? super C970260bFN, Unit>) 10));
        }
    }
}
