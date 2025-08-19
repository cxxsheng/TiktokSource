package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.live;

import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateGameLiveApiHandler;
import com.minigame.merge.miniapp.game.live.AbsGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveServiceV2;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class OperateGameLiveApiHandler extends AbsOperateGameLiveApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateGameLiveApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateGameLiveApiHandler
    public void handleApi(AbsOperateGameLiveApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        AbsGameLiveService absGameLiveService;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        IGameLiveServiceV2 iGameLiveServiceV2 = (IGameLiveServiceV2) getContext().getService(IGameLiveServiceV2.class);
        if (iGameLiveServiceV2.shouldUseNewGameLiveService()) {
            String str = paramParser.type;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.type");
            if (Intrinsics.areEqual(str, "start")) {
                iGameLiveServiceV2.showGameLiveGuidePanel(new ALambdaS895S0100000_11(this, 56));
                return;
            } else {
                callbackInvalidParam();
                return;
            }
        }
        ContextService service = getContext().getService(IGameLiveService.class);
        if ((service instanceof AbsGameLiveService) && (absGameLiveService = (AbsGameLiveService) service) != null) {
            IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
            IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
            String str2 = paramParser.type;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.type");
            absGameLiveService.operateGameLive(currentApiRuntime, apiRuntime, str2, new ALambdaS587S0200000_11(this, paramParser, 120));
            return;
        }
        callbackFeatureNotSupport();
    }
}
