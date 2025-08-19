package com.bytedance.minigame.merge.cpapi.impl.handler.extra;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.minigame.merge.appbase.service.protocol.external.entity.ExternalAppInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCheckAppInstallApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ApiCheckAppInstallHandler extends AbsCheckAppInstallApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiCheckAppInstallHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCheckAppInstallApiHandler
    public void handleApi(AbsCheckAppInstallApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (TextUtils.isEmpty(paramParser.packageName)) {
            callbackData(AbsApiHandler.Companion.buildParamsIsRequired(getApiName(), "packageName"));
            return;
        }
        LaunchExternalAppService launchExternalAppService = (LaunchExternalAppService) getContext().getService(LaunchExternalAppService.class);
        Application applicationContext = getContext().getApplicationContext();
        String str = paramParser.packageName;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.packageName");
        ExternalAppInfo externalAppInfo = launchExternalAppService.getExternalAppInfo(applicationContext, str);
        AbsCheckAppInstallApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCheckAppInstallApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.installed(Boolean.valueOf(externalAppInfo.isInstalled));
        Boolean bool = paramParser.withMetaData;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withMetaData");
        if (bool.booleanValue()) {
            callbackParamBuilderCreate.metaDataInfo(externalAppInfo.metaData);
        }
        callbackOk(callbackParamBuilderCreate.build());
    }
}
