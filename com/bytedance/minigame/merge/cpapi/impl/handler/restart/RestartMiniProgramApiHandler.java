package com.bytedance.minigame.merge.cpapi.impl.handler.restart;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RestartMiniProgramApiHandler extends AbsRestartMiniProgramApiApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        String str;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Object param = apiInvokeInfo.getParam("restartReason", String.class);
        if (param instanceof String) {
            str = (String) param;
        } else {
            str = "";
        }
        ((LaunchAppService) getContext().getService(LaunchAppService.class)).restartApp(false, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestartMiniProgramApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
