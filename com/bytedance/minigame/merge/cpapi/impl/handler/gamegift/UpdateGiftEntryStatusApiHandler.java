package com.bytedance.minigame.merge.cpapi.impl.handler.gamegift;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsUpdateGiftEntryStatusApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class UpdateGiftEntryStatusApiHandler extends AbsUpdateGiftEntryStatusApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateGiftEntryStatusApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiEntityInfo) {
        super(apiRuntime, apiEntityInfo);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiEntityInfo, "apiEntityInfo");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsUpdateGiftEntryStatusApiHandler
    public void handleApi(AbsUpdateGiftEntryStatusApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        GameGiftService gameGiftService = (GameGiftService) getContext().getService(GameGiftService.class);
        Boolean bool = paramParser.visible;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.visible");
        gameGiftService.updateGameGiftEntryStatus(bool.booleanValue());
        callbackOk();
    }
}
