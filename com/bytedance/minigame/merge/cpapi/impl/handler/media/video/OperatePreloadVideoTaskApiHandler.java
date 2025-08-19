package com.bytedance.minigame.merge.cpapi.impl.handler.media.video;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperatePreloadVideoTaskApiHandler;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OperatePreloadVideoTaskApiHandler extends AbsOperatePreloadVideoTaskApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperatePreloadVideoTaskApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperatePreloadVideoTaskApiHandler
    public void handleApi(AbsOperatePreloadVideoTaskApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.operationType;
        if (str.hashCode() == 92611376 && str.equals("abort")) {
            BdpPool.runOnMain(new ALambdaS560S0200000_35(this, paramParser, 29));
        } else {
            callbackData(AbsApiHandler.Companion.buildParamInvalid(getApiName(), "operation"));
        }
    }
}
