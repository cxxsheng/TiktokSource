package com.ss.android.ugc.aweme.im.sdk.core.task;

import X.C470940ISb;
import X.C535540Ksf;
import X.InterfaceC535550Ksg;
import com.GlobalProxyLancet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class IMTaskManager {
    public static final Function0<C535540Ksf> LIZ = AFLambdaS309S0000000_12.get$arr$(249);

    @JvmStatic
    public static final void LIZ(TaskTrigger trigger) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C535540Ksf c535540KsfInvoke = LIZ.invoke();
        c535540KsfInvoke.getClass();
        Iterator<InterfaceC535550Ksg> it = c535540KsfInvoke.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC535550Ksg next = it.next();
            if (next.LIZ().contains(trigger)) {
                Intrinsics.checkNotNull(next);
                String id = next.getId();
                if (c535540KsfInvoke.LIZJ.contains(id)) {
                    AtomicInteger atomicInteger = c535540KsfInvoke.LIZJ.get(id);
                    if (atomicInteger != null) {
                        iIntValue = atomicInteger.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    next.LIZIZ();
                    if (iIntValue < 1) {
                    }
                } else {
                    c535540KsfInvoke.LIZJ.put(id, new AtomicInteger(0));
                }
                if (Intrinsics.areEqual(next.LIZJ(), Dispatchers.getUnconfined())) {
                    c535540KsfInvoke.LIZ(next);
                } else {
                    CoroutineDispatcher coroutineDispatcherLIZJ = next.LIZJ();
                    if (C470940ISb.LIZ()) {
                        if (Intrinsics.areEqual(coroutineDispatcherLIZJ, Dispatchers.getMain())) {
                            c535540KsfInvoke.LIZ(next);
                        } else {
                            BuildersKt__Builders_commonKt.launch$default(c535540KsfInvoke.LIZIZ, next.LIZJ(), null, new IMTaskChain$trigger$1$1(c535540KsfInvoke, next, null), 2, null);
                        }
                    } else if (Intrinsics.areEqual(coroutineDispatcherLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()) || Intrinsics.areEqual(coroutineDispatcherLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault())) {
                        c535540KsfInvoke.LIZ(next);
                    } else {
                        BuildersKt__Builders_commonKt.launch$default(c535540KsfInvoke.LIZIZ, next.LIZJ(), null, new IMTaskChain$trigger$1$1(c535540KsfInvoke, next, null), 2, null);
                    }
                }
            }
        }
    }
}
