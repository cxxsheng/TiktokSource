package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1690660tzJ;
import X.C1B2O;
import X.C1BS2;
import X.C1BSW;
import X.C1BTG;
import X.C20212813wB;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC2209201BRr;
import Y.AObjectS92S0200000_40;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MFPageStateComponent extends BaseComponent<ViewModel> implements C1BSW {
    public static final /* synthetic */ Collection b;
    public PagerAdapter a;

    static {
        ArrayList arrayList = new ArrayList(3);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFPageStateComponent";
    }

    @Override // X.C1BSW
    public final void T7(int i) {
        int iSJ;
        Boolean boolValueOf;
        InterfaceC2209201BRr interfaceC2209201BRrUE;
        C1690660tzJ c1690660tzJ = new C1690660tzJ(i, 2, 0);
        if (this.a != null) {
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
            if (iMFPageAbility != null) {
                iSJ = iMFPageAbility.SJ();
            } else {
                iSJ = -1;
            }
            C1BS2 iMFViewPagerAbility = ezHomePage.getIMFViewPagerAbility();
            if (iMFViewPagerAbility != null && (interfaceC2209201BRrUE = iMFViewPagerAbility.UE()) != null) {
                boolValueOf = Boolean.valueOf(interfaceC2209201BRrUE.Id(iSJ));
            } else {
                boolValueOf = null;
            }
            if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
                FragmentActivity activity = getActivity();
                companion.getClass();
                C1B2O c1b2o = (C1B2O) IMFPageAbility.Companion.LIZ(activity);
                if (c1b2o != null) {
                    boolean zPush = SceneContextTracker.push(c1b2o, "handleResumeP", "fragment");
                    c1b2o.handleResumeP(c1690660tzJ);
                    SceneContextTracker.pop(zPush);
                    return;
                }
                return;
            }
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleResumeP, tabPosition:");
            sb.append(iSJ);
            sb.append(" FragNotReady");
            c1btg.LIZLLL("MFPageStateComponent", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1BSW
    public final void W0(int i) {
        int iSJ;
        Boolean boolValueOf;
        InterfaceC2209201BRr interfaceC2209201BRrUE;
        C1690660tzJ c1690660tzJ = new C1690660tzJ(i, 2, 0);
        if (this.a != null) {
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
            if (iMFPageAbility != null) {
                iSJ = iMFPageAbility.SJ();
            } else {
                iSJ = -1;
            }
            C1BS2 iMFViewPagerAbility = ezHomePage.getIMFViewPagerAbility();
            if (iMFViewPagerAbility != null && (interfaceC2209201BRrUE = iMFViewPagerAbility.UE()) != null) {
                boolValueOf = Boolean.valueOf(interfaceC2209201BRrUE.Id(iSJ));
            } else {
                boolValueOf = null;
            }
            if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
                FragmentActivity activity = getActivity();
                companion.getClass();
                C1B2O c1b2o = (C1B2O) IMFPageAbility.Companion.LIZ(activity);
                if (c1b2o instanceof C1B2O) {
                    boolean zPush = SceneContextTracker.push(c1b2o, "handlePauseP", "fragment");
                    c1b2o.handlePauseP(c1690660tzJ);
                    SceneContextTracker.pop(zPush);
                    return;
                }
                return;
            }
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handlePauseP, tabPosition:");
            sb.append(iSJ);
            sb.append(" FragNotReady");
            c1btg.LIZLLL("MFPageStateComponent", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1BSW
    public final void handlePageResume(boolean z) {
        int iSJ;
        Boolean boolValueOf;
        InterfaceC2209201BRr interfaceC2209201BRrUE;
        if (this.a == null) {
            return;
        }
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
        if (iMFPageAbility != null) {
            iSJ = iMFPageAbility.SJ();
        } else {
            iSJ = -1;
        }
        C1BS2 iMFViewPagerAbility = ezHomePage.getIMFViewPagerAbility();
        if (iMFViewPagerAbility != null && (interfaceC2209201BRrUE = iMFViewPagerAbility.UE()) != null) {
            boolValueOf = Boolean.valueOf(interfaceC2209201BRrUE.Id(iSJ));
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
            FragmentActivity activity = getActivity();
            companion.getClass();
            C1B2O c1b2o = (C1B2O) IMFPageAbility.Companion.LIZ(activity);
            if (c1b2o != null) {
                c1b2o.handlePageResume(z);
            }
        } else {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handlePageResume, tabPosition:");
            sb.append(iSJ);
            sb.append(" FragNotReady");
            c1btg.LIZLLL("MFPageStateComponent", StringBuilderCache.release(sb));
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.onShow();
        }
    }

    @Override // X.C1BSW
    public final void handlePageStop(boolean z) {
        int iSJ;
        Boolean boolValueOf;
        InterfaceC2209201BRr interfaceC2209201BRrUE;
        if (this.a == null) {
            return;
        }
        IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
        FragmentActivity activity = getActivity();
        companion.getClass();
        C1B2O c1b2o = (C1B2O) IMFPageAbility.Companion.LIZ(activity);
        if (c1b2o == null) {
            return;
        }
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
        if (iMFPageAbility != null) {
            iSJ = iMFPageAbility.SJ();
        } else {
            iSJ = -1;
        }
        C1BS2 iMFViewPagerAbility = ezHomePage.getIMFViewPagerAbility();
        if (iMFViewPagerAbility != null && (interfaceC2209201BRrUE = iMFViewPagerAbility.UE()) != null) {
            boolValueOf = Boolean.valueOf(interfaceC2209201BRrUE.Id(iSJ));
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            c1b2o.handlePageStop(z);
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.onHide();
                return;
            }
            return;
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePageStop, tabPosition:");
        sb.append(iSJ);
        sb.append(" FragNotReady");
        c1btg.LIZLLL("MFPageStateComponent", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(C1BSW.class, this, activity);
            return;
        }
        if (i == 102) {
            C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
            Intrinsics.checkNotNull(iMFViewPagerAbility);
            this.a = iMFViewPagerAbility.S4();
            if (getFragment() != null) {
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                FragmentActivity activity2 = getActivity();
                c565630M0g.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity2);
                MutableLiveData<C20212813wB> mutableLiveData = abstractC21647719h2LIZ.f4538t;
                Fragment fragment = getFragment();
                Intrinsics.checkNotNull(fragment);
                mutableLiveData.observe(fragment, new AObjectS92S0200000_40(this, abstractC21647719h2LIZ, 10));
                return;
            }
            return;
        }
        if (i == 103) {
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            FragmentActivity activity3 = getActivity();
            c788130Up62.getClass();
            C788130Up6.LJIIIZ(C1BSW.class, this, activity3);
        }
    }
}
