package com.ss.android.ugc.aweme.player.ab.abs;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_player_alog")
/* loaded from: classes.dex */
public final class EnablePlayerALogExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EnablePlayerALogExperiment$enabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.EnablePlayerALogExperiment$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            int intValue = ABManager.getInstance().getIntValue(true, "enable_player_alog", 31744, 0);
            Lazy lazy = EnablePlayerALogExperiment.LIZ;
            if (intValue != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
