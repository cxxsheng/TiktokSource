package com.ss.android.ugc.aweme.account.business.login;

import com.bytedance.keva.Keva;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class OneKeyLoginPhoneInfoKeva {
    public static final long LIZ;
    public static final long LIZIZ;
    public static final long LIZJ;
    public static boolean LIZLLL;
    public static final Lazy LJ;

    public static Keva LIZIZ() {
        return (Keva) LJ.getValue();
    }

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        LIZ = timeUnit.toMillis(60L);
        LIZIZ = timeUnit.toMillis(10L);
        LIZJ = TimeUnit.DAYS.toMillis(5L);
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(218));
    }

    public static void LIZ() {
        LIZIZ().storeString("mobile", "");
        LIZIZ().storeString("from", "");
        LIZIZ().storeString("mob_label", "");
        LIZIZ().storeString("access_code", "");
        LIZIZ().storeLong("last_time", 0L);
    }
}
