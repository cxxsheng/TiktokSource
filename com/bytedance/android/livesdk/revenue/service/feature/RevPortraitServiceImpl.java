package com.bytedance.android.livesdk.revenue.service.feature;

import X.AbstractC1487150oh4;
import X.C1487300ohJ;
import X.InterfaceC911040Zhr;
import X.InterfaceC912590ZkM;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdk.revenue.service.feature.IRevFeatureService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RevPortraitServiceImpl extends AbstractC1487150oh4<IFeatureService> implements IRevFeatureService {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public RevPortraitServiceImpl() {
        super(AFLambdaS328S0000000_30.get$arr$(446));
    }

    @Override // com.bytedance.android.livesdk.revenue.service.feature.IRevFeatureService
    public final String getPortrait(String str) {
        InterfaceC911040Zhr livePortraitCenterService = LJIIIZ().getLivePortraitCenterService();
        if (livePortraitCenterService != null) {
            return livePortraitCenterService.getPortrait("live_not_clean_assets");
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.feature.IRevFeatureService
    public final boolean KJ(String name, Object obj, IRevFeatureService.RevFeatureType type) {
        FeatureType featureType;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC912590ZkM featureManager = LJIIIZ().getFeatureManager();
        int i = C1487300ohJ.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        featureType = FeatureType.DYNAMIC_MONITOR;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    featureType = FeatureType.MONITOR;
                }
            } else {
                featureType = FeatureType.DYNAMIC;
            }
        } else {
            featureType = FeatureType.STATIC;
        }
        return featureManager.LJIILL(name, obj, featureType);
    }
}
