package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rtc;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.rtc.RtcCtxService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateRtcEngineApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CreateRtcEngineApiHandler extends AbsCreateRtcEngineApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateRtcEngineApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsCreateRtcEngineApiHandler
    public ApiCallbackData handleApi(AbsCreateRtcEngineApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        RtcCtxService rtcCtxService = (RtcCtxService) getContext().getService(RtcCtxService.class);
        String appId = paramParser.getAppId();
        if (TextUtils.isEmpty(appId)) {
            appId = "5dc114b50538d600388f7b18";
        }
        int iCreateRtcEngine = rtcCtxService.createRtcEngine(appId);
        if (iCreateRtcEngine == 0) {
            return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
        }
        return ApiCallbackData.Builder.Companion.createFail(getApiName(), "call createRtcEngine fail", iCreateRtcEngine).build();
    }
}
