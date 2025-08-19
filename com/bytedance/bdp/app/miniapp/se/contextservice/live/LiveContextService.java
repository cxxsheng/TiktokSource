package com.bytedance.bdp.app.miniapp.se.contextservice.live;

import X.C0IYA;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LiveContextService extends ContextService<BdpAppContext> {
    public final void sendLiveMountEventToJsCore() {
        RenderType renderType;
        String currentWebViewUrl = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentWebViewUrl();
        if (currentWebViewUrl == null) {
            currentWebViewUrl = "";
        }
        C0IYA c0iya = new C0IYA();
        c0iya.LIZ.put("webViewUrl", currentWebViewUrl);
        BdpCpApiInvokeParam bdpCpApiInvokeParam = new BdpCpApiInvokeParam(c0iya.LIZ);
        BaseRenderView currentPageRenderer = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getCurrentPageRenderer();
        if (!((JscCoreService) getAppContext().getService(JscCoreService.class)).isLynxMergeRuntime()) {
            if (currentPageRenderer != null) {
                renderType = currentPageRenderer.getRenderType();
            } else {
                renderType = null;
            }
            if (renderType == RenderType.ANNIE) {
                BdpAnnieContainerService bdpAnnieContainerService = (BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class);
                if (bdpAnnieContainerService != null) {
                    bdpAnnieContainerService.sendMsgToLynxTmaCore(getAppContext(), "onLiveMount", bdpCpApiInvokeParam.toJson().toJson());
                    return;
                }
                return;
            }
        }
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime(), "onLiveMount", bdpCpApiInvokeParam).build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveContextService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
