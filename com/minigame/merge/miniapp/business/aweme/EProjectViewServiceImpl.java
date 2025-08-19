package com.minigame.merge.miniapp.business.aweme;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.EProjectViewService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnCardProfileStateChangeApiInvokeParamBuilder;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class EProjectViewServiceImpl extends EProjectViewService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.EProjectViewService
    public void onProfileCardClose(String str) {
        LIZ("close", str);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.EProjectViewService
    public void onProfileCardError(String str) {
        LIZ("error", str);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.EProjectViewService
    public void onProfileCardOpen(String str) {
        LIZ("open", str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EProjectViewServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(String str, String str2) {
        OnCardProfileStateChangeApiInvokeParamBuilder onCardProfileStateChangeApiInvokeParamBuilderCreate = OnCardProfileStateChangeApiInvokeParamBuilder.create();
        onCardProfileStateChangeApiInvokeParamBuilderCreate.status(str);
        onCardProfileStateChangeApiInvokeParamBuilderCreate.message(str2);
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore("onCardProfileStateChange", onCardProfileStateChangeApiInvokeParamBuilderCreate.build().toJson().toString());
    }
}
