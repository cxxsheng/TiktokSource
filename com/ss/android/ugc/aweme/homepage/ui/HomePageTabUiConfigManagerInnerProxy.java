package com.ss.android.ugc.aweme.homepage.ui;

import X.C1758810vlE;
import X.C1918820zvJ;
import X.C1983007iz;
import X.C19908212o9;
import X.C1BNE;
import X.C1BNM;
import X.C1BXR;
import X.C1BXS;
import X.C1BXT;
import X.C1BXV;
import X.C20299214Od;
import X.C2308821FIv;
import X.InterfaceC2308771FIq;
import android.animation.ArgbEvaluator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility;
import com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageTabConfigApiDefaultImpl;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.main.experiment.TopUnselectedTitleGrayConfig;
import com.ss.android.ugc.aweme.main.screenburn.v5.ScreenInBurnStrategyV5;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.AFLambdaS498S0000000_46;
import kotlin.jvm.internal.ALambdaS71S0010000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomePageTabUiConfigManagerInnerProxy implements InterfaceC2308771FIq {
    public static C1BXS LIZJ;
    public static Integer LJI;
    public static final HomePageTabUiConfigManagerInnerProxy LIZ = new HomePageTabUiConfigManagerInnerProxy();
    public static final ArgbEvaluator LIZIZ = new ArgbEvaluator();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(427));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(425));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(426));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(342));

    public static int LJIILL(float f, int i) {
        return (((int) ((f * 255.0f) + 0.5f)) << 24) | ((int) (i & 16777215));
    }

    public static IHomePageDiffAbility LJIJ() {
        return (IHomePageDiffAbility) LJII.getValue();
    }

    @Override // X.InterfaceC2308771FIq
    public final int LJIIJJI() {
        Integer num = LJI;
        if (num != null) {
            return num.intValue();
        }
        int iLJJIIZI = LJIJ().LJJIIZI(AFLambdaS323S0000000_25.get$arr$(322));
        LJI = Integer.valueOf(iLJJIIZI);
        return iLJJIIZI;
    }

    @Override // X.InterfaceC2308771FIq
    public final boolean isEnable() {
        if (C1BXT.LIZIZ == null) {
            LJIILLIIL();
        }
        Boolean bool = C1BXT.LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static C1BXS LJIILLIIL() {
        C1BXS c1bxsLIZLLL;
        C1BXS c1bxs = LIZJ;
        if (c1bxs != null) {
            return c1bxs;
        }
        C1BXV c1bxvLIZJ = null;
        if (LargeFontModeService.LIZ().isElderModeEnable()) {
            C1BXR c1bxrLIZ = C1BXT.LIZ();
            if (c1bxrLIZ != null) {
                c1bxvLIZJ = c1bxrLIZ.LIZIZ();
            }
            c1bxsLIZLLL = C1BXT.LIZLLL(c1bxvLIZJ);
        } else if (LargeFontModeService.LIZ().isLargeFontMode()) {
            C1BXR c1bxrLIZ2 = C1BXT.LIZ();
            if (c1bxrLIZ2 != null) {
                c1bxvLIZJ = c1bxrLIZ2.LIZ();
            }
            c1bxsLIZLLL = C1BXT.LIZLLL(c1bxvLIZJ);
        } else {
            C1BXR c1bxrLIZ3 = C1BXT.LIZ();
            if (c1bxrLIZ3 != null) {
                c1bxvLIZJ = c1bxrLIZ3.LIZJ();
            }
            c1bxsLIZLLL = C1BXT.LIZLLL(c1bxvLIZJ);
        }
        LIZJ = c1bxsLIZLLL;
        return c1bxsLIZLLL;
    }

    @Override // X.InterfaceC2308771FIq
    public final int LIZ(boolean z) {
        return LJIJ().LJIIIZ(new ALambdaS71S0010000_46(z, 0));
    }

    @Override // X.InterfaceC2308771FIq
    public final void LJIIIZ(DuxTextView duxTextView, DuxImageView duxImageView) {
        LJIJ().LJIIZILJ();
    }

    @Override // X.InterfaceC2308771FIq
    public final void LJFF(float f, View view) {
        if (view == null) {
            return;
        }
        LJIJ().LJ(view, f, AFLambdaS414S0000000_1.get$arr$(74));
    }

    @Override // X.InterfaceC2308771FIq
    public final float LJI(boolean z, boolean z2) {
        Integer numLIZ;
        Float fValueOf;
        boolean z3 = true;
        if (C2308821FIv.LIZ.LJIIJJI() == 1) {
            LJIJ().LJIL();
        } else {
            z3 = false;
        }
        if (z3) {
            return 1.0f;
        }
        if (ScreenInBurnStrategyV6Experiment.LIZ()) {
            if (z2) {
                C1918820zvJ.LIZ.getClass();
                float fLIZ = C1918820zvJ.LIZ("bottom", false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getBottomTabTitleAlpha() = ");
                sb.append(fLIZ);
                sb.append(", from AntiBurnTimeoutGrayExp");
                ALog.i("HomePageTabUiConfigManager", StringBuilderCache.release(sb));
                return fLIZ;
            }
            C1983007iz c1983007iz = (C1983007iz) TopUnselectedTitleGrayConfig.LIZIZ.getValue();
            if (c1983007iz != null && (numLIZ = c1983007iz.LIZ()) != null && (fValueOf = Float.valueOf(ScreenInBurnStrategyV5.LIZIZ(numLIZ.intValue(), 255))) != null) {
                float fFloatValue = fValueOf.floatValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getBottomTabTitleAlpha() = ");
                sb2.append(fFloatValue);
                sb2.append(", from screenInBurnStrategyV6");
                ALog.i("HomePageTabUiConfigManager", StringBuilderCache.release(sb2));
                return fFloatValue;
            }
        }
        if (!isEnable()) {
            if (z2) {
                return 1.0f;
            }
            return 0.6f;
        }
        C1758810vlE c1758810vlE = LJIILLIIL().LIZLLL;
        if (z) {
            if (z2) {
                return c1758810vlE.LIZ;
            }
            return c1758810vlE.LIZJ;
        }
        if (z2) {
            return c1758810vlE.LIZIZ;
        }
        return c1758810vlE.LIZLLL;
    }

    @Override // X.InterfaceC2308771FIq
    public final float LJIILJJIL(boolean z, boolean z2) {
        Integer numLIZIZ;
        Float fValueOf;
        if (ScreenInBurnStrategyV6Experiment.LIZ()) {
            if (z2) {
                C1918820zvJ.LIZ.getClass();
                float fLIZ = C1918820zvJ.LIZ("top", false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTopTabTitleAlpha() = ");
                sb.append(fLIZ);
                sb.append(", from AntiBurnTimeoutGrayExp");
                ALog.i("HomePageTabUiConfigManager", StringBuilderCache.release(sb));
                return fLIZ;
            }
            C1983007iz c1983007iz = (C1983007iz) TopUnselectedTitleGrayConfig.LIZIZ.getValue();
            if (c1983007iz != null && (numLIZIZ = c1983007iz.LIZIZ()) != null && (fValueOf = Float.valueOf(ScreenInBurnStrategyV5.LIZIZ(numLIZIZ.intValue(), 255))) != null) {
                float fFloatValue = fValueOf.floatValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getTopUnselectedTitleAlpha() = ");
                sb2.append(fFloatValue);
                sb2.append(", from screenInBurnStrategyV6");
                ALog.i("HomePageTabUiConfigManager", StringBuilderCache.release(sb2));
                return fFloatValue;
            }
        }
        if (!isEnable()) {
            if (z2) {
                return 1.0f;
            }
            return 0.6f;
        }
        C1758810vlE c1758810vlE = LJIILLIIL().LIZIZ;
        if (z) {
            if (z2) {
                return c1758810vlE.LIZ;
            }
            return c1758810vlE.LIZJ;
        }
        if (z2) {
            return c1758810vlE.LIZIZ;
        }
        return c1758810vlE.LIZLLL;
    }

    @Override // X.InterfaceC2308771FIq
    public final Integer LIZJ(String tabId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        LJIJ().LIZ(tabId);
        return null;
    }

    public static int LJIIZILJ(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        Object objEvaluate = LIZIZ.evaluate(f, Integer.valueOf(i), Integer.valueOf(i2));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objEvaluate).intValue();
    }

    @Override // X.InterfaceC2308771FIq
    public final void LJII(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        LJIJ().LJIJJLI(view, z, z2, AFLambdaS498S0000000_46.get$arr$(2));
    }

    @Override // X.InterfaceC2308771FIq
    public final int LJIILIIL(float f, boolean z, boolean z2) {
        if (z == z2) {
            return LJIILL(LJIILJJIL(z, true), LJIIIIZZ(z, true, null));
        }
        return LJIIZILJ(f, LJIILL(LJIILJJIL(z, true), LJIIIIZZ(z, true, null)), LJIILL(LJIILJJIL(z2, true), LJIIIIZZ(z2, true, null)));
    }

    @Override // X.InterfaceC2308771FIq
    public final int LIZIZ(Boolean bool, boolean z, boolean z2) {
        if (!isEnable() && bool != null) {
            if (z) {
                if (bool.booleanValue()) {
                    Integer num = (Integer) LJ.getValue();
                    if (num != null) {
                        return num.intValue();
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.ConstTextInverse);
                }
                Integer num2 = (Integer) LJFF.getValue();
                if (num2 != null) {
                    return num2.intValue();
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060095);
            }
            Integer num3 = (Integer) LIZLLL.getValue();
            if (num3 != null) {
                return num3.intValue();
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.TextReverse);
        }
        C20299214Od c20299214Od = LJIILLIIL().LIZJ;
        if (z) {
            if (z2) {
                return c20299214Od.LIZ;
            }
            return c20299214Od.LIZJ;
        }
        if (z2) {
            return c20299214Od.LIZIZ;
        }
        return c20299214Od.LIZLLL;
    }

    @Override // X.InterfaceC2308771FIq
    public final int LJIIIIZZ(boolean z, boolean z2, Integer num) {
        if (!isEnable() && num != null && num.intValue() == 0) {
            if (z) {
                return -1;
            }
            Integer num2 = (Integer) LIZLLL.getValue();
            if (num2 != null) {
                return num2.intValue();
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.TextReverse);
        }
        C20299214Od c20299214Od = LJIILLIIL().LIZ;
        if (z) {
            if (z2) {
                return c20299214Od.LIZ;
            }
            return c20299214Od.LIZJ;
        }
        if (z2) {
            return c20299214Od.LIZIZ;
        }
        return c20299214Od.LIZLLL;
    }

    @Override // X.InterfaceC2308771FIq
    public final int LIZLLL(float f, boolean z, boolean z2, boolean z3, boolean z4) {
        return LJIIZILJ(f, LJIIIIZZ(z, z2, null), LJIIIIZZ(z3, z4, null));
    }

    @Override // X.InterfaceC2308771FIq
    public final float LJIIJ(float f, boolean z, boolean z2, boolean z3, boolean z4) {
        float fLJIILJJIL = LJIILJJIL(z, z2);
        float fLJIILJJIL2 = LJIILJJIL(z3, z4);
        if (fLJIILJJIL != fLJIILJJIL2) {
            return fLJIILJJIL + ((fLJIILJJIL2 - fLJIILJJIL) * f);
        }
        return fLJIILJJIL;
    }

    @Override // X.InterfaceC2308771FIq
    public final Pair LJIIL(int i, String tabId, String defaultText, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(defaultText, "defaultText");
        LJIJ().LIZIZ(tabId, defaultText);
        return null;
    }

    @Override // X.InterfaceC2308771FIq
    public final C19908212o9 LJ(String tabId, boolean z, boolean z2, boolean z3, C1BNM c1bnm) {
        C1BNE c1bne;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        IHomePageTabConfigApi iHomePageTabConfigApiLJII = HomePageTabConfigApiDefaultImpl.LJII();
        Drawable drawable = null;
        if (iHomePageTabConfigApiLJII == null) {
            return null;
        }
        if (z3) {
            iHomePageTabConfigApiLJII.LJI(tabId);
            iHomePageTabConfigApiLJII.LIZJ(tabId);
        }
        if (c1bnm != null && (c1bne = c1bnm.LJIIJ) != null && c1bne.LIZJ() && c1bne.LIZIZ()) {
            drawable = z ? z2 ? c1bne.LJFF : c1bne.LJFF : z2 ? c1bne.LJII : c1bne.LJI;
        }
        iHomePageTabConfigApiLJII.LIZ(tabId);
        return new C19908212o9(null, null, null, drawable, 3);
    }
}
