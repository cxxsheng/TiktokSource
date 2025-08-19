package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("pgo_dump_config_1")
/* loaded from: classes.dex */
public final class PGODumpConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PGODumpConfig$config$2) new Function0<Map<String, ? extends Double>>() { // from class: com.ss.android.ugc.aweme.experiment.PGODumpConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Double> invoke() {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = PGODumpConfig.LIZ;
            return (Map) aBManager.getValueSafely(true, "pgo_dump_config_1", 31744, Map.class, null);
        }
    });
}
