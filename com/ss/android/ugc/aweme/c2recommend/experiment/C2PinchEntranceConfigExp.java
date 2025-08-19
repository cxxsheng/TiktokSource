package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C2207051BJk;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.api.FeedC2RecommendService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

@ABKey("c2_pinch_entrance_config")
/* loaded from: classes42.dex */
public final class C2PinchEntranceConfigExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C2207051BJk LIZ = new C2207051BJk(false, 0.8f, 1.0f, 1.0f, false, 0, false, false, "松手切换双列模式", "松手切换单列模式", 2.67f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(163));

    public static boolean LIZIZ() {
        return LIZJ().LIZIZ();
    }

    public static C2207051BJk LIZJ() {
        return (C2207051BJk) LIZIZ.getValue();
    }

    public static boolean LIZLLL() {
        if (LJ() != 0 && LJ() != 3) {
            return false;
        }
        return true;
    }

    public static int LJ() {
        C2207051BJk c2207051BJkLIZJ;
        if (LIZJ().LIZIZ()) {
            c2207051BJkLIZJ = LIZJ();
        } else {
            c2207051BJkLIZJ = LIZ;
        }
        return c2207051BJkLIZJ.LJFF();
    }

    public static float LJFF() {
        C2207051BJk c2207051BJkLIZJ;
        if (LIZJ().LIZIZ()) {
            c2207051BJkLIZJ = LIZJ();
        } else {
            c2207051BJkLIZJ = LIZ;
        }
        return c2207051BJkLIZJ.LJIIJJI();
    }

    public static boolean LJIIIIZZ(float f, boolean z) {
        if (!LIZIZ()) {
            if (f > 1.0f) {
                return true;
            }
            return false;
        }
        if (LIZLLL()) {
            if (f > LJFF()) {
                return true;
            }
            return false;
        }
        if ((LJ() == 1 || LJ() == 2) && !z && f > LJFF()) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(float f, boolean z) {
        FeedC2RecommendService feedC2RecommendService = FeedC2RecommendService.INSTANCE;
        if (!feedC2RecommendService.pinchToC2FeedEnable()) {
            return false;
        }
        if (!LIZIZ()) {
            if (f > 1.0f || !feedC2RecommendService.pinchToC2FeedEnable()) {
                return false;
            }
            return true;
        }
        if (LIZLLL()) {
            if (f > 1.0f) {
                return false;
            }
            return true;
        }
        if (LJ() == 1) {
            if (!z && f > 1.0f) {
                return false;
            }
            return true;
        }
        if (LJ() != 2 || f > 1.0f) {
            return false;
        }
        return true;
    }

    public static boolean LJI(float f, boolean z) {
        C2207051BJk c2207051BJkLIZJ;
        C2207051BJk c2207051BJkLIZJ2;
        if (!LIZIZ()) {
            if (f < 0.8f) {
                return true;
            }
            return false;
        }
        if (LIZLLL()) {
            if (LIZJ().LIZIZ()) {
                c2207051BJkLIZJ2 = LIZJ();
            } else {
                c2207051BJkLIZJ2 = LIZ;
            }
            if (f <= c2207051BJkLIZJ2.LJII()) {
                return true;
            }
            return false;
        }
        if ((LJ() != 1 && LJ() != 2) || z) {
            return false;
        }
        if (LIZJ().LIZIZ()) {
            c2207051BJkLIZJ = LIZJ();
        } else {
            c2207051BJkLIZJ = LIZ;
        }
        if (f < c2207051BJkLIZJ.LJII()) {
            return true;
        }
        return false;
    }

    public static boolean LJII(Aweme aweme, String str, boolean z, float f, boolean z2) {
        if (!FeedC2RecommendService.INSTANCE.pinchToC2FeedEnable() || !Intrinsics.areEqual(str, "homepage_hot") || z || ((((Boolean) C2RecommendFeedEntryDisableHardAdExp.LIZ.getValue()).booleanValue() && aweme != null && AwemeAdRankUtilsKt.LIZ(aweme)) || !LJI(f, z2))) {
            return false;
        }
        return true;
    }
}
