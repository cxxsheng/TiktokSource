package com.bytedance.live.livelink.kmp.impl.extend.chorus;

import X.C0P2L;
import X.C642820P3d;
import com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class ClientMixChorusManager$init$2 extends FunctionReferenceImpl implements Function1<C0P2L, Unit> {
    public ClientMixChorusManager$init$2(Object obj) {
        super(1, obj, ClientMixChorusManager.class, "onClientMixedDataFrame", "onClientMixedDataFrame(Lcom/bytedance/live/livelink/kmp/api/base/event/Event;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0P2L c0p2l) {
        invoke2(c0p2l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0P2L p0) {
        HashMap<String, Object> map;
        byte[] bArr;
        CustomWorkThread customWorkThread;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ClientMixChorusManager clientMixChorusManager = (ClientMixChorusManager) this.receiver;
        if (!Intrinsics.areEqual(clientMixChorusManager.LIZIZ.LJIIIIZZ(), C642820P3d.LIZIZ) && (map = p0.LIZJ) != null) {
            Object obj = map.get("dataFrame");
            if ((obj instanceof byte[]) && (bArr = (byte[]) obj) != null && bArr.length != 0 && (customWorkThread = clientMixChorusManager.LJFF) != null) {
                customWorkThread.LIZ(new ALambdaS540S0200000_15(bArr, clientMixChorusManager, 79));
            }
        }
    }
}
