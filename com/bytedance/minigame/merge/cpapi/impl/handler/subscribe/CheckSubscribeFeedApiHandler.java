package com.bytedance.minigame.merge.cpapi.impl.handler.subscribe;

import X.AbstractC2300901Ev7;
import X.C2300941EvB;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService;
import kotlin.jvm.internal.ALambdaS1032S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CheckSubscribeFeedApiHandler extends AbstractC2300901Ev7 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckSubscribeFeedApiHandler(IApiRuntime apiRuntime, ApiInfoEntity appInfoEntity) {
        super(apiRuntime, appInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(appInfoEntity, "appInfoEntity");
    }

    @Override // X.AbstractC2300901Ev7
    public void handleApi(C2300941EvB paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((SubscribeFeedService) getContext().getService(SubscribeFeedService.class)).getSubscribeFeedStatus(paramParser.LIZ, new SubscribeFeedModel(null, paramParser.LIZIZ, paramParser.LIZJ, null), new ALambdaS1032S0100000_50(this, 6));
    }
}
