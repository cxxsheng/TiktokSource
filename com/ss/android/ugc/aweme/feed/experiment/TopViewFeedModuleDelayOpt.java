package com.ss.android.ugc.aweme.feed.experiment;

import X.C03HC;
import X.C1025120cfr;
import X.C2047207tL;
import X.C21337218Vj;
import X.C21401418iP;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@ABKey("topview_feed_module_delay_opt")
/* loaded from: classes28.dex */
public final class TopViewFeedModuleDelayOpt {

    @Group(isDefault = true, value = "对照组")
    public static final C2047207tL LIZ = new C2047207tL(0, 0, false);

    @Group("bind 延迟，不进入清屏模式")
    public static final C2047207tL LIZIZ = new C2047207tL(1, 500, false);

    @Group("init 延迟(会同时延迟 init 和 bind)，不进入清屏模式")
    public static final C2047207tL LIZJ;
    public static final Lazy LIZLLL;

    public static final C2047207tL LIZLLL() {
        return (C2047207tL) LIZLLL.getValue();
    }

    static {
        new C2047207tL(1, 500L, true);
        LIZJ = new C2047207tL(2, 500L, false);
        new C2047207tL(2, 500L, true);
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(375));
    }

    @JvmStatic
    public static final boolean LIZ(int i, String str) {
        BootHomeStyleService.LIZ.getClass();
        if (!BootHomeStyleService.Companion.LIZ().LIZLLL("interactive") && LJ(i, str)) {
            if (LIZLLL().LIZJ() == LIZIZ.LIZJ() || LIZLLL().LIZJ() == LIZJ.LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(int i, String str) {
        BootHomeStyleService.LIZ.getClass();
        if (!BootHomeStyleService.Companion.LIZ().LIZLLL("interactive") && LJ(i, str) && LIZLLL().LIZJ() == LIZJ.LIZJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZJ(Fragment fragment, boolean z) {
        AdFeedUIControlVM adFeedUIControlVMLIZ;
        if (LIZLLL().LIZ() && fragment != null && (fragment instanceof C1025120cfr) && (adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragment)) != null) {
            adFeedUIControlVMLIZ.e.postValue(new C21401418iP(z, "boot_module_delay", 4));
        }
    }

    public static boolean LJ(int i, String str) {
        if (!Intrinsics.areEqual(str, "homepage_hot") || i != 0) {
            return false;
        }
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C21337218Vj value = C03HC.LIZ().LIZ.getValue();
        if (value == null || !value.LIZ() || !Intrinsics.areEqual(value.LIZIZ, "TopView") || value.LIZJ) {
            return false;
        }
        return true;
    }
}
