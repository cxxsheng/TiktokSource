package com.ss.android.ugc.aweme.commerce.sdk.mall;

import X.C0NHH;
import com.bytedance.android.livesdkapi.jsb.ExternalJsBridgeMethodInjector;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class NativePrefetchHelper {
    public static boolean LIZ = true;
    public static String LIZIZ;
    public static Integer LIZJ;
    public static Long LIZLLL;
    public static int LJ;

    public static void LIZ() {
        if (LIZ) {
            ExternalJsBridgeMethodInjector.LIZ.getClass();
            ((CopyOnWriteArrayList) ExternalJsBridgeMethodInjector.LIZJ).add(AFLambdaS311S0000000_14.get$arr$(527));
            ((CopyOnWriteArrayList) ExternalJsBridgeMethodInjector.LIZIZ).add(AFLambdaS300S0000000_4.get$arr$(236));
            LIZ = false;
        }
    }

    public static String LIZIZ(String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        LIZ();
        return C0NHH.LJFF(30000L, scheme);
    }
}
