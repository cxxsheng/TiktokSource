package com.ss.android.ugc.aweme.services;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("nita_memory_opt_config")
/* loaded from: classes14.dex */
public final class NitaMemoryOptAB {
    public static final String KEY_DELAY_TIME = "key_nita_mem_opt_delay_time";
    public static final String KEY_FORCE_AUTO_CLEAR = "key_nita_mem_opt_force_auto_clear";
    public static final String KEY_FORCE_DISABLE_CACHE = "key_nita_mem_opt_force_disable_cache";
    public static final NitaMemoryOptAB INSTANCE = new NitaMemoryOptAB();

    @Group(isDefault = true)
    public static final NitaMemoryOptConfig DEFAULT = new NitaMemoryOptConfig(false, false, 15);
    public static final Lazy keva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(568));
    public static final Lazy forceAutoClear$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(566));
    public static final Lazy delayTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(565));
    public static final Lazy forceDisableCache$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(567));

    public final NitaMemoryOptConfig getDEFAULT() {
        return DEFAULT;
    }

    public final long getDelayTime() {
        return ((Number) delayTime$delegate.getValue()).longValue();
    }

    public final boolean getForceAutoClear() {
        return ((Boolean) forceAutoClear$delegate.getValue()).booleanValue();
    }

    public final boolean getForceDisableCache() {
        return ((Boolean) forceDisableCache$delegate.getValue()).booleanValue();
    }

    public final Keva getKeva() {
        return (Keva) keva$delegate.getValue();
    }

    @JvmStatic
    public static final void update() {
        boolean forceAutoClear;
        long delayTime;
        try {
            NitaMemoryOptConfig nitaMemoryOptConfig = (NitaMemoryOptConfig) ABManager.getInstance().getValueSafely(true, "nita_memory_opt_config", 31744, NitaMemoryOptConfig.class, DEFAULT);
            NitaMemoryOptAB nitaMemoryOptAB = INSTANCE;
            Keva keva = nitaMemoryOptAB.getKeva();
            boolean forceDisableCache = false;
            if (nitaMemoryOptConfig != null) {
                forceAutoClear = nitaMemoryOptConfig.getForceAutoClear();
            } else {
                forceAutoClear = false;
            }
            keva.storeBoolean(KEY_FORCE_AUTO_CLEAR, forceAutoClear);
            Keva keva2 = nitaMemoryOptAB.getKeva();
            if (nitaMemoryOptConfig != null) {
                forceDisableCache = nitaMemoryOptConfig.getForceDisableCache();
            }
            keva2.storeBoolean(KEY_FORCE_DISABLE_CACHE, forceDisableCache);
            Keva keva3 = nitaMemoryOptAB.getKeva();
            if (nitaMemoryOptConfig != null) {
                delayTime = nitaMemoryOptConfig.getDelayTime();
            } else {
                delayTime = 0;
            }
            keva3.storeLong(KEY_DELAY_TIME, delayTime);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.nit3", "u", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
