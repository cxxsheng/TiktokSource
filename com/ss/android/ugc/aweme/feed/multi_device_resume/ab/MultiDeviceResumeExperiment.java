package com.ss.android.ugc.aweme.feed.multi_device_resume.ab;

import X.C1679540thN;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("multi_device_resume")
/* loaded from: classes28.dex */
public final class MultiDeviceResumeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(302));
    public static final Lazy LIZIZ = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(298));
    public static final Lazy LIZJ = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(296));
    public static final Lazy LIZLLL = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(295));
    public static final Lazy LJ = FeedDescExternalKt.LIZLLL(AFLambdaS322S0000000_24.get$arr$(432));
    public static final Lazy LJFF = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(297));
    public static final Lazy LJI = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(299));
    public static final Lazy LJII = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(301));
    public static final Lazy LJIIIIZZ = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(300));

    public static C1679540thN LIZJ() {
        return (C1679540thN) LIZ.getValue();
    }

    public static int LIZ(boolean z) {
        int iIntValue;
        if (MultiDeviceResumeNewExperiment.LIZLLL()) {
            return R.string.__res_0x7f111c06;
        }
        if (z) {
            iIntValue = LIZIZ(true);
        } else {
            iIntValue = ((Number) LJ.getValue()).intValue();
        }
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    return R.string.__res_0x7f111c07;
                }
                return R.string.__res_0x7f111c0b;
            }
            return R.string.__res_0x7f111c08;
        }
        return R.string.__res_0x7f111c0e;
    }

    public static int LIZIZ(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        if (MultiDeviceResumeUtils.LIZIZ) {
            if (LIZJ().LJIIJ() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (LIZJ().LJIIJJI() == 1 && !z) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z3) {
                if (z4) {
                    return 0;
                }
                return 1;
            }
            if (!z4) {
                return 0;
            }
            return 3;
        }
        if (LIZJ().LJIILL() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (LIZJ().LJIILLIIL() != 1 || z) {
            z5 = false;
        }
        if (z2) {
            if (z5) {
                return 0;
            }
            return 2;
        }
        if (!z5) {
            return 0;
        }
        return 3;
    }
}
