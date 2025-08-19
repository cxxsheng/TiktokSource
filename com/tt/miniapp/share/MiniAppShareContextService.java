package com.tt.miniapp.share;

import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder.OnShareAppMessageApiInvokeParamBuilder;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppShareContextService extends ContextService<MiniAppContext> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppShareContextService(MiniAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void sendOnAppShareMessageEvent(OnShareAppMessageApiInvokeParamBuilder builder) {
        RenderType renderType;
        Intrinsics.checkNotNullParameter(builder, "builder");
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "builder.build()");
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
                    bdpAnnieContainerService.sendMsgToLynxTmaCore(getAppContext(), "onShareAppMessage", bdpCpApiInvokeParamBuild.toJson().toJson());
                    return;
                }
                return;
            }
        }
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime(), "onShareAppMessage", bdpCpApiInvokeParamBuild).build());
    }
}
