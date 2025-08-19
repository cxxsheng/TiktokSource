package com.bytedance.minigame.merge.cpapi.impl.handler.innerability;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsPreloadMiniProgramApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PreloadMiniProgramApiHandler extends AbsPreloadMiniProgramApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadMiniProgramApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsPreloadMiniProgramApiHandler
    public void handleApi(AbsPreloadMiniProgramApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((InnerService) getContext().getService(InnerService.class)).preloadMiniProgram(apiInvokeInfo.getJsonParams().toString(), new InnerService.ICallbackResult() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.innerability.PreloadMiniProgramApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService.ICallbackResult
            public void onSuccess(JSONObject jSONObject) {
                PreloadMiniProgramApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService.ICallbackResult
            public void onFail(Integer num, String str) {
                if (Intrinsics.areEqual(str, "Empty app list")) {
                    PreloadMiniProgramApiHandler.this.callbackEmptyAppList();
                    return;
                }
                if (Intrinsics.areEqual(str, "No valid appid")) {
                    PreloadMiniProgramApiHandler.this.callbackNoValidAppId();
                    return;
                }
                PreloadMiniProgramApiHandler preloadMiniProgramApiHandler = PreloadMiniProgramApiHandler.this;
                if (str == null) {
                    str = "unknown";
                }
                preloadMiniProgramApiHandler.callbackInternalError(str);
            }
        });
    }
}
