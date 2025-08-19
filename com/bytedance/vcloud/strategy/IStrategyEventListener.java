package com.bytedance.vcloud.strategy;

/* loaded from: classes4.dex */
public interface IStrategyEventListener {

    /* renamed from: com.bytedance.vcloud.strategy.IStrategyEventListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$strategyConfigGlobalOption(IStrategyEventListener iStrategyEventListener, int i, int i2, Object obj) {
        }
    }

    void onEvent(String str, int i, int i2, String str2);

    void onEventLog(String str, String str2);

    void strategyConfigGlobalOption(int i, int i2, Object obj);
}
