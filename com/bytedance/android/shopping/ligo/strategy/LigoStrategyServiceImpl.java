package com.bytedance.android.shopping.ligo.strategy;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionHandler;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoEventSource;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService;
import com.bytedance.android.shopping.api.ligo.strategy.LigoEventProcessPluginInfo;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventProcessRuleDsl;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LigoStrategyServiceImpl implements ILigoStrategyService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(5));

    @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
    public final List<LigoEventProcessPluginInfo> getEventProcessRuleInfo() {
        if (!ECSettingKeys.getEC_LIGO_STRATEGY_SWITCH()) {
            return null;
        }
        return ((LigoStrategyService) this.LIZ.getValue()).getEventProcessRuleInfo();
    }

    @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
    public final boolean registerEventProcessRule(EventProcessRuleDsl rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (!ECSettingKeys.getEC_LIGO_STRATEGY_SWITCH()) {
            return false;
        }
        return ((LigoStrategyService) this.LIZ.getValue()).registerEventProcessRule(rule);
    }

    @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
    public final ILigoEventSource withCustomEventSource(String str) {
        if (!ECSettingKeys.getEC_LIGO_STRATEGY_SWITCH()) {
            return null;
        }
        return ((LigoStrategyService) this.LIZ.getValue()).withCustomEventSource(str);
    }

    @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
    public final void registerEventProcessDecisionHandler(String str, ILigoDecisionHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!ECSettingKeys.getEC_LIGO_STRATEGY_SWITCH()) {
            return;
        }
        ((LigoStrategyService) this.LIZ.getValue()).registerEventProcessDecisionHandler(str, handler);
    }

    @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
    public final boolean setEventProcessRuleEnable(String ruleName, boolean z) {
        Intrinsics.checkNotNullParameter(ruleName, "ruleName");
        if (!ECSettingKeys.getEC_LIGO_STRATEGY_SWITCH()) {
            return false;
        }
        return ((LigoStrategyService) this.LIZ.getValue()).setEventProcessRuleEnable(ruleName, z);
    }
}
