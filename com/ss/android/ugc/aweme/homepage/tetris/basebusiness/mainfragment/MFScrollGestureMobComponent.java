package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C0O9V;
import X.C1681780tkz;
import X.C2046707tG;
import X.C21626919dg;
import X.C565630M0g;
import X.C788130Up6;
import Y.AObserverS235S0100000_1;
import Y.AObserverS259S0100000_29;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.ScrollDetector;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MFScrollGestureMobComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection l;
    public AbstractC21647719h2 a;
    public C21626919dg b;
    public boolean c;
    public String f;
    public Aweme g;
    public boolean i;
    public Integer d = -1;
    public Integer e = -1;
    public boolean h = true;
    public final ScrollDetector j = new ScrollDetector("MFScrollGestureMobComponent", null, false, 30);
    public final C1681780tkz k = new C0O9V() { // from class: X.0tkz
        @Override // X.C0O9V
        public final void onEvent(MotionEvent motionEvent) {
            this.LIZ.j.onTouchEvent(motionEvent);
        }
    };

    static {
        ArrayList arrayList = new ArrayList(1);
        l = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return l;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFScrollGestureMobComponent";
    }

    public final void LLFZ() {
        String str;
        if (!this.c) {
            return;
        }
        this.c = false;
        if (!this.h) {
            return;
        }
        if (this.i) {
            str = "slide_left";
        } else {
            str = "slide_right";
        }
        C2046707tG.LIZIZ(this.f, this.g, str, this.j.LJIIIIZZ, UGCMonitor.TYPE_VIDEO, null);
    }

    public final void LLI() {
        Integer numValueOf;
        Integer numValueOf2;
        String eventType;
        Aweme aweme;
        boolean z = true;
        this.c = true;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String strCurrentShowTab = null;
        if (topTabAbility != null) {
            numValueOf = Integer.valueOf(topTabAbility.currentTabPosition());
        } else {
            numValueOf = null;
        }
        this.d = numValueOf;
        AbstractC21647719h2 abstractC21647719h2 = this.a;
        if (abstractC21647719h2 != null) {
            numValueOf2 = Integer.valueOf(abstractC21647719h2.Zk1());
        } else {
            numValueOf2 = null;
        }
        this.e = numValueOf2;
        C21626919dg c21626919dg = this.b;
        if (c21626919dg != null) {
            eventType = c21626919dg.getEventType();
        } else {
            eventType = null;
        }
        this.f = eventType;
        C21626919dg c21626919dg2 = this.b;
        if (c21626919dg2 != null) {
            aweme = c21626919dg2.i;
        } else {
            aweme = null;
        }
        this.g = aweme;
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            strCurrentShowTab = topTabAbility2.currentShowTab();
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_hot_container") && !Intrinsics.areEqual(strCurrentShowTab, "homepage_hot")) {
            z = false;
        }
        this.h = z;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        ScrollableViewPager viewPager;
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, mainActivityLifecycleOwner);
            if (iScrollSwitchAbility != null && (viewPager = iScrollSwitchAbility.getViewPager()) != null) {
                C1681780tkz c1681780tkz = this.k;
                if (viewPager.p2 == null) {
                    viewPager.p2 = new ArrayList();
                }
                if (!((ArrayList) viewPager.p2).contains(c1681780tkz)) {
                    ((ArrayList) viewPager.p2).add(c1681780tkz);
                }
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
            this.a = C565630M0g.LIZ(activity);
            this.b = C0M4G.LIZ(getActivity());
            AbstractC21647719h2 abstractC21647719h2 = this.a;
            if (abstractC21647719h2 != null) {
                abstractC21647719h2.Al1(getActivity(), new AObserverS235S0100000_1(this, 22));
            }
            AbstractC21647719h2 abstractC21647719h22 = this.a;
            if (abstractC21647719h22 != null) {
                abstractC21647719h22.Bl1(getActivity(), new AObserverS259S0100000_29(this, 85));
            }
            AbstractC21647719h2 abstractC21647719h23 = this.a;
            if (abstractC21647719h23 != null) {
                abstractC21647719h23.rl1(getActivity(), new AObserverS235S0100000_1(this, 23));
            }
            AbstractC21647719h2 abstractC21647719h24 = this.a;
            if (abstractC21647719h24 != null) {
                abstractC21647719h24.sl1(getActivity(), new AObserverS259S0100000_29(this, 86));
            }
        }
    }
}
