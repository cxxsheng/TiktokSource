package com.ss.android.ugc.aweme.basic.component.mainfragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C14ED;
import X.C1BN0;
import X.C547560LSt;
import X.C565630M0g;
import X.C972830bJW;
import X.C989090bjk;
import X.InterfaceC1234520i7b;
import Y.AObserverS382S0200000_1;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.container.common.lifecycle.NearbyLifecycle;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.xtab.XTabService;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MFNearbyCommonLifecycleObserver extends BaseComponent<ViewModel> implements InterfaceC1234520i7b {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFNearbyCommonLifecycleObserver";
    }

    public static void LLFZ() {
        Boolean boolValueOf;
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
        Boolean boolValueOf2 = null;
        if (iMFPageAbility != null) {
            boolValueOf = Boolean.valueOf(iMFPageAbility.z70());
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false)) {
            C972830bJW<NearbyLifecycle> c972830bJW = NearbyLifecycle.LIZJ;
            NearbyLifecycle nearbyLifecycleLIZ = C989090bjk.LIZ(NearbyPageType.TAB_NEARBY);
            if (nearbyLifecycleLIZ != null) {
                nearbyLifecycleLIZ.LIZ();
                return;
            }
            return;
        }
        IMFPageAbility iMFPageAbility2 = ezHomePage.getIMFPageAbility();
        if (iMFPageAbility2 != null) {
            boolValueOf2 = Boolean.valueOf(iMFPageAbility2.F80());
        }
        if (!C547560LSt.LIZLLL(boolValueOf2, false)) {
            return;
        }
        C972830bJW<NearbyLifecycle> c972830bJW2 = NearbyLifecycle.LIZJ;
        NearbyLifecycle nearbyLifecycleLIZ2 = C989090bjk.LIZ(NearbyPageType.TAB_GROUP_BUY);
        if (nearbyLifecycleLIZ2 == null) {
            return;
        }
        nearbyLifecycleLIZ2.LIZ();
    }

    @Override // X.InterfaceC1234520i7b
    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
        if (Intrinsics.areEqual(tabId, "homepage_home")) {
            LLFZ();
        } else if (Intrinsics.areEqual(tabId, "homepage_hot")) {
            NearbyEnterStatusHelper.LIZLLL = true;
        }
        if (!Intrinsics.areEqual(tabId, "homepage_hot")) {
            if ((!Intrinsics.areEqual(tabId, "homepage_nearby") && !Intrinsics.areEqual(tabId, "homepage_xtab")) || (Intrinsics.areEqual(tabId, "homepage_xtab") && !Intrinsics.areEqual(XTabService.INSTANCE.getShowingXTabChannel(), "nearby"))) {
                NearbyEnterStatusHelper.LIZLLL = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            abstractC21647719h2LIZ.rl1(getActivity(), new AObserverS382S0200000_1(abstractC21647719h2LIZ, this, 11));
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(this);
                return;
            }
            return;
        }
        if (i == 102) {
            LLFZ();
        }
    }
}
