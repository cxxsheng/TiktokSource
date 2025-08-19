package com.bytedance.ies.ugc.aweme.commercialize.splash.core.pick;

import X.C18U5;
import X.C18U6;
import X.C18UT;
import X.C21426618mT;
import android.app.Activity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS98S0210000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CachedSplashPicker {
    public static final C18U6 LIZ = new C18U6(false, null, null, null, null, null, null, false, false);
    public static final String LIZIZ = "splash_cache_pick_type";

    public final C18U6 LIZ(Activity activity, boolean z) {
        SplashAdLogger.PICK.i("CachedSplashPicker", "tryPick");
        C21426618mT.LIZ("品牌开屏", "开始触发挑选广告");
        C18UT c18utLIZ = C18U5.LIZ(new ALambdaS98S0210000_44(this, activity, z, 2));
        AFLambdaS342S0000000_44 block = AFLambdaS342S0000000_44.get$arr$(56);
        Intrinsics.checkNotNullParameter(block, "block");
        c18utLIZ.LIZIZ = block;
        AFLambdaS403S0000000_44 block2 = AFLambdaS403S0000000_44.get$arr$(6);
        Intrinsics.checkNotNullParameter(block2, "block");
        c18utLIZ.LIZJ = block2;
        return (C18U6) c18utLIZ.LIZ();
    }
}
