package com.minigame.merge.miniapp.component.nativeview.video;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsInsertVideoPlayerApiHandler;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InsertVideoPlayerApiHandler extends AbsInsertVideoPlayerApiHandler {
    public final String LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsertVideoPlayerApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZ = "InsertVideoPlayerApiHandler";
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsInsertVideoPlayerApiHandler
    public final void handleApi(AbsInsertVideoPlayerApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpPool.runOnMain(new ALambdaS309S0300000_35(this, paramParser, apiInvokeInfo, 13));
    }
}
