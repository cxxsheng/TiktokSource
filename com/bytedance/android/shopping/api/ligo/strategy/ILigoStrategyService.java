package com.bytedance.android.shopping.api.ligo.strategy;

import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventProcessRuleDsl;
import java.util.List;

/* loaded from: classes7.dex */
public interface ILigoStrategyService {
    List<LigoEventProcessPluginInfo> getEventProcessRuleInfo();

    void registerEventProcessDecisionHandler(String str, ILigoDecisionHandler iLigoDecisionHandler);

    boolean registerEventProcessRule(EventProcessRuleDsl eventProcessRuleDsl);

    boolean setEventProcessRuleEnable(String str, boolean z);

    ILigoEventSource withCustomEventSource(String str);
}
