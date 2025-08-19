package com.tt.miniapp.component.nativeview.rtc.apihandler;

import X.AbstractC1793720wfX;
import X.C1793730wfY;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RemoveRtcRoomApiHandler extends AbstractC1793720wfX {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoveRtcRoomApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1793720wfX
    public void handleApi(C1793730wfY paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpPool.postMain(new ALambdaS560S0200000_35(this, paramParser, 76));
    }
}
