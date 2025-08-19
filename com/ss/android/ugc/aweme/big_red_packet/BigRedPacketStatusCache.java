package com.ss.android.ugc.aweme.big_red_packet;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BigRedPacketStatusCache {
    public static final Keva LIZ;
    public static boolean LIZIZ;
    public static final Lazy LIZJ;
    public static Boolean LIZLLL;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("big_red_packet_keva_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(162));
    }

    public static boolean LIZ() {
        boolean zBooleanValue;
        if (!LIZIZ) {
            if (LIZLLL == null) {
                LIZLLL = Boolean.valueOf(((Boolean) LIZJ.getValue()).booleanValue());
            }
            Boolean bool = LIZLLL;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = ((Boolean) LIZJ.getValue()).booleanValue();
            }
            if (zBooleanValue) {
                return true;
            }
            return false;
        }
        return false;
    }
}
