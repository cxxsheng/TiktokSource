package com.bytedance.minigame.merge.cpapi.impl.handler.extconfig;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetExtConfigApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.helper.CpApiDataHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GetExtConfigTwinApiHandler extends AbsGetExtConfigApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetExtConfigTwinApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetExtConfigApiHandler
    public ApiCallbackData handleApi(AbsGetExtConfigApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AbsGetExtConfigApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetExtConfigApiHandler.CallbackParamBuilder.create();
        Intrinsics.checkNotNullExpressionValue(callbackParamBuilderCreate, "create()");
        JSONObject extConfigInfoJson = CpApiDataHelper.INSTANCE.getExtConfigInfoJson(getContext().getService(SandboxAppService.class).getAppContext().getAppInfo());
        if (extConfigInfoJson == null) {
            extConfigInfoJson = new JSONObject();
        }
        Boolean bool = paramParser.withFullExtInfo;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withFullExtInfo");
        if (bool.booleanValue()) {
            JSONObject extInfoJson = ((MiniProgramAppService) getContext().getService(MiniProgramAppService.class)).getExtInfoJson();
            if (extInfoJson == null) {
                extInfoJson = new JSONObject();
            }
            callbackParamBuilderCreate.fullExtInfo(extInfoJson);
        }
        callbackParamBuilderCreate.extConfig(extConfigInfoJson);
        return buildOkResult(callbackParamBuilderCreate.build());
    }
}
