package com.bytedance.ies.im.core.core;

import X.InterfaceC20412414nH;
import X.InterfaceC20414314na;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Message;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GlobalCommandMsgObserver implements InterfaceC20414314na {
    public static final GlobalCommandMsgObserver LIZ = new GlobalCommandMsgObserver();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(40));

    @Override // X.InterfaceC20412414nH
    public final void LIZ(Message msgBody, CommandMessage commandMessage, int i) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        Iterator it = ((CopyOnWriteArraySet) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC20412414nH) it.next()).LIZ(msgBody, commandMessage, i);
        }
    }
}
