package com.bytedance.minigame.merge.cpapi.impl.handler.ui;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.ActivityEnterViewService;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.ResultCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShowActivityAdApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ShowActivityEnterApiHandler extends AbsShowActivityAdApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((ActivityEnterViewService) getContext().getService(ActivityEnterViewService.class)).showActivityEnterView(new ResultCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.ui.ShowActivityEnterApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.ResultCallback
            public void onSucceed() {
                ShowActivityEnterApiHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.ResultCallback
            public void onFailed(int i, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                ShowActivityEnterApiHandler.this.callbackInternalError(extraMsg);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowActivityEnterApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
