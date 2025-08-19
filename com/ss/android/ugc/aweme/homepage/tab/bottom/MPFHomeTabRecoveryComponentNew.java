package com.ss.android.ugc.aweme.homepage.tab.bottom;

import X.AbstractC21647719h2;
import X.C039G;
import X.C03HC;
import X.C0M4G;
import X.C0O4K;
import X.C1BUH;
import X.C21337218Vj;
import X.C21626919dg;
import X.C2209211BRs;
import X.C565630M0g;
import X.C790990Uti;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MPFHomeTabRecoveryComponentNew extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 207));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 208));

    static {
        ArrayList arrayList = new ArrayList(2);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFHomeTabRecoveryComponentNew";
    }

    public final boolean LLFZ() {
        boolean z;
        Boolean value;
        MutableLiveData<Boolean> mutableLiveData;
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        if (!Intrinsics.areEqual(C565630M0g.LIZ(activity).getCurrentPagerName(), "page_feed") || !Intrinsics.areEqual(C2209211BRs.LIZ(getActivity()).d.LIZJ("page_feed"), "HOME")) {
            return false;
        }
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C21337218Vj value2 = C03HC.LIZ().LIZ.getValue();
        if (value2 != null && Intrinsics.areEqual(value2.LIZIZ, "TopView")) {
            z = true;
        } else {
            z = false;
        }
        if (z && !Intrinsics.areEqual(value2.LIZ, "Gone")) {
            C1BUH.LIZIZ.LIZLLL("MPFHomeTabRecoveryComponentNew", "checkAndRecover, splash ad showing, abort recover!");
            return false;
        }
        C21626919dg c21626919dgLIZ = C0M4G.LIZ(getActivity());
        String strCurrentShowTab = null;
        if (c21626919dgLIZ != null && (mutableLiveData = c21626919dgLIZ.f4535t) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, Boolean.TRUE)) {
            C1BUH.LIZIZ.LIZLLL("MPFHomeTabRecoveryComponentNew", "checkAndRecover, top tab is hotswitching!");
            return false;
        }
        if (C2TopHeaderRefactor.LIZ()) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab(true);
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_square")) {
                C1BUH.LIZIZ.LIZLLL("MPFHomeTabRecoveryComponentNew", "checkAndRecover, in c2 and do not recover top tabs!");
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            ThreadUtils.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new Runnable() { // from class: X.1FLp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveData<LifecycleOwner> viewLifecycleOwnerLiveData;
                    if (!this.a.getActivity().isFinishing() && !this.a.getActivity().isDestroyed()) {
                        C2309581FLt c2309581FLt = new C2309581FLt("home_tab_auto_recover", (C2309481FLj) this.a.a.getValue());
                        C2309471FLi recover = (C2309471FLi) this.a.b.getValue();
                        Intrinsics.checkNotNullParameter(recover, "recover");
                        c2309581FLt.LIZJ = recover;
                        List<? extends C1FME> triggers = CollectionsKt__CollectionsKt.listOf((Object[]) new C1FME[]{C1FMB.LIZ, C1FM1.LIZ, C1FM0.LIZ});
                        Intrinsics.checkNotNullParameter(triggers, "triggers");
                        c2309581FLt.LIZLLL = triggers;
                        C2309591FLu c2309591FLuLIZ = c2309581FLt.LIZ();
                        Fragment fragment = this.a.getFragment();
                        LifecycleOwner viewLifecycleOwner = null;
                        if (fragment != null && (viewLifecycleOwnerLiveData = fragment.getViewLifecycleOwnerLiveData()) != null && viewLifecycleOwnerLiveData.getValue() != null) {
                            C790990Uti c790990Uti = C790990Uti.LIZIZ;
                            Fragment fragment2 = this.a.getFragment();
                            if (fragment2 != null) {
                                viewLifecycleOwner = fragment2.getViewLifecycleOwner();
                            }
                            c790990Uti.LIZ(c2309591FLuLIZ, viewLifecycleOwner);
                        }
                    }
                }
            });
        } else if (i == 102) {
            C790990Uti.LIZIZ.LIZIZ("home_tab_auto_recover");
        }
    }
}
