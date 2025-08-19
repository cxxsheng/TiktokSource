package com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors;

import X.AbstractC972300bIf;
import X.C370490EXs;
import X.C972280bId;
import X.C972460bIv;
import X.C972550bJ4;
import X.C973600bKl;
import X.InterfaceC972900bJd;
import X.InterfaceC973680bKt;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class Scroll2TopInterceptor extends AbstractC972300bIf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Scroll2TopInterceptor(InterfaceC973680bKt interfaceC973680bKt, C973600bKl event, C972280bId c972280bId) {
        super(interfaceC973680bKt, event, c972280bId);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.AbstractC972300bIf
    public final Object LIZ(GrouponRefreshEngine grouponRefreshEngine, C972460bIv c972460bIv, Continuation<? super C370490EXs> continuation) {
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "Scroll2TopInterceptor");
        }
        if (this.LIZIZ.LIZIZ.scroll2Top() && this.LIZ != null) {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS854S0100000_23(this, 129));
            InterfaceC972900bJd interfaceC972900bJdLIZ = C972550bJ4.LIZIZ.LIZ(this.LIZ);
            if (interfaceC972900bJdLIZ != null) {
                interfaceC972900bJdLIZ.dD();
                return null;
            }
            return null;
        }
        return null;
    }
}
