package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C1688500tvp;
import X.C2203261B4v;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("homepage_mediumvideo_card_layout")
/* loaded from: classes42.dex */
public final class PageLayoutSetting {

    @Group(isDefault = true, value = "线上对照,混合")
    public static final C2203261B4v LIZ;
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        if (LIZLLL().LIZ() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (LIZLLL().LIZ() == 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZLLL().LIZ() == 4) {
            return true;
        }
        return false;
    }

    public static C2203261B4v LIZLLL() {
        return (C2203261B4v) LIZIZ.getValue();
    }

    public static boolean LJFF() {
        if (LIZLLL().LIZ() == 3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        T c2203261B4v;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (IPadUIService.LIZ.getInstance().isPad()) {
                C2203261B4v c2203261B4v2 = new C2203261B4v();
                c2203261B4v2.LJI();
                c2203261B4v2.LJIIIIZZ();
                c2203261B4v2.LJII();
                c2203261B4v = c2203261B4v2;
            } else {
                c2203261B4v = new C2203261B4v();
            }
            callResult.value = c2203261B4v;
        }
        LIZ = (C2203261B4v) callScope.getCallResult().value;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(439));
    }

    public static int LJ() {
        if (LIZLLL().LIZIZ() && LIZLLL().LIZLLL() > 0) {
            return LIZLLL().LIZLLL();
        }
        int iLIZ = LIZLLL().LIZ();
        if (iLIZ == -1) {
            return LIZLLL().LJ() + 1;
        }
        if (iLIZ == 0) {
            if (IPadUIService.LIZ.getInstance().isPad()) {
                return 20;
            }
            return 8;
        }
        if (iLIZ == 1) {
            if (C1688500tvp.LIZ()) {
                return 10;
            }
            if (C1688500tvp.LIZIZ()) {
                return 14;
            }
            return 9;
        }
        if (iLIZ == 2) {
            return 4;
        }
        return 8;
    }
}
