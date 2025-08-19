package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.keyboard;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.ime.ImeService;
import com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsUpdateKeyboardApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class UpdateKeyboardApiHandler extends AbsUpdateKeyboardApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateKeyboardApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsUpdateKeyboardApiHandler
    public void handleApi(AbsUpdateKeyboardApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ImeService imeService = (ImeService) getContext().getService(ImeService.class);
        String str = paramParser.value;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.value");
        imeService.updateKeyboardValue(str, new ResultCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.keyboard.UpdateKeyboardApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback
            public void onSucceed() {
                UpdateKeyboardApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback
            public void onFailed(String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                UpdateKeyboardApiHandler.this.callbackInternalError(extraMsg);
            }
        });
    }
}
