package com.bytedance.minigame.merge.cpapi.impl.handler.ui.titlebar;

import android.graphics.Rect;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetMenuButtonBoundingClientRectApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetMenuButtonBoundingClientRectApiHandler extends AbsGetMenuButtonBoundingClientRectApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Rect menuButtonBoundingClientRect = ((TitleBarService) getContext().getService(TitleBarService.class)).getMenuButtonBoundingClientRect();
        AbsGetMenuButtonBoundingClientRectApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetMenuButtonBoundingClientRectApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.left(Integer.valueOf(menuButtonBoundingClientRect.left));
        callbackParamBuilderCreate.top(Integer.valueOf(menuButtonBoundingClientRect.top));
        callbackParamBuilderCreate.right(Integer.valueOf(menuButtonBoundingClientRect.right));
        callbackParamBuilderCreate.bottom(Integer.valueOf(menuButtonBoundingClientRect.bottom));
        callbackParamBuilderCreate.width(Integer.valueOf(menuButtonBoundingClientRect.right - menuButtonBoundingClientRect.left));
        callbackParamBuilderCreate.height(Integer.valueOf(menuButtonBoundingClientRect.bottom - menuButtonBoundingClientRect.top));
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetMenuButtonBoundingClientRectApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
