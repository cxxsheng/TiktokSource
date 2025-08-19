package com.ss.android.ugc.aweme.commercialize.utils;

import X.ActivityC714350RtO;
import android.app.Activity;
import com.bytedance.ies.uikit.base.AbsActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes14.dex */
public final class RocketActivityProxy {
    public static final RocketActivityProxy LIZ = new RocketActivityProxy();

    @JvmStatic
    public static final void LIZ(Activity activity) {
        RocketActivityProxy rocketActivityProxy = LIZ;
        RocketActivityProxy$onActivityPaused$1 rocketActivityProxy$onActivityPaused$1 = new RocketActivityProxy$onActivityPaused$1(ActivityC714350RtO.a);
        rocketActivityProxy.getClass();
        LIZLLL(activity, rocketActivityProxy$onActivityPaused$1);
    }

    @JvmStatic
    public static final void LIZIZ(Activity activity) {
        RocketActivityProxy rocketActivityProxy = LIZ;
        RocketActivityProxy$onActivityResumed$1 rocketActivityProxy$onActivityResumed$1 = new RocketActivityProxy$onActivityResumed$1(ActivityC714350RtO.a);
        rocketActivityProxy.getClass();
        LIZLLL(activity, rocketActivityProxy$onActivityResumed$1);
    }

    @JvmStatic
    public static final void LIZJ(Activity activity) {
        RocketActivityProxy rocketActivityProxy = LIZ;
        RocketActivityProxy$onActivityStop$1 rocketActivityProxy$onActivityStop$1 = new RocketActivityProxy$onActivityStop$1(ActivityC714350RtO.a);
        rocketActivityProxy.getClass();
        LIZLLL(activity, rocketActivityProxy$onActivityStop$1);
    }

    public static void LIZLLL(Activity activity, Function1 function1) {
        String canonicalName;
        if (!(activity instanceof AbsActivity) && activity != null && (canonicalName = activity.getClass().getCanonicalName()) != null && StringsKt__StringsJVMKt.startsWith$default(canonicalName, "com.rocket.", false, 2, null)) {
            function1.invoke(activity);
        }
    }
}
