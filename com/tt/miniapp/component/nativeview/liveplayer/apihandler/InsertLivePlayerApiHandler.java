package com.tt.miniapp.component.nativeview.liveplayer.apihandler;

import X.AbstractC1793830wfi;
import X.C1793840wfj;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InsertLivePlayerApiHandler extends AbstractC1793830wfi {
    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsertLivePlayerApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.tag = "InsertLivePlayerApiHandler";
    }

    @Override // X.AbstractC1793830wfi
    public void handleApi(C1793840wfj paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!((BdpLivePlayerService) BdpManager.getInst().getService(BdpLivePlayerService.class)).isSupportNativeLivePlayer()) {
            callbackFeatureNotSupport();
        } else {
            BdpPool.runOnMain(new ALambdaS309S0300000_35(paramParser, this, apiInvokeInfo.getJsonParams().toJson(), 30));
        }
    }
}
