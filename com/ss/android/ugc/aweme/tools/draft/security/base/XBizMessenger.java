package com.ss.android.ugc.aweme.tools.draft.security.base;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes6.dex */
public final class XBizMessenger {
    public final MutableSharedFlow<XBizEvent> LIZ;
    public final SharedFlow<XBizEvent> LIZIZ;

    public XBizMessenger() {
        MutableSharedFlow<XBizEvent> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(5, 0, null, 6, null);
        this.LIZ = mutableSharedFlowMutableSharedFlow$default;
        this.LIZIZ = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    public final void LIZ(XBizEvent message) {
        Intrinsics.checkNotNullParameter(message, "message");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new XBizMessenger$enqueueMessage$1(this, message, null), 2, null);
    }
}
