package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import X.C21333218Tv;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

@ABKey("realtime_splash_request_preload_opt")
/* loaded from: classes40.dex */
public final class RealtimeSplashRequestPreloadOpt {

    @Group(isDefault = true, value = "线上")
    public static final C21333218Tv LIZ = new C21333218Tv(0, 0, 1, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(41));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(40));

    public static Keva LIZIZ() {
        return (Keva) LIZIZ.getValue();
    }

    @JvmStatic
    public static final void LIZLLL() {
        C21333218Tv c21333218Tv = (C21333218Tv) ABManager.getInstance().getValueSafely(true, "realtime_splash_request_preload_opt", 31744, C21333218Tv.class, LIZ);
        if (c21333218Tv != null) {
            LIZIZ().storeInt("key_realtime_request_aweme_preload_type", c21333218Tv.LIZIZ());
            LIZIZ().storeInt("key_realtime_request_env_preload_type", c21333218Tv.LIZLLL());
            LIZIZ().storeInt("key_realtime_request_before_preload_count", c21333218Tv.LIZJ());
            LIZIZ().storeInt("key_realtime_request_after_preload_count", c21333218Tv.LIZ());
        }
    }

    public static int LIZJ(String str) {
        if (Intrinsics.areEqual(str, "aweme")) {
            return ((C21333218Tv) LIZJ.getValue()).LIZIZ();
        }
        if (Intrinsics.areEqual(str, "env")) {
            return ((C21333218Tv) LIZJ.getValue()).LIZLLL();
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZ(int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (i != 0) {
            if (i == 1 && ((LIZJ(type) >>> 2) & 3 & 1) == 1) {
                return true;
            }
            return false;
        }
        if (((LIZJ(type) >>> 0) & 3 & 1) == 1) {
            return true;
        }
        return false;
    }
}
