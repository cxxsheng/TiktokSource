package com.ss.android.ugc.aweme.c2recommend.helper;

import X.C14HE;
import X.C920003bv;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HelperActivitySwitchSetting;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public final class C2ViewHelper {
    public static final C2ViewHelper LIZ = new C2ViewHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(188));

    public static float LIZ() {
        return ((Number) LIZIZ.getValue()).floatValue();
    }

    public static int LJ() {
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Boolean bool = Boolean.TRUE;
        c14he.getClass();
        return C14HE.LJI(bool);
    }

    public static int LJFF() {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2r.h.c2v", "gpxsi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 0;
        }
        return ((Number) objCreateFailure).intValue();
    }

    public static int LIZJ() {
        String str = C14HE.LJIILL;
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case 65:
                if (!str.equals("A")) {
                    return 0;
                }
                break;
            case 66:
                if (!str.equals("B")) {
                    return 0;
                }
                break;
            case 67:
            default:
                return 0;
            case 68:
                if (!str.equals("D")) {
                    return 0;
                }
                break;
            case 69:
                if (!str.equals("E")) {
                    return 0;
                }
                break;
        }
        C14HE c14he = C920003bv.LIZ;
        Boolean bool = Boolean.TRUE;
        c14he.getClass();
        return C14HE.LJI(bool);
    }

    public static int LIZLLL() {
        String str = C14HE.LJIILL;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 65) {
                if (iHashCode != 70) {
                    if (iHashCode != 67) {
                        if (iHashCode != 68 || !str.equals("D")) {
                            return 0;
                        }
                    } else if (!str.equals("C")) {
                        return 0;
                    }
                } else if (!str.equals("F")) {
                    return 0;
                }
            } else if (!str.equals("A")) {
                return 0;
            }
            return ScreenUtils.getStatusBarHeight();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context] */
    public static int LJII(Activity activity) {
        Activity applicationContext = activity;
        if (((Number) C2HelperActivitySwitchSetting.LIZ.getValue()).intValue() == 0) {
            if (activity == null) {
                applicationContext = ActivityStack.getTopActivity();
            }
        } else {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        return UIUtils.getStatusBarHeight(applicationContext);
    }

    public static float LIZIZ(int i) {
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            if (i == 1) {
                return 1.15f;
            }
            return LargeFontModeService.LIZ().getFontMode().getFontScale();
        }
        return 1.0f;
    }

    public static void LJI(View view, Integer num) {
        float fontScale;
        NoZoomStrategy noZoomStrategy;
        if ((num == null || num.intValue() != 0) && LargeFontModeService.LIZ().isLargeFontMode()) {
            if (num != null && num.intValue() == 1) {
                fontScale = 1.15f;
            } else {
                fontScale = LargeFontModeService.LIZ().getFontMode().getFontScale();
            }
            if (view != null) {
                if (view instanceof TextView) {
                    noZoomStrategy = NoZoomStrategy.NO_FONT_SCALE;
                } else {
                    noZoomStrategy = NoZoomStrategy.NO_VIEW_ZOOM;
                }
                ViewZoomApiKt.LIZJ(view, 1.15f, fontScale, noZoomStrategy, true, 8);
            }
        }
    }
}
