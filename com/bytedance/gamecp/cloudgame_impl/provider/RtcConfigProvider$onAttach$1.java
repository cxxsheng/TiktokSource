package com.bytedance.gamecp.cloudgame_impl.provider;

import X.C129G;
import X.InterfaceC197421125w;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes35.dex */
public /* synthetic */ class RtcConfigProvider$onAttach$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public RtcConfigProvider$onAttach$1(Object obj) {
        super(0, obj, RtcConfigProvider.class, "onMultiLinkAudiencePreInitRtc", "onMultiLinkAudiencePreInitRtc()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InterfaceC197421125w interfaceC197421125w = ((C129G) this.receiver).a;
        if (interfaceC197421125w != null) {
            interfaceC197421125w.LJJIIZ(CloudGameCloseReason.Companion.fromSuc("onMultiLinkAudience", CloudGameCloseStatus.USER_STOP));
        }
    }
}
