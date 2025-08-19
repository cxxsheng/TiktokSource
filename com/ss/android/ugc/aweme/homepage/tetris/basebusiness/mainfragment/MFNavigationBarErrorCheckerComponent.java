package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C03HC;
import X.C0O4K;
import X.C1100704Cc;
import X.C14HE;
import X.C1BUH;
import X.C1D5G;
import X.C21337218Vj;
import X.C565630M0g;
import X.C790990Uti;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFNavigationBarErrorCheckerComponent;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MFNavigationBarErrorCheckerComponent extends ViewBaseComponent<ViewModel> {
    public static final /* synthetic */ Collection h;
    public boolean f;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 216));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 217));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 215));

    static {
        ArrayList arrayList = new ArrayList(2);
        h = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), h);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFNavigationBarErrorCheckerComponent";
    }

    public final boolean LLIIIL() {
        Fragment fragment;
        Integer visibility;
        Object objValueOf = null;
        if (EzHomePage.getBottomTabAbility() != null && EzHomePage.getTopTabAbility() != null && (fragment = getFragment()) != null && fragment.isResumed() && !getActivity().isFinishing() && !getActivity().isDestroyed()) {
            if (!C14HE.LJIJI(getActivity())) {
                C1BUH.LIZIZ.LJIIIIZZ("MFNavigationBarErrorCheckerComponent", "not checkError. Navigation not visible");
                return false;
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null && (visibility = bottomTabAbility.getVisibility()) != null && visibility.intValue() == 0) {
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null) {
                    objValueOf = bottomTabAbility2.currentShowTab();
                }
                if (!Intrinsics.areEqual(objValueOf, "homepage_home")) {
                    return false;
                }
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C21337218Vj value = C03HC.LIZ().LIZ.getValue();
                if (value != null && Intrinsics.areEqual(value.LIZIZ, "TopView") && !Intrinsics.areEqual(value.LIZ, "Gone")) {
                    C1BUH.LIZIZ.LIZLLL("MFNavigationBarErrorCheckerComponent", "not checkError, splash ad showing!");
                    return false;
                }
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                FragmentActivity activity = getActivity();
                c565630M0g.getClass();
                if (!Intrinsics.areEqual(C565630M0g.LIZ(activity).getCurrentPagerName(), "page_feed")) {
                    C1BUH.LIZIZ.LJIIIIZZ("MFNavigationBarErrorCheckerComponent", "not checkError. not in FeedPage");
                    return false;
                }
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility != null && mPFHomeTabBubbleAbility.Xn()) {
                    C1BUH.LIZIZ.LJIIIIZZ("MFNavigationBarErrorCheckerComponent", "not checkError. not allow bubble show.");
                    return false;
                }
                if (!DialogShowingManager.Companion.getInstance(getActivity()).isAnyPanelShowing(false)) {
                    return true;
                }
                C1BUH.LIZIZ.LJIIIIZZ("MFNavigationBarErrorCheckerComponent", "not checkError. dialog showing.");
                return false;
            }
            C1BUH.LIZIZ.LJIIIIZZ("MFNavigationBarErrorCheckerComponent", "not checkError. BottomTab not visible");
            return false;
        }
        C1BUH c1buh = C1BUH.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not checkError. isResumed:");
        Fragment fragment2 = getFragment();
        if (fragment2 != null) {
            objValueOf = Boolean.valueOf(fragment2.isResumed());
        }
        sb.append(objValueOf);
        c1buh.LJIIIIZZ("MFNavigationBarErrorCheckerComponent", StringBuilderCache.release(sb));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            ThreadUtils.LIZJ(15000L, new Runnable() { // from class: X.1FLr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveData<LifecycleOwner> viewLifecycleOwnerLiveData;
                    MFNavigationBarErrorCheckerComponent mFNavigationBarErrorCheckerComponent = this.a;
                    mFNavigationBarErrorCheckerComponent.getClass();
                    C2309581FLt c2309581FLt = new C2309581FLt("hp_navigation_bar_check", (C2309531FLo) mFNavigationBarErrorCheckerComponent.d.getValue());
                    C2309571FLs recover = (C2309571FLs) mFNavigationBarErrorCheckerComponent.e.getValue();
                    Intrinsics.checkNotNullParameter(recover, "recover");
                    c2309581FLt.LIZJ = recover;
                    List<? extends C1FME> triggers = CollectionsKt__CollectionsJVMKt.listOf(C1FM9.LIZ);
                    Intrinsics.checkNotNullParameter(triggers, "triggers");
                    c2309581FLt.LIZLLL = triggers;
                    C2309591FLu c2309591FLuLIZ = c2309581FLt.LIZ();
                    Fragment fragment = mFNavigationBarErrorCheckerComponent.getFragment();
                    LifecycleOwner viewLifecycleOwner = null;
                    if (fragment != null && (viewLifecycleOwnerLiveData = fragment.getViewLifecycleOwnerLiveData()) != null && viewLifecycleOwnerLiveData.getValue() != null) {
                        C790990Uti c790990Uti = C790990Uti.LIZIZ;
                        Fragment fragment2 = mFNavigationBarErrorCheckerComponent.getFragment();
                        if (fragment2 != null) {
                            viewLifecycleOwner = fragment2.getViewLifecycleOwner();
                        }
                        c790990Uti.LIZ(c2309591FLuLIZ, viewLifecycleOwner);
                    }
                    ActivityStack.addAppBackGroundListener((ActivityStack.OnAppBackGroundListener) this.a.g.getValue());
                }
            });
        } else if (i == 202) {
            C790990Uti.LIZIZ.LIZIZ("hp_navigation_bar_check");
            ActivityStack.removeAppBackGroundListener((ActivityStack.OnAppBackGroundListener) this.g.getValue());
        }
    }
}
