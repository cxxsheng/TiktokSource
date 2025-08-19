package com.bytedance.vcloud.strategy;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PlayStrategyConfig implements IPlayStrategyRef {
    public long mManagerHandle;
    public String mTraceId;

    private native void _configFloatOptionToStrategy(long j, String str, int i, float f);

    private native void _configIntOptionToStrategy(long j, String str, int i, int i2);

    private native void _configStringOptionToStrategy(long j, String str, int i, String str2, boolean z);

    public PlayStrategyConfig(String str, long j) {
        this.mTraceId = str;
        this.mManagerHandle = j;
    }

    @Override // com.bytedance.vcloud.strategy.IPlayStrategyRef
    public void configFloatOptionToStrategy(int i, float f) {
        try {
            long j = this.mManagerHandle;
            if (j > 0) {
                _configFloatOptionToStrategy(j, this.mTraceId, i, f);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vcloud.str.PlayStrategyConfig", "configFloatOptionToStrategy", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.vcloud.strategy.IPlayStrategyRef
    public void configIntOptionToStrategy(int i, int i2) {
        try {
            long j = this.mManagerHandle;
            if (j > 0) {
                _configIntOptionToStrategy(j, this.mTraceId, i, i2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vcloud.str.PlayStrategyConfig", "configIntOptionToStrategy", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.vcloud.strategy.IPlayStrategyRef
    public void configStringOptionToStrategy(int i, String str) {
        try {
            long j = this.mManagerHandle;
            if (j > 0) {
                _configStringOptionToStrategy(j, this.mTraceId, i, str, false);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vcloud.str.PlayStrategyConfig", "configStringOptionToStrategy", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.vcloud.strategy.IPlayStrategyRef
    public void configJsonOptionToStrategy(int i, JSONObject jSONObject) {
        try {
            long j = this.mManagerHandle;
            if (j > 0) {
                _configStringOptionToStrategy(j, this.mTraceId, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vcloud.str.PlayStrategyConfig", "configJsonOptionToStrategy", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
