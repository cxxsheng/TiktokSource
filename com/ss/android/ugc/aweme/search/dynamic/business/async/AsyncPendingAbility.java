package com.ss.android.ugc.aweme.search.dynamic.business.async;

import X.AbstractC892640YtH;
import X.C893570Yum;
import X.C893960YvP;
import X.C894310Yvy;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeAsyncPending;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeConfig;
import com.ss.ugc.android.cachalot.api.Trigger;
import java.util.List;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AsyncPendingAbility extends AbstractC892640YtH {
    public boolean c;
    public final String d = "AsyncPendingAbility";

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return this.d;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJII() {
        C893570Yum c893570Yum;
        DynamicCardContext dynamicCardContextLJIIJJI;
        C893570Yum c893570Yum2;
        DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
        if (dynamicCardContextLJIIJJI2 != null && (c893570Yum = dynamicCardContextLJIIJJI2.j) != null && c893570Yum.LJJI && (dynamicCardContextLJIIJJI = LJIIJJI()) != null && (c893570Yum2 = dynamicCardContextLJIIJJI.j) != null) {
            c893570Yum2.LJJIFFI = true;
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        C893570Yum c893570Yum;
        DynamicCardContext dynamicCardContextLJIIJJI;
        C893570Yum c893570Yum2;
        C893570Yum c893570Yum3;
        DynamicCardContext dynamicCardContextLJIIJJI2;
        String str;
        SearchOptimizeConfig searchOptimizeConfigLIZ;
        SearchOptimizeAsyncPending asyncPendingConfig;
        DynamicCardContext dynamicCardContextLJIIJJI3;
        C893570Yum c893570Yum4;
        Trigger trigger;
        C893570Yum c893570Yum5;
        C893570Yum c893570Yum6;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        DynamicCardContext dynamicCardContextLJIIJJI4 = LJIIJJI();
        if (dynamicCardContextLJIIJJI4 != null && (c893570Yum = dynamicCardContextLJIIJJI4.j) != null && c893570Yum.LJJI && (dynamicCardContextLJIIJJI = LJIIJJI()) != null && (c893570Yum2 = dynamicCardContextLJIIJJI.j) != null && c893570Yum2.LJFF) {
            DynamicCardContext dynamicCardContextLJIIJJI5 = LJIIJJI();
            if (dynamicCardContextLJIIJJI5 != null && (c893570Yum3 = dynamicCardContextLJIIJJI5.j) != null && c893570Yum3.LJJII != null && (dynamicCardContextLJIIJJI2 = LJIIJJI()) != null && (str = dynamicCardContextLJIIJJI2.d) != null && (searchOptimizeConfigLIZ = C894310Yvy.LIZ(str)) != null && (asyncPendingConfig = searchOptimizeConfigLIZ.getAsyncPendingConfig()) != null && (dynamicCardContextLJIIJJI3 = LJIIJJI()) != null && (c893570Yum4 = dynamicCardContextLJIIJJI3.j) != null && (trigger = c893570Yum4.LJJII) != null) {
                int value = trigger.getValue();
                List<String> enableTriggerList = asyncPendingConfig.getEnableTriggerList();
                if (enableTriggerList == null) {
                    return;
                }
                ALambdaS546S0200000_21 aLambdaS546S0200000_21 = new ALambdaS546S0200000_21(asyncPendingConfig, cardData, 87);
                if (enableTriggerList.contains(String.valueOf(value)) && ((Boolean) aLambdaS546S0200000_21.invoke()).booleanValue()) {
                    this.c = true;
                    DynamicCardContext dynamicCardContextLJIIJJI6 = LJIIJJI();
                    if (dynamicCardContextLJIIJJI6 != null && (c893570Yum6 = dynamicCardContextLJIIJJI6.j) != null) {
                        c893570Yum6.LJJIFFI = false;
                        return;
                    }
                    return;
                }
                this.c = false;
                DynamicCardContext dynamicCardContextLJIIJJI7 = LJIIJJI();
                if (dynamicCardContextLJIIJJI7 != null && (c893570Yum5 = dynamicCardContextLJIIJJI7.j) != null) {
                    c893570Yum5.LJJIFFI = true;
                    return;
                }
                return;
            }
            return;
        }
        this.c = false;
    }
}
