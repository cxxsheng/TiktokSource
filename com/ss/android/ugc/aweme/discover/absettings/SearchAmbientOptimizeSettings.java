package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("search_ambient_optimize")
/* loaded from: classes20.dex */
public final class SearchAmbientOptimizeSettings {

    @Group(isDefault = true)
    public static final SearchAmbientOptimizeSettingsModal LIZ = new SearchAmbientOptimizeSettingsModal(false, true, true, true, true, true, true, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(80));
    public static final boolean LIZJ = LIZ().getEnableResultMask();
    public static final boolean LIZLLL = LIZ().getEnableRemoveDividerHeight();
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;
    public static final boolean LJII;
    public static final boolean LJIIIIZZ;
    public static final boolean LJIIIZ;
    public static final boolean LJIIJ;

    public static SearchAmbientOptimizeSettingsModal LIZ() {
        return (SearchAmbientOptimizeSettingsModal) LIZIZ.getValue();
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = true;
        if (LIZ().getEnableFixFlashAmbient() && SearchAmbientRefactorAB.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        LJ = z;
        if (LIZ().getEnableFixGSBackground() && SearchAmbientRefactorAB.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJFF = z2;
        if (LIZ().getEnableFixImmersiveFlash() && SearchAmbientRefactorAB.LIZ()) {
            z3 = true;
        } else {
            z3 = false;
        }
        LJI = z3;
        if (LIZ().getEnableFixDoubleCardInImmersiveHelper() && SearchAmbientRefactorAB.LIZ()) {
            z4 = true;
        } else {
            z4 = false;
        }
        LJII = z4;
        LJIIIIZZ = LIZ().getEnableFixDeleteItemPositionError();
        if (LIZ().getEnableOptimizeGradientContainer() && SearchAmbientRefactorAB.LIZ()) {
            z5 = true;
        } else {
            z5 = false;
        }
        LJIIIZ = z5;
        if (!LIZ().getEnableFixTabBarHeight() || !SearchAmbientRefactorAB.LIZ()) {
            z6 = false;
        }
        LJIIJ = z6;
    }

    public static void LIZIZ(Function0 operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (LIZJ) {
            operation.invoke();
        }
    }
}
