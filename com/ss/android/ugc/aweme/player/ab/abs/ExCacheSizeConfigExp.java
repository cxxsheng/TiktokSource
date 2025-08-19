package com.ss.android.ugc.aweme.player.ab.abs;

import X.C343601Ex;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("preload_dir_size_config")
/* loaded from: classes.dex */
public final class ExCacheSizeConfigExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<HashMap<String, Long>>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.ExCacheSizeConfigExp$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, Long> invoke() {
            HashMap<String, Long> mapLIZ;
            try {
                ABManager aBManager = ABManager.getInstance();
                Lazy lazy = ExCacheSizeConfigExp.LIZ;
                C343601Ex c343601Ex = (C343601Ex) aBManager.getValueSafely(true, "preload_dir_size_config", 31744, C343601Ex.class, null);
                if (c343601Ex == null || (mapLIZ = c343601Ex.LIZ()) == null) {
                    return new HashMap<>();
                }
                return mapLIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.ab.abs5.ExCacheSizeConfigExp$expValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return new HashMap<>();
            }
        }
    });
}
