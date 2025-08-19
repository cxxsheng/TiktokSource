package com.bytedance.android.livesdk.liveinit.revenue;

import X.C1453700np7;
import com.bytedance.android.live.base.LiveServiceProviderManager;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.revenue.ILiveRevenueService;
import com.bytedance.android.live.revenue.IRevenueService;
import com.bytedance.android.live.revenue.RevenueServiceImpl;
import com.bytedance.android.live.revenue.service.recharge.RechargeServiceKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.urge.ExternalGiftService;
import com.bytedance.android.livesdkapi.urge.IExternalGiftService;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;

/* loaded from: classes25.dex */
public final class LiveRevenueInitUnit extends AbsLiveInitUnit {
    public static final LiveRevenueInitUnit INSTANCE = new LiveRevenueInitUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveRevenueInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.COMPLETE_INIT;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        LiveServiceProviderManager.LIZ(IPkAudienceLinkOutService.class, AFLambdaS302S0000000_6.get$arr$(276));
        new BrowserServiceImpl();
        new RechargeServiceKt();
        ServiceManager.registerService(IExternalGiftService.class, ExternalGiftService.INSTANCE);
        C1453700np7 c1453700np7 = C1453700np7.LIZIZ;
        c1453700np7.getClass();
        ScopeManager.LIZ.registerModule(c1453700np7);
        RevenueServiceImpl revenueServiceImpl = new RevenueServiceImpl();
        ServiceManager.registerService(IRevenueService.class, revenueServiceImpl);
        ServiceManager.registerService(ILiveRevenueService.class, revenueServiceImpl);
    }
}
