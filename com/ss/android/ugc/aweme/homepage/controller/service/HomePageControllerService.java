package com.ss.android.ugc.aweme.homepage.controller.service;

import X.C0XX2;
import X.C0XX5;
import X.C0XX6;
import X.C0XX7;
import X.C0XX8;
import X.C0XXG;
import X.C2208461BOv;
import X.C782180UfV;
import X.C782190UfW;
import X.C854480XXf;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.homepage.controller.HomePageControllerConst$ModuleType;
import com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService;
import com.ss.android.ugc.aweme.homepage.experiment.BottomTabHomeTabRefreshOptExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageControllerExpr;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HomePageControllerService implements IHomePageControllerService {
    public static volatile HomePageControllerService LIZ;

    public static HomePageControllerService LJIIL() {
        if (LIZ == null) {
            synchronized (HomePageControllerService.class) {
                if (LIZ == null) {
                    LIZ = new HomePageControllerService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final int LIZ(boolean z) {
        return z ? R.drawable.__res_0x7f082495 : R.drawable.__res_0x7f082494;
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final boolean LJI() {
        return !HomePageControllerExpr.LIZIZ().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final boolean LJ() {
        if (((C854480XXf) BottomTabHomeTabRefreshOptExp.LIZIZ.getValue()).LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final boolean LJIIIZ() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        return C2208461BOv.LIZIZ().LIZLLL().contains("homepage_hot_container");
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final boolean LJIIJJI() {
        if (((C854480XXf) BottomTabHomeTabRefreshOptExp.LIZIZ.getValue()).LIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final <T> C0XXG<T> LIZJ(String moduleUIType, C0XX2 cContext) {
        Intrinsics.checkNotNullParameter(moduleUIType, "moduleUIType");
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        if (Intrinsics.areEqual(moduleUIType, HomePageControllerConst$ModuleType.GRID_LIST.getValue())) {
            return new C0XX7(cContext);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final <T> C0XXG<T> LJFF(String moduleUIType, C0XX2 cContext) {
        Intrinsics.checkNotNullParameter(moduleUIType, "moduleUIType");
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        if (Intrinsics.areEqual(moduleUIType, HomePageControllerConst$ModuleType.GRID_LIST.getValue())) {
            return new C0XX6(cContext);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final void LJII(FragmentActivity activity, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C782180UfV c782180UfVLIZ = C782190UfW.LIZ(activity);
        if (c782180UfVLIZ != null) {
            c782180UfVLIZ.b.observe(activity, observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final <T> C0XXG<T> LJIIIIZZ(String moduleUIType, C0XX2 cContext) {
        Intrinsics.checkNotNullParameter(moduleUIType, "moduleUIType");
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        if (Intrinsics.areEqual(moduleUIType, HomePageControllerConst$ModuleType.GRID_LIST.getValue())) {
            return new C0XX5(cContext);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final void LJIIJ(FragmentActivity activity, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C782180UfV c782180UfVLIZ = C782190UfW.LIZ(activity);
        if (c782180UfVLIZ != null) {
            c782180UfVLIZ.a.observe(activity, observer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final View LIZIZ(C0XXG<C0XX8> c0xxg, boolean z, int i) {
        Intrinsics.checkNotNull(c0xxg, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.controller.templateui.GridDoubleRadioBoxView");
        View view = (View) c0xxg;
        if (z) {
            if (i != 0) {
                if (i != 1) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.diq);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dir);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dip);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
        if (i != 0) {
            if (i != 1) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.diu);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.diw);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dit);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C0XXG<X.C0XX8> r6, boolean r7, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "newTitle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r6 instanceof X.C0XX7
            r4 = 0
            if (r0 == 0) goto L58
            X.0XX7 r6 = (X.C0XX7) r6
            if (r6 == 0) goto L58
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Boolean, java.lang.Boolean>> r0 = r6.j
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Boolean, java.lang.Boolean>> r3 = r6.j
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)
            if (r0 == 0) goto L59
            java.lang.Object r0 = r0.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L26:
            boolean r0 = r0.booleanValue()
        L2a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.<init>(r1, r0)
            r3.setValue(r2)
            java.lang.String r3 = "..."
            r2 = 10
            r1 = 2131379537(0x7f0a4551, float:1.8379337E38)
            if (r7 == 0) goto L74
            boolean r0 = kotlin.text.StringsKt.isBlank(r8)
            r0 = r0 ^ 1
            if (r0 == 0) goto L74
            int r0 = r8.length()
            if (r0 <= 0) goto L74
            android.view.View r1 = r6.LJFF(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r0 = X.C1345890l1E.LIZ(r2, r8, r3)
            r1.setText(r0)
        L58:
            return
        L59:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L72
            X.0Ufm r0 = r0.getViewModel()
            if (r0 == 0) goto L72
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.a
            if (r0 == 0) goto L72
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L72
            goto L26
        L72:
            r0 = 1
            goto L2a
        L74:
            android.view.View r1 = r6.LJFF(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            X.0XX8 r0 = r6.g
            if (r0 == 0) goto L82
            java.lang.String r4 = r0.LJIIJ()
        L82:
            java.lang.String r0 = X.C1345890l1E.LIZ(r2, r4, r3)
            r1.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.controller.service.HomePageControllerService.LIZLLL(X.0XXG, boolean, java.lang.String):void");
    }
}
