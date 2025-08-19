package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsUcGetOrderStatusApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class UcGetOrderStatusApiHandler extends AbsUcGetOrderStatusApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UcGetOrderStatusApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsUcGetOrderStatusApiHandler
    public void handleApi(AbsUcGetOrderStatusApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        String strHandleEvent;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        UcEventListener ucEventListener = UcManager.getInst().getUcEventListener();
        if (ucEventListener != null && (strHandleEvent = ucEventListener.handleEvent(getApiName(), apiInvokeInfo.getJsonParams().toString())) != null) {
            AbsUcGetOrderStatusApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsUcGetOrderStatusApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.code(Integer.valueOf(Integer.parseInt(strHandleEvent)));
            callbackOk(callbackParamBuilderCreate.build());
        } else {
            AbsUcGetOrderStatusApiHandler.CallbackParamBuilder callbackParamBuilderCreate2 = AbsUcGetOrderStatusApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate2.code(9);
            callbackOk(callbackParamBuilderCreate2.build());
        }
    }
}
