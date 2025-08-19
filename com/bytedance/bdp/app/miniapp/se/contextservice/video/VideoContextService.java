package com.bytedance.bdp.app.miniapp.se.contextservice.video;

import X.C0IYC;
import X.C0IYD;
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
public final class VideoContextService extends ContextService<BdpAppContext> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoContextService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void sendVideoMountEventToJsCore(String from) {
        RenderType renderType;
        Intrinsics.checkNotNullParameter(from, "from");
        String currentWebViewUrl = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentWebViewUrl();
        if (currentWebViewUrl == null) {
            currentWebViewUrl = "";
        }
        C0IYC c0iyc = new C0IYC();
        c0iyc.LIZ.put("webViewUrl", currentWebViewUrl);
        c0iyc.LIZ.put("from", from);
        BdpCpApiInvokeParam bdpCpApiInvokeParam = new BdpCpApiInvokeParam(c0iyc.LIZ);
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
                    bdpAnnieContainerService.sendMsgToLynxTmaCore(getAppContext(), "onVideoMount", bdpCpApiInvokeParam.toJson().toJson());
                    return;
                }
                return;
            }
        }
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime(), "onVideoMount", bdpCpApiInvokeParam).build());
    }

    public final void sendVideoPublishEventToJsCore(String from) {
        RenderType renderType;
        Intrinsics.checkNotNullParameter(from, "from");
        String currentWebViewUrl = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentWebViewUrl();
        if (currentWebViewUrl == null) {
            currentWebViewUrl = "";
        }
        C0IYD c0iyd = new C0IYD();
        c0iyd.LIZ.put("webViewUrl", currentWebViewUrl);
        c0iyd.LIZ.put("from", from);
        BdpCpApiInvokeParam bdpCpApiInvokeParam = new BdpCpApiInvokeParam(c0iyd.LIZ);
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
                    bdpAnnieContainerService.sendMsgToLynxTmaCore(getAppContext(), "onVideoPublish", bdpCpApiInvokeParam.toJson().toJson());
                    return;
                }
                return;
            }
        }
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime(), "onVideoPublish", bdpCpApiInvokeParam).build());
    }
}
