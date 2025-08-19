package com.bytedance.minigame.merge.cpapi.impl.handler.innerability;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService;
import com.bytedance.minigame.merge.appbase.history.BdpDelAppHistoryCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRemoveFromRecentAppListApiHandler;

/* loaded from: classes4.dex */
public class RemoveRecentAppsApiHandler extends AbsRemoveFromRecentAppListApiHandler {
    public RemoveRecentAppsApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRemoveFromRecentAppListApiHandler
    public void handleApi(AbsRemoveFromRecentAppListApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        ((BdpAppHistoryService) BdpManager.getInst().getService(BdpAppHistoryService.class)).deleteRecentApp(paramParser.app_id, new BdpDelAppHistoryCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.innerability.RemoveRecentAppsApiHandler.1
            @Override // com.bytedance.minigame.merge.appbase.history.BdpDelAppHistoryCallback
            public void result(boolean z, String str) {
                if (!z) {
                    apiInvokeInfo.triggerAsyncApiCallback(ApiCallbackData.Builder.createFail(RemoveRecentAppsApiHandler.this.getApiName(), str, 21100).build());
                } else {
                    RemoveRecentAppsApiHandler.this.callbackOk();
                }
            }
        });
    }
}
