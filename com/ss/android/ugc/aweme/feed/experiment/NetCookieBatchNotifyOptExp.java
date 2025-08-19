package com.ss.android.ugc.aweme.feed.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("net_cookie_batch_notify_opt")
/* loaded from: classes.dex */
public final class NetCookieBatchNotifyOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NetCookieBatchNotifyOptExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.NetCookieBatchNotifyOptExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = NetCookieBatchNotifyOptExp.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "net_cookie_batch_notify_opt", "com/ss/android/ugc/aweme/feed/experiment/NetCookieBatchNotifyOptExp", "default") == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
