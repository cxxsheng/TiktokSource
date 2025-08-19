package com.ss.android.ugc.aweme.favorites.folder;

import X.C10GH;
import X.C10GI;
import X.C19252910Ds;
import X.C1EAQ;
import X.C2047807tR;
import X.C2047907tS;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.FavoriteFansLikeAB;
import com.ss.android.ugc.aweme.favorites.folder.fanslike.FavoriteFansLikeKevaHelper;
import com.ss.android.ugc.aweme.favorites.folder.step.StepAfterFansLikeVideoFavored;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FavoritesExternalKt {
    public static final <T> Lazy<T> LIZLLL(Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) initializer);
    }

    public static final C10GH LJFF(C10GH c10gh) {
        Intrinsics.checkNotNullParameter(c10gh, "<this>");
        if (TextUtils.equals(C19252910Ds.LIZ().LIZIZ, "fanstong_homepage") && !PadCommonServiceImpl.LIZJ().isPad()) {
            Lazy lazy = FavoriteFansLikeKevaHelper.LIZ;
            Lazy lazy2 = FavoriteFansLikeAB.LIZ;
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn() && FavoriteFansLikeAB.LIZIZ) {
                double dCurrentTimeMillis = System.currentTimeMillis() - FavoriteFansLikeKevaHelper.LIZ().getLong(FavoriteFansLikeKevaHelper.LIZJ("create_rec_folder_success_timestamp"), 0L);
                double d = 86400000L;
                C2047907tS.LIZ.getClass();
                C2047807tR c2047807tR = C2047907tS.LIZIZ;
                if (dCurrentTimeMillis > c2047807tR.LIZIZ() * d) {
                    if (System.currentTimeMillis() - FavoriteFansLikeKevaHelper.LIZ().getLong(FavoriteFansLikeKevaHelper.LIZJ("dismiss_snackbar_timestamp"), 0L) > d * c2047807tR.LIZ()) {
                        long j = FavoriteFansLikeKevaHelper.LIZ().getLong(FavoriteFansLikeKevaHelper.LIZJ("close_or_create_fail_num"), 0L);
                        long j2 = FavoriteFansLikeKevaHelper.LIZ().getLong(FavoriteFansLikeKevaHelper.LIZJ("close_or_create_fail_timestamp"), 0L);
                        if (j == 0 || (j != 1 ? !(j != 2 ? System.currentTimeMillis() - j2 <= 2592000000L : System.currentTimeMillis() - j2 <= 604800000) : System.currentTimeMillis() - j2 > 259200000)) {
                            StepAfterFansLikeVideoFavored stepAfterFansLikeVideoFavored = StepAfterFansLikeVideoFavored.LJFF;
                            LIZ(stepAfterFansLikeVideoFavored, null, new ALambdaS869S0100000_38(c10gh, 192), null, null);
                            return stepAfterFansLikeVideoFavored;
                        }
                    }
                }
            }
        }
        return c10gh;
    }

    public static final void LJ(View view, FragmentActivity fragmentActivity, Function1 extraBlock) {
        Intrinsics.checkNotNullParameter(extraBlock, "extraBlock");
        Bundle bundle = new Bundle();
        extraBlock.invoke(bundle);
        if (view == null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "aweme://aweme/detail/");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
        } else {
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(fragmentActivity, "aweme://aweme/detail/");
            smartRouteBuildRoute2.withParam(bundle);
            smartRouteBuildRoute2.withBundleAnimation(c1eaqLIZ.toBundle());
            smartRouteBuildRoute2.open();
        }
    }

    public static final void LIZ(C10GH c10gh, Function0 function0, Function0 function02, Function0 function03, Function0 function04) {
        C10GH c10gh2 = c10gh;
        Intrinsics.checkNotNullParameter(c10gh2, "<this>");
        C10GH c10ghLIZLLL = c10gh2.LIZLLL();
        C10GH c10gh3 = c10gh2.LIZIZ;
        C10GH c10ghLIZIZ = c10gh2.LIZIZ();
        C10GH c10ghLIZJ = c10gh2.LIZJ();
        if (function0 != null) {
            c10gh2.LJII(LIZJ(c10gh2, c10ghLIZLLL, c10gh3, c10ghLIZIZ, c10ghLIZJ, function0));
        }
        if (function02 != null) {
            c10gh2 = c10gh2;
            c10ghLIZLLL = c10ghLIZLLL;
            c10gh3 = c10gh3;
            c10ghLIZIZ = c10ghLIZIZ;
            c10ghLIZJ = c10ghLIZJ;
            C10GI c10giLIZJ = LIZJ(c10gh2, c10ghLIZLLL, c10gh3, c10ghLIZIZ, c10ghLIZJ, function02);
            Intrinsics.checkNotNullParameter(c10giLIZJ, "<set-?>");
            c10gh2.LIZIZ = c10giLIZJ;
        }
        if (function03 != null) {
            c10gh2 = c10gh2;
            c10ghLIZLLL = c10ghLIZLLL;
            c10gh3 = c10gh3;
            c10ghLIZIZ = c10ghLIZIZ;
            c10ghLIZJ = c10ghLIZJ;
            c10gh2.LJFF(LIZJ(c10gh2, c10ghLIZLLL, c10gh3, c10ghLIZIZ, c10ghLIZJ, function03));
        }
        if (function04 != null) {
            c10gh2.LJI(LIZJ(c10gh2, c10ghLIZLLL, c10gh3, c10ghLIZIZ, c10ghLIZJ, function04));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.10GI] */
    public static final C10GI LIZJ(final C10GH c10gh, final C10GH c10gh2, final C10GH c10gh3, final C10GH c10gh4, final C10GH c10gh5, final Function0<? extends Object> function0) {
        return new C10GH() { // from class: X.10GI
            @Override // X.C10GH
            public final void LJ() {
                C10GH c10gh6;
                Object objInvoke = function0.invoke();
                if ((objInvoke instanceof C10GH) && (c10gh6 = (C10GH) objInvoke) != null) {
                    c10gh6.LJ();
                }
                c10gh.LJII(c10gh2);
                C10GH c10gh7 = c10gh;
                C10GH c10gh8 = c10gh3;
                c10gh7.getClass();
                Intrinsics.checkNotNullParameter(c10gh8, "<set-?>");
                c10gh7.LIZIZ = c10gh8;
                c10gh.LJFF(c10gh4);
                c10gh.LJI(c10gh5);
            }
        };
    }
}
