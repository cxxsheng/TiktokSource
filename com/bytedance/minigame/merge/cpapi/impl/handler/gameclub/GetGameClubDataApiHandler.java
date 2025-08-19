package com.bytedance.minigame.merge.cpapi.impl.handler.gameclub;

import X.AbstractC479060Ijl;
import X.C479010Ijg;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.appbase.service.protocol.gameclub.GameClubService;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetGameClubDataApiHandler extends AbstractC479060Ijl {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Chain<NetResult<C479010Ijg>> gameClubData = ((GameClubService) getContext().getService(GameClubService.class)).getGameClubData();
        gameClubData.runOnIO();
        gameClubData.map(new ALambdaS948S0100000_11(this, 289)).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetGameClubDataApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiEntityInfo) {
        super(apiRuntime, apiEntityInfo);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiEntityInfo, "apiEntityInfo");
    }
}
