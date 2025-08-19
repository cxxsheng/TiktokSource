package com.ss.android.ugc.aweme.feed.long_press_panel.ab;

import X.AbstractC21647719h2;
import X.C565630M0g;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("lpp_clean_mode_exp")
/* loaded from: classes24.dex */
public final class LongPressPanelCleanModeExp {
    public static final Lazy LIZ = FeedDescExternalKt.LIZLLL(AFLambdaS327S0000000_29.get$arr$(291));
    public static final Lazy LIZIZ = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(291));
    public static final Lazy LIZJ = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(292));
    public static final Lazy LIZLLL = FeedDescExternalKt.LIZLLL(AFLambdaS327S0000000_29.get$arr$(290));

    public static void LIZ(Activity activity, String str) {
        if (((Number) LIZ.getValue()).intValue() == 1 && (activity instanceof FragmentActivity)) {
            AbstractC21647719h2.w.getClass();
            CommonPageFragment commonPageFragmentGl1 = C565630M0g.LIZ((FragmentActivity) activity).gl1();
            if (commonPageFragmentGl1 != null) {
                ICleanModeService iCleanModeService = (ICleanModeService) LIZLLL.getValue();
                if (str == null) {
                    str = "";
                }
                iCleanModeService.toggleCleanMode(commonPageFragmentGl1, str, (CleanModeCommand) LIZIZ.getValue());
            }
        }
    }

    public static void LIZIZ(Activity activity, String str) {
        if (((Number) LIZ.getValue()).intValue() == 1 && (activity instanceof FragmentActivity)) {
            AbstractC21647719h2.w.getClass();
            CommonPageFragment commonPageFragmentGl1 = C565630M0g.LIZ((FragmentActivity) activity).gl1();
            if (commonPageFragmentGl1 != null) {
                ICleanModeService iCleanModeService = (ICleanModeService) LIZLLL.getValue();
                if (str == null) {
                    str = "";
                }
                iCleanModeService.toggleCleanMode(commonPageFragmentGl1, str, (CleanModeCommand) LIZJ.getValue());
            }
        }
    }
}
