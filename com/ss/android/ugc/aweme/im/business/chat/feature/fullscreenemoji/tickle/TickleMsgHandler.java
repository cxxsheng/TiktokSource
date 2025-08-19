package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle;

import X.C1725190ut0;
import X.InterfaceC1725130usu;
import X.InterfaceC1725230ut4;
import X.InterfaceC1725340utF;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TickleMsgHandler implements InterfaceC1725130usu {
    public final SessionInfo LIZ;
    public final ListApi LIZIZ;
    public final ListLogicApi LIZJ;
    public final InjectionAware LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC1725130usu
    public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
        Intrinsics.checkNotNullParameter(player, "player");
    }

    @Override // X.InterfaceC1725130usu
    public final void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC1725130usu
    public final int LIZJ() {
        return C1725190ut0.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x032b A[EDGE_INSN: B:122:0x032b->B:113:0x032b BREAK  A[LOOP:1: B:95:0x02ea->B:105:0x0308]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0274  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0ut4, java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v3 */
    @Override // X.InterfaceC1725130usu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1725230ut4 LIZLLL(X.InterfaceC1711580uX3 r32) {
        /*
            Method dump skipped, instructions count: 835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleMsgHandler.LIZLLL(X.0uX3):X.0ut4");
    }

    @Override // X.InterfaceC1725130usu
    public final boolean LIZIZ(Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return TickleMsgHandlerKt.LIZ(interfaceC1725230ut4, "TickleMsgHandler", callback);
    }

    public TickleMsgHandler(SessionInfo sessionInfo, ListApi listApi, ListLogicApi listLogicApi, InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.LIZ = sessionInfo;
        this.LIZIZ = listApi;
        this.LIZJ = listLogicApi;
        this.LIZLLL = injectionAware;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 258));
    }
}
