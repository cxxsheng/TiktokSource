package com.tt.miniapp.component.nativeview.rtc.apihandler;

import X.AbstractC1793640wfP;
import X.C1793630wfO;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class UpdateRtcRoomApiHandler extends AbstractC1793640wfP {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateRtcRoomApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1793640wfP
    public void handleApi(C1793630wfO paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpPool.postMain(new ALambdaS309S0300000_35(paramParser, this, apiInvokeInfo, 34));
    }
}
