package com.bytedance.minigame.merge.cpapi.impl.handler.appnavigate;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsNavigateBackMiniProgramApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NavigateBackMiniProgramApiHandler extends AbsNavigateBackMiniProgramApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigateBackMiniProgramApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsNavigateBackMiniProgramApiHandler
    public void handleApi(AbsNavigateBackMiniProgramApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((LaunchAppService) getContext().getService(LaunchAppService.class)).navigateBackMiniApp(new SandboxJsonObject(paramParser.extraData).toJson(), new LaunchAppService.NavigateMiniAppCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.appnavigate.NavigateBackMiniProgramApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService.NavigateMiniAppCallback
            public void onNavigateSuccess() {
                NavigateBackMiniProgramApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService.NavigateMiniAppCallback
            public void onNavigateInternalError(String errorInfo) {
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                NavigateBackMiniProgramApiHandler.this.callbackInternalError(errorInfo);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService.NavigateMiniAppCallback
            public void onNavigateFail(int i) {
                if (i == 1) {
                    NavigateBackMiniProgramApiHandler.this.callbackNotOpenByNavigateToMiniProgram();
                } else {
                    NavigateBackMiniProgramApiHandler.this.callbackUnknownError("onNavigateFail");
                }
            }
        });
    }
}
