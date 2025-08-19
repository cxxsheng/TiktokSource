package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rtc;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.rtc.RtcCtxService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateRtcEngineApiHandler;
import kotlin.jvm.internal.ALambdaS258S0300000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OperateRtcEngineApiHandler extends AbsOperateRtcEngineApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateRtcEngineApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateRtcEngineApiHandler
    public void handleApi(AbsOperateRtcEngineApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        RtcCtxService rtcCtxService = (RtcCtxService) getContext().getService(RtcCtxService.class);
        JSONObject dataParams = paramParser.getDataParams();
        if (dataParams == null) {
            dataParams = new JSONObject();
        }
        rtcCtxService.operateRtcEngine(paramParser.getType(), dataParams, getCurrentApiRuntime(), apiInvokeInfo.getApiRuntime(), new ALambdaS258S0300000_35(new Ref.ObjectRef(), (Ref.ObjectRef<ApiCallbackData>) this, (OperateRtcEngineApiHandler) paramParser, (AbsOperateRtcEngineApiHandler.ParamParser) 2));
    }
}
