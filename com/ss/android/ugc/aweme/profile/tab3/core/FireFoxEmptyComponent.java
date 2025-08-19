package com.ss.android.ugc.aweme.profile.tab3.core;

import X.AbstractC2262411Da8;
import X.C039G;
import X.C098S;
import X.C0O4K;
import X.C10Z4;
import X.C1DZZ;
import X.C931360aEd;
import X.InterfaceC2262671DaY;
import X.InterfaceC2263141DbJ;
import X.InterfaceC561830Lty;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes44.dex */
public final class FireFoxEmptyComponent extends AbsTabComponent implements InterfaceC561830Lty {
    public static final /* synthetic */ Collection j;
    public FrameLayout e;
    public final Map<Integer, InterfaceC2263141DbJ> f = new LinkedHashMap();
    public DmtStatusView g;
    public DmtStatusView.Builder h;
    public int i;

    static {
        ArrayList arrayList = new ArrayList(2);
        j = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FireFoxEmptyComponent";
    }

    @Override // X.InterfaceC561830Lty
    public final int LJJJI() {
        return this.i;
    }

    @Override // X.InterfaceC561830Lty
    public final DmtStatusView.Builder ez() {
        return this.h;
    }

    @Override // X.InterfaceC561830Lty
    public final DmtStatusView getStatusView() {
        return this.g;
    }

    @Override // X.InterfaceC561830Lty
    public final void SS0() {
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        FrameLayout frameLayout2 = this.e;
        if (frameLayout2 != null) {
            C931360aEd.LIZJ(frameLayout2);
        }
    }

    @Override // X.InterfaceC561830Lty
    public final boolean tryRefreshList() {
        AbstractC2262411Da8 abstractC2262411Da8;
        Fragment fragment = this.b;
        if ((fragment instanceof FireFoxAwemeListFragment) && (abstractC2262411Da8 = (AbstractC2262411Da8) fragment) != null) {
            return abstractC2262411Da8.tryRefreshList();
        }
        return false;
    }

    @Override // X.InterfaceC561830Lty
    public final void Wg1() {
        Map<Integer, InterfaceC2263141DbJ> mapLJJJJI;
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            this.g = new DmtStatusView(frameLayout.getContext());
            this.h = DmtStatusView.Builder.createDefaultBuilder(frameLayout.getContext());
            DmtStatusView dmtStatusView = this.g;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            DmtStatusView dmtStatusView2 = this.g;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setBuilder(this.h);
            }
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (mapLJJJJI = interfaceC2262671DaY.LJJJJI(this)) != null) {
            this.f.putAll(mapLJJJJI);
        }
    }

    @Override // X.InterfaceC561830Lty
    public final void Zk() {
        for (Map.Entry entry : ((LinkedHashMap) this.f).entrySet()) {
            if (((InterfaceC2263141DbJ) entry.getValue()).shouldShow()) {
                FrameLayout frameLayout = this.e;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                if (C098S.LIZ(Boolean.valueOf(((InterfaceC2263141DbJ) entry.getValue()).isInited()))) {
                    ((InterfaceC2263141DbJ) entry.getValue()).init();
                }
                DmtStatusView dmtStatusViewLIZ = ((InterfaceC2263141DbJ) entry.getValue()).LIZ();
                if (dmtStatusViewLIZ != null) {
                    FrameLayout frameLayout2 = this.e;
                    if (frameLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
                    }
                    FrameLayout frameLayout3 = this.e;
                    if (frameLayout3 != null) {
                        frameLayout3.addView(dmtStatusViewLIZ);
                    }
                    ((InterfaceC2263141DbJ) entry.getValue()).show();
                }
            }
        }
    }

    @Override // X.InterfaceC561830Lty
    public final void Rb0(int i) {
        this.i = i;
    }

    @Override // X.InterfaceC561830Lty
    public final InterfaceC2263141DbJ Q00(int i) {
        return (InterfaceC2263141DbJ) ((LinkedHashMap) this.f).get(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C10Z4 c10z4;
        if (i == 101) {
            FrameLayout frameLayout = null;
            if ((c039g instanceof C10Z4) && (c10z4 = (C10Z4) c039g) != null) {
                View view = c10z4.LIZ;
                if (view != null) {
                    frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p5);
                }
                this.e = frameLayout;
                if (C1DZZ.LIZ(this)) {
                    Wg1();
                }
            }
        }
    }
}
