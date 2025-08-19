package com.bytedance.vcloud.strategy;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IPlayStrategyRef {

    /* renamed from: com.bytedance.vcloud.strategy.IPlayStrategyRef$-CC, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final /* synthetic */ class CC {
        public static void $default$configFloatOptionToStrategy(IPlayStrategyRef iPlayStrategyRef, int i, float f) {
        }

        public static void $default$configIntOptionToStrategy(IPlayStrategyRef iPlayStrategyRef, int i, int i2) {
        }

        public static void $default$configJsonOptionToStrategy(IPlayStrategyRef iPlayStrategyRef, int i, JSONObject jSONObject) {
        }

        public static void $default$configStringOptionToStrategy(IPlayStrategyRef iPlayStrategyRef, int i, String str) {
        }
    }

    void configFloatOptionToStrategy(int i, float f);

    void configIntOptionToStrategy(int i, int i2);

    void configJsonOptionToStrategy(int i, JSONObject jSONObject);

    void configStringOptionToStrategy(int i, String str);
}
