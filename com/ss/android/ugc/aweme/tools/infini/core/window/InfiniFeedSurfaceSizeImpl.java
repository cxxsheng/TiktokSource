package com.ss.android.ugc.aweme.tools.infini.core.window;

import X.C2268221DjV;
import X.C2276581Dwz;
import X.C706770RhA;
import android.app.Application;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.factory.InfiniFeedSurfaceSize;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class InfiniFeedSurfaceSizeImpl implements InfiniFeedSurfaceSize {
    public static volatile InfiniFeedSurfaceSizeImpl LIZ;

    public static InfiniFeedSurfaceSizeImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (InfiniFeedSurfaceSizeImpl.class) {
                if (LIZ == null) {
                    LIZ = new InfiniFeedSurfaceSizeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.model.factory.InfiniFeedSurfaceSize
    public final Pair<Integer, Integer> LIZ() {
        int iLIZJ;
        Pair pair;
        WindowMetrics windowMetricsLJIILJJIL;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        int iLJIILIIL = C706770RhA.LJIILIIL(applicationLIZIZ);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        int iLJIILJJIL = aVScreenAdaptPresenter.LJIILJJIL(null);
        Context previousActivity = ActivityStack.getPreviousActivity();
        if (previousActivity == null && (previousActivity = ActivityStack.getValidTopActivity()) == null) {
            previousActivity = C2268221DjV.LIZIZ();
        }
        int iLJFF = C706770RhA.LJFF(previousActivity);
        aVScreenAdaptPresenter.LJFF(iLJFF);
        int iLJIIIZ = C706770RhA.LJIIIZ(applicationLIZIZ);
        Intrinsics.checkNotNull(applicationLIZIZ);
        if (Build.VERSION.SDK_INT >= 30 && (windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(applicationLIZIZ)) != null) {
            WindowInsets windowInsets = windowMetricsLJIILJJIL.getWindowInsets();
            Intrinsics.checkNotNullExpressionValue(windowInsets, "getWindowInsets(...)");
            Rect bounds = windowMetricsLJIILJJIL.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
            iLIZJ = bounds.height();
            iLJFF = insetsIgnoringVisibility.bottom;
        } else {
            iLIZJ = C706770RhA.LIZJ(applicationLIZIZ);
        }
        int i = iLIZJ - iLJFF;
        switch (aVScreenAdaptPresenter.LJIIIZ()) {
            case 1:
            case 4:
                pair = TuplesKt.to(Integer.valueOf(iLJIIIZ), Integer.valueOf((i - iLJIILIIL) - iLJIILJJIL));
                break;
            case 2:
            case 5:
                pair = TuplesKt.to(Integer.valueOf(iLJIIIZ), Integer.valueOf(i - iLJIILJJIL));
                break;
            case 3:
            case 6:
                pair = TuplesKt.to(Integer.valueOf(iLJIIIZ), Integer.valueOf(i - iLJIILIIL));
                break;
            default:
                pair = TuplesKt.to(Integer.valueOf(iLJIIIZ), Integer.valueOf(i));
                break;
        }
        Rect rectLIZ = C2276581Dwz.LIZ(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        return TuplesKt.to(Integer.valueOf(rectLIZ.width()), Integer.valueOf(rectLIZ.height()));
    }
}
