package com.ss.android.ugc.aweme.im.pushrefresh;

import X.C1354600lFH;
import X.C1856470yIk;
import X.InterfaceC20352914dg;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMPushRefreshWsBridge implements InterfaceC20352914dg {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static final Lazy<IMPushRefreshWsBridge> b = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(365));

    @Override // X.InterfaceC20352914dg
    public void onLogConnectEvent(String str) {
        C1856470yIk.onLogConnectEvent(this, str);
    }

    @Override // X.InterfaceC20352914dg
    public final void LJIIJJI(C1354600lFH stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e3  */
    @Override // X.InterfaceC20352914dg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.bytedance.common.wschannel.model.WsChannelMsg r11, com.bytedance.im.core.model.TraceStruct r12) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.pushrefresh.IMPushRefreshWsBridge.LJ(com.bytedance.common.wschannel.model.WsChannelMsg, com.bytedance.im.core.model.TraceStruct):void");
    }
}
