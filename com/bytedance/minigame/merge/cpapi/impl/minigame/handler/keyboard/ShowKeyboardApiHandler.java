package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.keyboard;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.ime.ImeService;
import com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsShowKeyboardApiHandler;

/* loaded from: classes47.dex */
public class ShowKeyboardApiHandler extends AbsShowKeyboardApiHandler {
    public ShowKeyboardApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsShowKeyboardApiHandler
    public void handleApi(AbsShowKeyboardApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        ((ImeService) getContext().getService(ImeService.class)).showIme(paramParser.confirmHold.booleanValue(), paramParser.confirmType, paramParser.defaultValue, paramParser.maxLength.intValue(), paramParser.multiple.booleanValue(), new ResultCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.keyboard.ShowKeyboardApiHandler.1
            @Override // com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback
            public void onSucceed() {
                ShowKeyboardApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback
            public void onFailed(String str) {
                ShowKeyboardApiHandler.this.callbackInternalError(str);
            }
        });
    }
}
