package com.ss.android.ugc.aweme.account.business.login;

import X.C0VWD;
import X.C0VWE;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoginPanelDetainManager {
    public static Integer LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(216));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(217));

    public static void LIZ(C0VWE model) {
        Intrinsics.checkNotNullParameter(model, "model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountLoginGuidePlatformization,LoginPanelDetainManager convert is ");
        Lazy lazy = LIZ;
        int i = 0;
        sb.append(((Keva) ((C0VWD) lazy.getValue()).LIZIZ.getValue()).getBoolean("normal_logout_detain_convert", false));
        AccountLog.LIZIZ(StringBuilderCache.release(sb));
        if (!((Keva) ((C0VWD) lazy.getValue()).LIZIZ.getValue()).getBoolean("normal_logout_detain_convert", false)) {
            AccountLog.LIZIZ("AccountLoginGuidePlatformization,LoginPanelDetainManager convert start");
            int i2 = ((Keva) ((C0VWD) lazy.getValue()).LIZIZ.getValue()).getInt("current_count", 0);
            model.LJIIJ(i2);
            if (i2 > 0) {
                i = 1;
            }
            model.LJIILIIL(i);
            model.LJIIIZ(i2);
            model.LJIIL(((Keva) ((C0VWD) lazy.getValue()).LIZIZ.getValue()).getLong("current_show_time", 0L));
            ((Keva) ((C0VWD) lazy.getValue()).LIZIZ.getValue()).storeBoolean("normal_logout_detain_convert", true);
        }
    }
}
