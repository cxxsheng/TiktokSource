package com.bytedane.aweme.map.api;

import com.bytedane.aweme.map.api.data.RoutePlan;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public interface OnRoutePlannedListener {

    public static class Base implements OnRoutePlannedListener {
        @Override // com.bytedane.aweme.map.api.OnRoutePlannedListener
        public void onAllRoutePlanned(Map<RoutePlan, Integer> routePlans) {
            Intrinsics.checkNotNullParameter(routePlans, "routePlans");
        }

        @Override // com.bytedane.aweme.map.api.OnRoutePlannedListener
        public void onRoutePlanned(RoutePlan routePlan, int i) {
            Intrinsics.checkNotNullParameter(routePlan, "routePlan");
        }
    }

    void onAllRoutePlanned(Map<RoutePlan, Integer> map);

    void onRoutePlanned(RoutePlan routePlan, int i);
}
