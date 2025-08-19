package com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors;

import X.AbstractC972300bIf;
import X.C370490EXs;
import X.C972280bId;
import X.C972460bIv;
import X.C973600bKl;
import X.InterfaceC973680bKt;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LoadingRefreshAnimInterceptor extends AbstractC972300bIf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingRefreshAnimInterceptor(InterfaceC973680bKt interfaceC973680bKt, C973600bKl event, C972280bId c972280bId) {
        super(interfaceC973680bKt, event, c972280bId);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.AbstractC972300bIf
    public final Object LIZ(GrouponRefreshEngine grouponRefreshEngine, C972460bIv c972460bIv, Continuation<? super C370490EXs> continuation) {
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "LoadingRefreshAnimInterceptor");
        }
        C973600bKl c973600bKl = this.LIZIZ;
        if (!c973600bKl.LJI && c973600bKl.LIZIZ.showLoading()) {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS854S0100000_23(this, 128));
            return null;
        }
        return null;
    }
}
