package com.bytedance.minigame.merge.cpapi.impl.handler.ui.titlebar;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetMenuButtonVisibilityApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SetMenuButtonVisibilityApiHandler extends AbsSetMenuButtonVisibilityApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetMenuButtonVisibilityApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSetMenuButtonVisibilityApiHandler
    public void handleApi(AbsSetMenuButtonVisibilityApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        TitleBarService titleBarService = (TitleBarService) getContext().getService(TitleBarService.class);
        Boolean bool = paramParser.visible;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.visible");
        titleBarService.setMenuButtonVisibility(bool.booleanValue());
        callbackOk();
    }
}
