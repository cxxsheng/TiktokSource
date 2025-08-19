package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C1FRX;
import X.C2389071IXm;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@ABKey("ml_channel_new_c2_route_anim")
/* loaded from: classes50.dex */
public final class MLChannelNewRouteExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C2389071IXm LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final boolean LJI;
    public static final boolean LJII;
    public static final boolean LJIIIIZZ;
    public static final boolean LJIIIZ;
    public static final boolean LJIIJ;
    public static final boolean LJIIJJI;

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static C2389071IXm LIZIZ() {
        return (C2389071IXm) LIZIZ.getValue();
    }

    static {
        C2389071IXm c2389071IXm;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (C1FRX.LIZ() && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            c2389071IXm = new C2389071IXm(true, true, false, false, true, false, true, true, false, true);
        } else {
            c2389071IXm = new C2389071IXm(true, true, false, false, false, false, false, false, false, false);
        }
        LIZ = c2389071IXm;
        LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS351S0000000_53.get$arr$(312));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(309));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(310));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(311));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(308));
        boolean z6 = true;
        if (LIZ() && LIZIZ().LJ()) {
            z = true;
        } else {
            z = false;
        }
        LJI = z;
        if (LIZ() && LIZIZ().LJIIJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJII = z2;
        if (LIZ() && LIZIZ().LJFF()) {
            z3 = true;
        } else {
            z3 = false;
        }
        LJIIIIZZ = z3;
        if (LIZ() && LIZIZ().LIZJ()) {
            z4 = true;
        } else {
            z4 = false;
        }
        LJIIIZ = z4;
        if (LIZ() && LIZIZ().LIZLLL()) {
            z5 = true;
        } else {
            z5 = false;
        }
        LJIIJ = z5;
        if (!LIZ() || !LIZIZ().LJI()) {
            z6 = false;
        }
        LJIIJJI = z6;
    }
}
