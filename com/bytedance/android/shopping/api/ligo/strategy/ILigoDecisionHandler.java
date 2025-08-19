package com.bytedance.android.shopping.api.ligo.strategy;

import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionDsl;

/* loaded from: classes44.dex */
public interface ILigoDecisionHandler {
    void execute(LigoDecisionDsl ligoDecisionDsl, ILigoDecisionCallback iLigoDecisionCallback);

    void execute(String str);
}
