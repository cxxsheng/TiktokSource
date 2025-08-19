package com.bytedance.ies.argus.strategy.provider.ttm;

import X.AbstractC1522550pcA;

/* loaded from: classes26.dex */
public interface ITTMStrategyManager {
    AbstractC1522550pcA getStrategyProvider();

    boolean hasInit();

    long parseTTMRuleByteCode(byte[] bArr, long j);

    long processTTMRuleByteCodeLong(String str, long j);

    boolean setup();
}
