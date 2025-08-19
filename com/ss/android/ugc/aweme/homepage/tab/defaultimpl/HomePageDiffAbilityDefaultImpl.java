package com.ss.android.ugc.aweme.homepage.tab.defaultimpl;

import X.C1BVU;
import X.C20524115Cq;
import X.C2210251BVs;
import Y.AObjectS506S0100000_27;
import Y.AObjectS522S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor;
import com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility;
import com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class HomePageDiffAbilityDefaultImpl implements IHomePageDiffAbility {
    public static volatile HomePageDiffAbilityDefaultImpl LIZ;

    public static HomePageDiffAbilityDefaultImpl LJJIJIL() {
        if (LIZ == null) {
            synchronized (HomePageDiffAbilityDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomePageDiffAbilityDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LIZIZ(String tabId, String defaultText) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(defaultText, "defaultText");
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIIJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIILLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIL() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJJ() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJJI() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJJIFFI() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJJIJIIJI() {
    }

    public static IHomePageDiffAbility LJJIJIIJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageDiffAbility.class, false);
        if (serviceFromMap != null) {
            return (IHomePageDiffAbility) serviceFromMap;
        }
        return LJJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIJ(C1BVU tabView) {
        Intrinsics.checkNotNullParameter(tabView, "tabView");
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final IHomePageUIConfigProcessor LIZJ(Function0<? extends IHomePageUIConfigProcessor> invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        return invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJFF(Function0<Unit> invoke) {
        Intrinsics.checkNotNullParameter(invoke, "invoke");
        invoke.invoke();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final int LJIIIZ(Function0<Integer> invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        return invokeDefault.invoke().intValue();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIIL(AObjectS506S0100000_27 invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final IDotSizeProcessor LJIILIIL(Function0<? extends IDotSizeProcessor> invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        return invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIJJ(Function0 invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final String LJJII(Function0 invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        return (String) invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJJIII(AObjectS506S0100000_27 invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final String LJJIIJZLJL(Function0<String> invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        return invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final C20524115Cq LJJIIZ(Function0<C20524115Cq> invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        return invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final int LJJIIZI(Function0<Integer> invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        return invokeDefault.invoke().intValue();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJJIJ(AObjectS522S0100000_44 invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIIIIZZ(Activity act, Function0<? extends Object> invokeDefault) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final C2210251BVs LJIIJJI(Context context, String tabType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return new C2210251BVs(context, tabType, true);
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final C2210251BVs LJJIIJ(Context context, String tabType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return new C2210251BVs(context, tabType, true);
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJ(View view, float f, Function2<? super View, ? super Float, Unit> invokeDefault) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        invokeDefault.invoke(view, Float.valueOf(f));
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility
    public final void LJIJJLI(View tabView, boolean z, boolean z2, Function3<? super View, ? super Boolean, ? super Boolean, Unit> invokeDefault) {
        Intrinsics.checkNotNullParameter(tabView, "tabView");
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        invokeDefault.invoke(tabView, Boolean.valueOf(z), Boolean.valueOf(z2));
    }
}
