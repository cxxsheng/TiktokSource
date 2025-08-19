package com.ss.android.ad.splash.core.realtime;

import X.C1758130vk8;
import X.C18WZ;
import X.C21330018Sp;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.AwemeSplashRealtimeAb;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.AwemeSplashRealtimeModel;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class SplashAdRealtimeConfigManager {
    public static final Calendar LIZ = Calendar.getInstance();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(95));
    public static C1758130vk8 LIZJ;

    public static C1758130vk8 LIZ() {
        boolean z;
        C1758130vk8 c1758130vk8 = LIZJ;
        if (c1758130vk8 == null) {
            if (C18WZ.LJJIJL != null) {
                if (((AwemeSplashRealtimeModel) AwemeSplashRealtimeAb.LIZIZ.getValue()).getEnable() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1758130vk8 = new C1758130vk8(z, r1.getFrameDelay());
            } else {
                return null;
            }
        }
        return c1758130vk8;
    }

    public static boolean LIZIZ() {
        C21330018Sp c21330018Sp = (C21330018Sp) LIZIZ.getValue();
        C1758130vk8 c1758130vk8LIZ = LIZ();
        if (c21330018Sp != null && c21330018Sp.LIZ()) {
            return c21330018Sp.LIZLLL();
        }
        if (c1758130vk8LIZ != null && c1758130vk8LIZ.LIZ) {
            return true;
        }
        return false;
    }
}
