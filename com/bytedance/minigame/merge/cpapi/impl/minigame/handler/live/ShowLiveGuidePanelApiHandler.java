package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.live;

import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsShowLiveGuidePanelApiHandler;
import com.minigame.merge.miniapp.game.live.AbsGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveServiceV2;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ShowLiveGuidePanelApiHandler extends AbsShowLiveGuidePanelApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        AbsGameLiveService absGameLiveService;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (((IGameLiveServiceV2) getContext().getService(IGameLiveServiceV2.class)).shouldUseNewGameLiveService()) {
            callbackFeatureNotSupport();
            return;
        }
        ContextService service = getContext().getService(IGameLiveService.class);
        if ((service instanceof AbsGameLiveService) && (absGameLiveService = (AbsGameLiveService) service) != null) {
            absGameLiveService.showGameLiveGuideDialog(new ALambdaS986S0100000_50(this, 7));
        } else {
            callbackFeatureNotSupport();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowLiveGuidePanelApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
