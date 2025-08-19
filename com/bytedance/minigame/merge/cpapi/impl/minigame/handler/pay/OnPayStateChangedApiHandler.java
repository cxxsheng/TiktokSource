package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.pay;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOnPayStatesChangedApiHandler;
import com.minigame.merge.miniapphost.game.IGameModuleManagerService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OnPayStateChangedApiHandler extends AbsOnPayStatesChangedApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnPayStateChangedApiHandler(IApiRuntime r, ApiInfoEntity info) {
        super(r, info);
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOnPayStatesChangedApiHandler
    public void handleApi(AbsOnPayStatesChangedApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((IGameModuleManagerService) getContext().getService(IGameModuleManagerService.class)).onPayStateChanged(paramParser.state);
        callbackOk();
    }
}
