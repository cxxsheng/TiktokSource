package com.bytedance.minigame.merge.cpapi.impl.handler.revisit;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.revisit.RevisitService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowRevisitGuideApiHandler;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ShowRevisitGuideApiHandler extends AbsShowRevisitGuideApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Chain<String> chainShowRevisitGuide = ((RevisitService) getContext().getService(RevisitService.class)).showRevisitGuide();
        chainShowRevisitGuide.runOnCPU();
        chainShowRevisitGuide.onLifecycleOnlyDestroy(getContext());
        chainShowRevisitGuide.map(new ALambdaS948S0100000_11(this, 295)).start(new ALambdaS895S0100000_11(this, 55));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowRevisitGuideApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
