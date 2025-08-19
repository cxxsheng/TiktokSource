package com.ss.android.ugc.aweme.commerce.sdk.downgrade;

import com.bytedance.android.shopping.api.host.downgrade.IECDowngradeService;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ECDowngradeStrategyDouyinImpl;
import com.ss.android.ugc.aweme.commerce.service.IECDowngradeStrategyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* loaded from: classes47.dex */
public final class ECDowngradeStrategyAbility implements IECDowngradeService {
    public static final ECDowngradeStrategyAbility INSTANCE = new ECDowngradeStrategyAbility();

    @Override // com.bytedance.android.shopping.api.host.downgrade.IECDowngradeService
    public boolean isECNeedDowngrade() {
        return isECNeedDowngrade(null);
    }

    public boolean isECNeedDowngradeImmediately() {
        return isECNeedDowngradeImmediately(null);
    }

    @Override // com.bytedance.android.shopping.api.host.downgrade.IECDowngradeService
    public boolean isECNeedDowngrade(String str) {
        IECDowngradeStrategyService iECDowngradeStrategyServiceLIZ;
        boolean zIsEcNeedDowngrade = false;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECDowngradeStrategyService.class, false);
        if (serviceFromMap != null) {
            iECDowngradeStrategyServiceLIZ = (IECDowngradeStrategyService) serviceFromMap;
        } else {
            iECDowngradeStrategyServiceLIZ = ECDowngradeStrategyDouyinImpl.LIZ();
        }
        if (iECDowngradeStrategyServiceLIZ != null) {
            zIsEcNeedDowngrade = iECDowngradeStrategyServiceLIZ.isEcNeedDowngrade();
        }
        report(zIsEcNeedDowngrade, true, str);
        return zIsEcNeedDowngrade;
    }

    public boolean isECNeedDowngradeImmediately(String str) {
        IECDowngradeStrategyService iECDowngradeStrategyServiceLIZ;
        boolean zIsEcNeedDowngradeImmediately;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECDowngradeStrategyService.class, false);
        if (serviceFromMap != null) {
            iECDowngradeStrategyServiceLIZ = (IECDowngradeStrategyService) serviceFromMap;
        } else {
            iECDowngradeStrategyServiceLIZ = ECDowngradeStrategyDouyinImpl.LIZ();
        }
        if (iECDowngradeStrategyServiceLIZ != null) {
            zIsEcNeedDowngradeImmediately = iECDowngradeStrategyServiceLIZ.isEcNeedDowngradeImmediately();
        } else {
            zIsEcNeedDowngradeImmediately = false;
        }
        report(zIsEcNeedDowngradeImmediately, false, str);
        return zIsEcNeedDowngradeImmediately;
    }

    private final void report(boolean z, boolean z2, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("value", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("isFromCache", Boolean.valueOf(z2));
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_dynamic_downgrade_strategy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.downgrade.ECDowngradeStrategyAbility", "com.ss.android.ugc.aweme.commerce.sdk.downgrade.ECDowngradeStrategyAbility", "report", "(ZZLjava/lang/String;)V", "0");
    }
}
