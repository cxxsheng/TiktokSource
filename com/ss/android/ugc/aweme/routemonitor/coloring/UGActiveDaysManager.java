package com.ss.android.ugc.aweme.routemonitor.coloring;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class UGActiveDaysManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UGActiveDaysManager$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.routemonitor.coloring.UGActiveDaysManager$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_low_live_active_days_repo", 1);
        }
    });
}
