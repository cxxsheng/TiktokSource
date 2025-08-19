package com.bytedance.minigame.merge.cpapi.impl.handler.ui.titlebar;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowMorePanelApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ShowMorePanelApiHandler extends AbsShowMorePanelApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((TitleBarService) getContext().getService(TitleBarService.class)).showMorePanel(new ResultCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ui.titlebar.ShowMorePanelApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.ResultCallback
            public void onSucceed() {
                ShowMorePanelApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.ResultCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                ShowMorePanelApiHandler.this.callbackInternalError(extraMsg);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowMorePanelApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
