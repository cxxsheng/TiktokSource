package com.ss.android.ugc.aweme.longervideo.landscape.home.experiment;

import X.C2303108tW;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("landscape_layout_clear_and_touchable_exp")
/* loaded from: classes45.dex */
public final class LandscapeLayoutUIOpt {

    @Group(isDefault = true, value = "线上默认")
    public static final C2303108tW LIZ = new C2303108tW(false, false, false, false, false);
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        return ((C2303108tW) LIZIZ.getValue()).LIZLLL();
    }

    public static boolean LIZIZ() {
        return !((C2303108tW) LIZIZ.getValue()).LJFF();
    }

    public static boolean LIZJ() {
        return ((C2303108tW) LIZIZ.getValue()).LJ();
    }

    public static boolean LJ() {
        return ((C2303108tW) LIZIZ.getValue()).LIZIZ();
    }

    static {
        new C2303108tW(true, false, true, true, false);
        new C2303108tW(false, true, true, true, true);
        new C2303108tW(true, true, true, true, true);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(679));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZLLL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
