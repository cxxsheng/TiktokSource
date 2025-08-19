package com.bytedance.live.livelink.kmp.impl.extend.chorus;

import X.C0P2L;
import X.C21223317um;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class ClientMixChorusManager$init$3 extends FunctionReferenceImpl implements Function1<C0P2L, Unit> {
    public ClientMixChorusManager$init$3(Object obj) {
        super(1, obj, ClientMixChorusManager.class, "onStartMixStream", "onStartMixStream(Lcom/bytedance/live/livelink/kmp/api/base/event/Event;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0P2L c0p2l) {
        invoke2(c0p2l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0P2L p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ClientMixChorusManager clientMixChorusManager = (ClientMixChorusManager) this.receiver;
        clientMixChorusManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartMixStream, isSingleChorusStarted:");
        sb.append(clientMixChorusManager.LIZJ);
        sb.append(", chorusCanStart:");
        sb.append(clientMixChorusManager.LIZ());
        C21223317um.LIZJ(4, "ClientMixChorusManager", StringBuilderCache.release(sb), null);
        if (!clientMixChorusManager.LIZJ && clientMixChorusManager.LIZ()) {
            clientMixChorusManager.LIZIZ();
            clientMixChorusManager.LIZJ = true;
        }
    }
}
