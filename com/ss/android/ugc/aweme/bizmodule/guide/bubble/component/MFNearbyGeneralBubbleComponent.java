package com.ss.android.ugc.aweme.bizmodule.guide.bubble.component;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1003780c7R;
import X.C1004420c8T;
import X.C14ED;
import X.C1BN0;
import X.C1BSL;
import X.C565630M0g;
import X.C786060Ull;
import X.C788130Up6;
import X.InterfaceC1004410c8S;
import X.InterfaceC1005800cAh;
import X.InterfaceC1234520i7b;
import Y.AObserverS253S0100000_23;
import Y.AObserverS392S0200000_23;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyByteSyncGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleDoubleCheckManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleShortChainManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.guidescene.NearbyGuideSceneTriggerManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.ugc.aweme.GuideSceneInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MFNearbyGeneralBubbleComponent extends BaseComponent<ViewModel> implements InterfaceC1004410c8S, InterfaceC1234520i7b {
    public static final C1003780c7R b;
    public static NearbyBubbleStruct c;
    public static GuideSceneInfo d;
    public static final /* synthetic */ Collection e;
    public boolean a = true;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0c7R] */
    static {
        ArrayList arrayList = new ArrayList(3);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onDestroy"));
        b = new Object() { // from class: X.0c7R
        };
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFNearbyGeneralBubbleComponent";
    }

    @Override // X.InterfaceC1004410c8S
    public final void LJJZ() {
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        if (NearbyGeneralBubbleManager.LJIIZILJ(getActivity(), false)) {
            if (NearbyGeneralBubbleManager.LJIILLIIL(getActivity(), false)) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNullParameter(activity, "activity");
                NearbyGeneralBubbleManager.LJIJJ(activity, NearbyGeneralBubbleManager.LJIILIIL(1));
                CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "tryTriggerScene：SCENE_MAIN_HOT");
                return;
            }
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNullParameter(activity2, "activity");
            NearbyGeneralBubbleManager.LJIJJ(activity2, NearbyGeneralBubbleManager.LJIILIIL(2));
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "tryTriggerScene：SCENE_MAIN");
        }
    }

    @Override // X.InterfaceC1234520i7b
    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
        if (!Intrinsics.areEqual(tabId, "homepage_home") || !MainActivityTabServiceImpl.LJI().isUnderMainTab(getActivity())) {
            return;
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        if (!C565630M0g.LIZ(activity).isCurrentPager("page_feed")) {
            return;
        }
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (iMPFPageAbility != null && iMPFPageAbility.Qd()) {
            return;
        }
        Lazy lazy = NearbyGuideSceneTriggerManager.LIZ;
        NearbyGuideSceneTriggerManager.LIZ(getActivity(), new C786060Ull());
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity2 = getActivity();
        c788130Up6.getClass();
        InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity2);
        if (interfaceC1005800cAh != null && interfaceC1005800cAh.isUnderRecommendFeed()) {
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleManager.LJIJJLI(getActivity());
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (BaseMainPageExperimentHelper.LIZJ()) {
                CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "onViewCreated: addListener");
                ConcurrentHashMap<String, Long> concurrentHashMap = NearbyByteSyncGeneralBubbleManager.LIZ;
                NearbyByteSyncGeneralBubbleManager.LIZIZ.add(this);
                C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                if (mPFTabChangeAbility != null) {
                    mPFTabChangeAbility.kf1(this);
                }
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                FragmentActivity activity = getActivity();
                c565630M0g.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
                abstractC21647719h2LIZ.rl1(getActivity(), new AObserverS392S0200000_23(abstractC21647719h2LIZ, this, 0));
                abstractC21647719h2LIZ.Cl1(getActivity(), new AObserverS253S0100000_23(this, 13));
                NearbyGeneralBubbleShortChainManager.LIZJ();
                return;
            }
            return;
        }
        if (i == 102) {
            if (this.a) {
                this.a = false;
                return;
            }
            boolean z2 = NearbyGeneralBubbleShortChainManager.LIZIZ;
            if (!NearbyGeneralBubbleShortChainManager.LIZIZ && NearbyGeneralBubbleShortChainManager.LIZ > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                long j = NearbyGeneralBubbleShortChainManager.LIZ;
                if (jCurrentTimeMillis > j) {
                    QmiHandler.removeCallbacks2((Handler) NearbyGeneralBubbleShortChainManager.LIZJ.getValue(), (Runnable) NearbyGeneralBubbleShortChainManager.LIZLLL.getValue());
                    NearbyGeneralBubbleShortChainManager.LIZLLL();
                } else {
                    NearbyGeneralBubbleShortChainManager.LJ(j);
                }
            }
            if (!MainActivityTabServiceImpl.LJI().isUnderMainTab(getActivity())) {
                return;
            }
            C565630M0g c565630M0g2 = AbstractC21647719h2.w;
            FragmentActivity activity2 = getActivity();
            c565630M0g2.getClass();
            if (!C565630M0g.LIZ(activity2).isCurrentPager("page_feed")) {
                return;
            }
            C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
            if (iMPFPageAbility != null && iMPFPageAbility.Qd()) {
                return;
            }
            C1004420c8T c1004420c8T = (C1004420c8T) ViewModelProviders.of(getActivity()).get(C1004420c8T.class);
            c1004420c8T.e = c;
            c1004420c8T.f = d;
            c = null;
            d = null;
            Lazy lazy = NearbyGuideSceneTriggerManager.LIZ;
            NearbyGuideSceneTriggerManager.LIZ(getActivity(), new C786060Ull());
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity3 = getActivity();
            c788130Up6.getClass();
            InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity3);
            if (interfaceC1005800cAh == null || !interfaceC1005800cAh.isUnderRecommendFeed()) {
                return;
            }
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleManager.LJIJJLI(getActivity());
            return;
        }
        if (i == 103) {
            if (BaseMainPageExperimentHelper.LIZJ()) {
                ConcurrentHashMap<String, Long> concurrentHashMap2 = NearbyByteSyncGeneralBubbleManager.LIZ;
                NearbyByteSyncGeneralBubbleManager.LIZIZ.remove(this);
            }
            Disposable disposable = NearbyGeneralBubbleShortChainManager.LJ;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
            Disposable disposable2 = NearbyGeneralBubbleShortChainManager.LJFF;
            if (disposable2 != null && !disposable2.isDisposed()) {
                disposable2.dispose();
            }
            QmiHandler.removeCallbacksAndMessages2((Handler) NearbyGeneralBubbleShortChainManager.LIZJ.getValue(), null);
            Disposable disposable3 = NearbyGeneralBubbleDoubleCheckManager.LIZ;
            if (disposable3 != null && !disposable3.isDisposed()) {
                disposable3.dispose();
            }
        }
    }
}
