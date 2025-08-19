package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("skylight_unread_dot_undertake_style")
/* loaded from: classes36.dex */
public final class FollowSkyLightUnreadDotUnderTakeStyle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(292));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(293));
    public static final boolean LIZJ;

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "skylight_unread_dot_undertake_style", 31744, 0) <= 0) {
            z = false;
        }
        LIZJ = z;
    }
}
