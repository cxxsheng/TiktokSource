package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsUcPayCompleteApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class UcPayCompleteApiHandler extends AbsUcPayCompleteApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UcPayCompleteApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsUcPayCompleteApiHandler
    public void handleApi(AbsUcPayCompleteApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        UcEventListener ucEventListener = UcManager.getInst().getUcEventListener();
        if (ucEventListener != null) {
            ucEventListener.handleEvent(getApiName(), apiInvokeInfo.getJsonParams().toString());
        }
        callbackOk();
    }
}
