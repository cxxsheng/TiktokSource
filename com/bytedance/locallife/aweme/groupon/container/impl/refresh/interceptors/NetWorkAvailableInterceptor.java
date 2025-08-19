package com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors;

import X.AbstractC972300bIf;
import X.C370490EXs;
import X.C972280bId;
import X.C972440bIt;
import X.C972460bIv;
import X.C973600bKl;
import X.InterfaceC973680bKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes17.dex */
public final class NetWorkAvailableInterceptor extends AbstractC972300bIf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetWorkAvailableInterceptor(InterfaceC973680bKt interfaceC973680bKt, C973600bKl event, C972280bId c972280bId) {
        super(interfaceC973680bKt, event, c972280bId);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.AbstractC972300bIf
    public final Object LIZ(GrouponRefreshEngine grouponRefreshEngine, C972460bIv c972460bIv, Continuation<? super C370490EXs> continuation) {
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "NetWorkAvailableInterceptor");
        }
        if (!C972440bIt.LIZ || NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            return null;
        }
        RefreshType refreshType = this.LIZIZ.LIZIZ;
        if (refreshType == RefreshType.PULL_DOWN || refreshType == RefreshType.CLICK_BOTTOM_NAV) {
            NoticeSessionUtilsKt.runOnMain(this, AFLambdaS304S0000000_8.get$arr$(109));
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) grouponRefreshEngine.LIZJ.getValue(), null, null, new NetWorkAvailableInterceptor$process$3(this, null), 3, null);
        return new C370490EXs(false, "network not available");
    }
}
