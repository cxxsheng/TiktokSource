package com.bytedance.bdp.app.miniapp.business.unisus;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.unisus.uniservice.abtest.UnisusAbTestService;
import com.tt.miniapp.settings.unisus.UnisusSettingsProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS33S1100100_11;
import kotlin.jvm.internal.ALambdaS65S2100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnisusAbTestServiceImpl extends UnisusAbTestService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(73));

    public final UnisusSettingsProvider getMainProvider() {
        return (UnisusSettingsProvider) this.LIZ.getValue();
    }

    @Override // com.bytedance.unisus.uniservice.abtest.UnisusAbTestService
    public void exposedVid(String id, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        BdpPool.executeQuickly(new ALambdaS33S1100100_11(this, id, j, 0));
    }

    @Override // com.bytedance.unisus.uniservice.abtest.UnisusAbTestService
    public void updateVidInfo(String id, String vidInfo) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(vidInfo, "vidInfo");
        BdpPool.executeQuickly(new ALambdaS65S2100000_11(this, id, vidInfo, 0));
    }
}
