package com.bytedance.minigame.merge.cpapi.impl.handler.media.video;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreatePreloadVideoTaskApiHandler;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CreatePreloadVideoTaskApiHandler extends AbsCreatePreloadVideoTaskApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreatePreloadVideoTaskApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreatePreloadVideoTaskApiHandler
    public void handleApi(AbsCreatePreloadVideoTaskApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpPool.runOnMain(new ALambdaS320S0300000_47(this, paramParser, apiInvokeInfo, 13));
    }
}
