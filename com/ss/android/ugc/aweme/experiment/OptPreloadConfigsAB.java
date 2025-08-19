package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("opt_bullet_preload_config")
/* loaded from: classes.dex */
public final class OptPreloadConfigsAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((OptPreloadConfigsAB$sValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.OptPreloadConfigsAB$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(Keva.getRepo("opt_bullet_preload_config").getInt("key", 1));
        }
    });

    public static void LIZ() {
        Keva.getRepo("opt_bullet_preload_config").storeInt("key", ABManager.getInstance().getIntValue(true, "opt_bullet_preload_config", 31744, 1));
    }
}
