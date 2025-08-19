package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay;

import X.C0YR8;
import X.C0Z2H;
import X.C1189990gxm;
import X.C1190490gya;
import X.C866203Jx;
import X.C880740Ya5;
import X.C881040YaZ;
import X.C881260Yav;
import X.InterfaceC880830YaE;
import X.InterfaceC884120YfX;
import X.InterfaceC887870Yla;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchTabModuleFragment;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextPageState;
import java.util.List;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DeconstructAutoPlayerManager extends C880740Ya5 {

    /* renamed from: t, reason: collision with root package name */
    public C1189990gxm f9516t;
    public C1190490gya u;

    @Override // X.C880740Ya5
    public final void LJFF() {
    }

    @Override // X.C880740Ya5
    public final void LJI() {
        C1189990gxm c1189990gxm;
        MutableLiveData<VisualTextPageState> mutableLiveData;
        Fragment fragment = this.b;
        if (fragment != null && (c1189990gxm = this.f9516t) != null && (mutableLiveData = c1189990gxm.e) != null) {
            mutableLiveData.observe(fragment, new C866203Jx(new ALambdaS905S0100000_21(this, 89)));
        }
    }

    @Override // X.C880740Ya5
    public final void LJII() {
        FragmentActivity activity;
        Fragment fragment = this.b;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            this.f9516t = C881040YaZ.LIZ(activity);
            this.u = C881260Yav.LIZ(activity);
        }
    }

    @Override // X.C880740Ya5
    public final boolean LJIIJ() {
        VisualSearchTabModuleFragment visualSearchTabModuleFragment;
        Fragment fragment = this.b;
        Integer numValueOf = null;
        if (fragment instanceof VisualSearchTabModuleFragment) {
            visualSearchTabModuleFragment = (VisualSearchTabModuleFragment) fragment;
        } else {
            visualSearchTabModuleFragment = null;
        }
        if (visualSearchTabModuleFragment != null) {
            C1190490gya c1190490gya = this.u;
            if (c1190490gya != null) {
                SearchData searchData = visualSearchTabModuleFragment.H;
                if (searchData != null) {
                    numValueOf = Integer.valueOf(searchData.getPosition());
                }
                if (!Intrinsics.areEqual(c1190490gya.b.getValue(), numValueOf)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // X.C880740Ya5
    public final void LJIILIIL(boolean z) {
        List<Object> listLIZIZ = this.f2608m.LIZIZ();
        int size = listLIZIZ.size();
        for (int i = 0; i < size; i++) {
            Object obj = listLIZIZ.get(i);
            if (obj instanceof InterfaceC880830YaE) {
                ((InterfaceC880830YaE) obj).LLLII(z);
            }
        }
    }

    @Override // X.C880740Ya5
    public final Boolean LJIIIZ(Fragment fragment) {
        FragmentActivity activity;
        boolean z = true;
        if (fragment != null && fragment.getUserVisibleHint() && (activity = fragment.getActivity()) != null) {
            if (C881040YaZ.LIZ(activity).e.getValue() != VisualTextPageState.RESULT) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }

    public DeconstructAutoPlayerManager(C0Z2H c0z2h, Fragment fragment, View view, RecyclerViewAbstract recyclerViewAbstract, InterfaceC884120YfX interfaceC884120YfX, TabFeedModel tabFeedModel, InterfaceC887870Yla<Object> interfaceC887870Yla, C0YR8 c0yr8) {
        super(c0z2h, fragment, view, recyclerViewAbstract, interfaceC884120YfX, tabFeedModel, interfaceC887870Yla, c0yr8);
    }
}
