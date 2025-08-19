package com.tt.miniapp.component.webcomponent.webVideo.video;

import X.AbstractC1793440wf5;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PauseOtherPlayerApiHandler extends AbstractC1793440wf5 {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).pauseFeedPlayerAndCancelPlayTiming();
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PauseOtherPlayerApiHandler(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.0wf5
            public BdpAppContext mContext;

            public BdpAppContext getContext() {
                return this.mContext;
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.mContext = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
