package com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors;

import X.AbstractC972300bIf;
import X.C370490EXs;
import X.C972280bId;
import X.C972460bIv;
import X.C973600bKl;
import X.InterfaceC973680bKt;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes17.dex */
public final class HomePagePrefetchInterceptor extends AbstractC972300bIf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomePagePrefetchInterceptor(InterfaceC973680bKt interfaceC973680bKt, C973600bKl event, C972280bId c972280bId) {
        super(interfaceC973680bKt, event, c972280bId);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.AbstractC972300bIf
    public final Object LIZ(GrouponRefreshEngine grouponRefreshEngine, C972460bIv c972460bIv, Continuation<? super C370490EXs> continuation) {
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "HomePagePrefetchInterceptor");
        }
        return BuildersKt__Builders_commonKt.async$default((CoroutineScope) grouponRefreshEngine.LIZJ.getValue(), null, null, new HomePagePrefetchInterceptor$process$2(c972460bIv, grouponRefreshEngine, this, null), 3, null).await(continuation);
    }
}
