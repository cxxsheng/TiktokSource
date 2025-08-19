package com.ss.android.ugc.aweme.profile.tab3.core.common;

import X.C039G;
import X.C098S;
import X.C0LQB;
import X.C0LQD;
import X.C0LQE;
import X.C0O4K;
import X.C19288310Ri;
import X.C19291410Sn;
import X.C1DZN;
import X.C2263011Db6;
import X.C2263291DbY;
import X.C712250Rq0;
import X.InterfaceC1017920cUF;
import X.InterfaceC1334200kiN;
import X.InterfaceC2262541DaL;
import X.InterfaceC2262671DaY;
import X.InterfaceC2262731Dae;
import X.InterfaceC2262881Dat;
import X.InterfaceC2263061DbB;
import X.InterfaceC2263181DbN;
import X.InterfaceC2263211DbQ;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonActionComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class FireFoxCommonActionComponent extends AbsTabComponent implements InterfaceC2262881Dat {
    public static final /* synthetic */ Collection j;
    public boolean h;
    public final List<InterfaceC2263061DbB> e = new ArrayList();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 480));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 481));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(516));

    static {
        ArrayList arrayList = new ArrayList(4);
        j = arrayList;
        arrayList.add(new C0O4K(101, 100, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(104, 0, TabPageState.CLEAR_DATA, false, "onClearData"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FireFoxCommonActionComponent";
    }

    public final boolean LJIIIZ() {
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            return interfaceC2262731DaeLJJJJ.isMyProfile();
        }
        return false;
    }

    public final boolean hasMore() {
        Boolean boolValueOf;
        InterfaceC2263181DbN interfaceC2263181DbN = (InterfaceC2263181DbN) LIZJ(InterfaceC2263181DbN.class);
        if (interfaceC2263181DbN != null) {
            boolValueOf = Boolean.valueOf(interfaceC2263181DbN.hasMore());
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    public final boolean isViewValid() {
        Boolean boolValueOf;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            boolValueOf = Boolean.valueOf(interfaceC2262731DaeLJJJJ.isViewValid());
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    public final C2263011Db6 xj() {
        C1DZN c1dznJq;
        InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
        if (interfaceC2263211DbQ != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null) {
            return c1dznJq.xj();
        }
        return null;
    }

    @Override // X.InterfaceC2262881Dat
    public final void LJIILLIIL() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        C2263011Db6 c2263011Db6Xj = xj();
        Boolean boolValueOf3 = null;
        if (c2263011Db6Xj != null) {
            boolValueOf = Boolean.valueOf(c2263011Db6Xj.LJFF);
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            C2263011Db6 c2263011Db6Xj2 = xj();
            if (c2263011Db6Xj2 != null) {
                boolValueOf2 = Boolean.valueOf(c2263011Db6Xj2.LJ);
            } else {
                boolValueOf2 = null;
            }
            if (!C098S.LIZIZ(boolValueOf2)) {
                C2263011Db6 c2263011Db6Xj3 = xj();
                if (c2263011Db6Xj3 != null) {
                    boolValueOf3 = Boolean.valueOf(c2263011Db6Xj3.LJI);
                }
                if (!C098S.LIZIZ(boolValueOf3)) {
                    refreshData();
                    return;
                }
                return;
            }
        }
        InterfaceC2263181DbN interfaceC2263181DbN = (InterfaceC2263181DbN) LIZJ(InterfaceC2263181DbN.class);
        if (interfaceC2263181DbN == null) {
            return;
        }
        interfaceC2263181DbN.showLoadEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1DaQ] */
    public final void loadMore() {
        Boolean boolValueOf;
        InterfaceC2263181DbN interfaceC2263181DbN = (InterfaceC2263181DbN) LIZJ(InterfaceC2263181DbN.class);
        if (interfaceC2263181DbN != null) {
            boolValueOf = Boolean.valueOf(interfaceC2263181DbN.isLoading());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null) {
            interfaceC2262671DaY.LJJJJZI();
        }
        InterfaceC2263181DbN interfaceC2263181DbN2 = (InterfaceC2263181DbN) LIZJ(InterfaceC2263181DbN.class);
        if (interfaceC2263181DbN2 != null) {
            interfaceC2263181DbN2.showLoadMoreLoading();
        }
        C0LQE c0lqe = (C0LQE) LIZJ(C0LQE.class);
        if (c0lqe != 0) {
            c0lqe.sc1(new C0LQB() { // from class: X.1DaQ
                @Override // X.C0LQB
                public final void LIZ(Exception exc) {
                    this.LIZ.LJIIJ(exc);
                }

                @Override // X.C0LQB
                public final void LIZIZ(Exception exc) {
                    Boolean boolValueOf2;
                    FireFoxCommonActionComponent fireFoxCommonActionComponent = this.LIZ;
                    if (fireFoxCommonActionComponent.isViewValid()) {
                        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) fireFoxCommonActionComponent.LIZJ(InterfaceC2262541DaL.class);
                        if (interfaceC2262541DaL != null) {
                            boolValueOf2 = Boolean.valueOf(interfaceC2262541DaL.hY());
                        } else {
                            boolValueOf2 = null;
                        }
                        if (C098S.LIZIZ(boolValueOf2)) {
                            fireFoxCommonActionComponent.xj();
                        }
                        InterfaceC2263181DbN interfaceC2263181DbN3 = (InterfaceC2263181DbN) fireFoxCommonActionComponent.LIZJ(InterfaceC2263181DbN.class);
                        if (interfaceC2263181DbN3 != null) {
                            interfaceC2263181DbN3.showLoadMoreError(exc);
                        }
                        Iterator it = ((ArrayList) fireFoxCommonActionComponent.e).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC2263061DbB) it.next()).LIZIZ(exc);
                        }
                    }
                }

                @Override // X.C0LQB
                public final void onLoadMoreResult(List<? extends Aweme> list) {
                    Boolean boolValueOf2;
                    FireFoxCommonActionComponent fireFoxCommonActionComponent = this.LIZ;
                    fireFoxCommonActionComponent.getClass();
                    if (list != null) {
                        boolValueOf2 = Boolean.valueOf(!list.isEmpty());
                    } else {
                        boolValueOf2 = null;
                    }
                    if (C098S.LIZIZ(boolValueOf2)) {
                        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) fireFoxCommonActionComponent.LIZJ(InterfaceC2262541DaL.class);
                        if (interfaceC2262541DaL != null) {
                            interfaceC2262541DaL.Tp0(list);
                        }
                    } else if (fireFoxCommonActionComponent.hasMore()) {
                        fireFoxCommonActionComponent.loadMore();
                    }
                    fireFoxCommonActionComponent.handleHasMore(fireFoxCommonActionComponent.hasMore());
                    Iterator it = ((ArrayList) fireFoxCommonActionComponent.e).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC2263061DbB) it.next()).onLoadMoreResult(list);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Dar] */
    @Override // X.InterfaceC2262881Dat
    public final void refreshData() {
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        String strLIZJ;
        C2263291DbY c2263291DbY;
        C2263291DbY c2263291DbY2;
        RecyclerView recyclerViewLJIJI;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null && (strLIZJ = interfaceC2262731DaeLJJJJ.LIZJ()) != null && strLIZJ.length() != 0) {
            InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
            if (interfaceC2262671DaY2 != null) {
                interfaceC2262671DaY2.showLoading();
            }
            if (!NetworkStateManager.getInstance().LIZ()) {
                PandaLog.LIZLLL("FireFoxAwemeListFrag", "refreshData() Fav Tab show net error toast.");
                if (!ProfileNetworkErrorUIOptExp.LIZ()) {
                    DmtToast.makeNegativeToast(LIZLLL(), R.string.network_unavailable).show();
                }
                InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
                if (interfaceC2262541DaL != null && (recyclerViewLJIJI = interfaceC2262541DaL.LJIJI()) != null) {
                    TimonTransmit.android_view_View_post(recyclerViewLJIJI, new Runnable() { // from class: X.1DbT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJIIJ(new RuntimeException("network is not available"));
                        }
                    });
                }
                C2263011Db6 c2263011Db6Xj = xj();
                if (c2263011Db6Xj != null && (c2263291DbY2 = c2263011Db6Xj.LJII) != null) {
                    c2263291DbY2.LIZJ = true;
                    return;
                }
                return;
            }
            C2263011Db6 c2263011Db6Xj2 = xj();
            if (c2263011Db6Xj2 != null && (c2263291DbY = c2263011Db6Xj2.LJII) != null) {
                c2263291DbY.LIZJ = false;
            }
            C0LQE c0lqe = (C0LQE) LIZJ(C0LQE.class);
            if (c0lqe != 0) {
                c0lqe.fg1(new C0LQD() { // from class: X.1Dar
                    @Override // X.C0LQD
                    public final void LIZ(Exception exc) {
                        this.LIZ.LJIIJ(exc);
                    }

                    @Override // X.C0LQD
                    public final void LIZIZ(List result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (result.isEmpty()) {
                            FireFoxCommonActionComponent fireFoxCommonActionComponent = this.LIZ;
                            fireFoxCommonActionComponent.onRefreshResult(result, fireFoxCommonActionComponent.hasMore());
                            if (!this.LIZ.hasMore()) {
                                FireFoxCommonActionComponent fireFoxCommonActionComponent2 = this.LIZ;
                                fireFoxCommonActionComponent2.getClass();
                                InterfaceC2263181DbN interfaceC2263181DbN = (InterfaceC2263181DbN) fireFoxCommonActionComponent2.LIZJ(InterfaceC2263181DbN.class);
                                if (interfaceC2263181DbN != null) {
                                    interfaceC2263181DbN.showLoadEmpty();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        FireFoxCommonActionComponent fireFoxCommonActionComponent3 = this.LIZ;
                        fireFoxCommonActionComponent3.onRefreshResult(result, fireFoxCommonActionComponent3.hasMore());
                        InterfaceC561830Lty interfaceC561830Lty = (InterfaceC561830Lty) this.LIZ.LIZJ(InterfaceC561830Lty.class);
                        if (interfaceC561830Lty == null) {
                            return;
                        }
                        interfaceC561830Lty.SS0();
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC2262881Dat
    public final void Ci1(InterfaceC2263061DbB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.e).add(listener);
    }

    @Override // X.InterfaceC2262881Dat
    public final void LJIJJ(Aweme aweme) {
        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL != null) {
            interfaceC2262541DaL.LJIJJ(aweme);
        }
    }

    @Override // X.InterfaceC2262881Dat
    public final void Df1(int i) {
        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL != null) {
            interfaceC2262541DaL.jR((InterfaceC1017920cUF) this.g.getValue(), i);
        }
    }

    public final void LJIIJ(Exception exc) {
        InterfaceC2263181DbN interfaceC2263181DbN = (InterfaceC2263181DbN) LIZJ(InterfaceC2263181DbN.class);
        if (interfaceC2263181DbN != null) {
            interfaceC2263181DbN.showLoadError(exc);
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC2263061DbB) it.next()).LIZ(exc);
        }
    }

    @Override // X.InterfaceC2262881Dat
    public final void onItemDeleted(int i) {
        InterfaceC2262541DaL interfaceC2262541DaL;
        Boolean boolValueOf;
        if (isViewValid() && (interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class)) != null && interfaceC2262541DaL.onItemDeleted(i)) {
            InterfaceC2262541DaL interfaceC2262541DaL2 = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
            if (interfaceC2262541DaL2 != null) {
                boolValueOf = Boolean.valueOf(interfaceC2262541DaL2.Mt());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                xj();
                InterfaceC2263181DbN interfaceC2263181DbN = (InterfaceC2263181DbN) LIZJ(InterfaceC2263181DbN.class);
                if (interfaceC2263181DbN != null) {
                    interfaceC2263181DbN.showLoadEmpty();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleHasMore(boolean r8) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonActionComponent.handleHasMore(boolean):void");
    }

    @Override // X.InterfaceC2262881Dat
    public final void onItemInserted(List<Aweme> list, int i) {
        if (!isViewValid() || CollectionUtils.isEmpty(list)) {
            return;
        }
        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL != null) {
            interfaceC2262541DaL.onItemInserted(list, 0);
        }
        xj();
    }

    public final void onRefreshResult(List<Aweme> list, boolean z) {
        Boolean boolValueOf;
        InterfaceC2262541DaL interfaceC2262541DaL;
        if (list != null) {
            boolValueOf = Boolean.valueOf(!list.isEmpty());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            InterfaceC2262541DaL interfaceC2262541DaL2 = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
            if (interfaceC2262541DaL2 != null) {
                interfaceC2262541DaL2.DW0(list, z);
            }
        } else if (hasMore()) {
            loadMore();
        }
        handleHasMore(hasMore());
        if (C712250Rq0.LIZLLL(LIZLLL()) && (interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class)) != null) {
            interfaceC2262541DaL.LJJJJJL(true);
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC2263061DbB) it.next()).onRefreshResult(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL != null) {
            interfaceC2262541DaL.IB0((InterfaceC1334200kiN) this.f.getValue());
        }
        InterfaceC2262541DaL interfaceC2262541DaL2 = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL2 != null) {
            interfaceC2262541DaL2.Wk((InterfaceC1017920cUF) this.g.getValue());
        }
    }

    @Override // X.InterfaceC2262881Dat
    public final void LLFF(int i, int i2, int i3, int i4) {
        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL != null) {
            interfaceC2262541DaL.k50();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        int iLJJJ;
        C19291410Sn c19291410SnLIZLLL;
        C2263291DbY c2263291DbY;
        Boolean boolValueOf = null;
        if (i == 101) {
            if (!LJIIIZ()) {
                C2263011Db6 c2263011Db6Xj = xj();
                if (c2263011Db6Xj != null) {
                    boolValueOf = Boolean.valueOf(c2263011Db6Xj.LIZLLL);
                }
                if (!C098S.LIZIZ(boolValueOf)) {
                    return;
                }
            }
            refreshData();
            return;
        }
        if (i == 102) {
            ((ArrayList) this.e).clear();
            return;
        }
        if (i == 103) {
            InterfaceC2262671DaY interfaceC2262671DaY = this.d;
            if (interfaceC2262671DaY != null) {
                interfaceC2262671DaY.onDestroy();
            }
            this.d = null;
            return;
        }
        if (i == 104) {
            C2263011Db6 c2263011Db6Xj2 = xj();
            if (c2263011Db6Xj2 != null && (c2263291DbY = c2263011Db6Xj2.LJII) != null) {
                c2263291DbY.LIZJ = true;
            }
            InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
            if (interfaceC2262671DaY2 != null) {
                iLJJJ = interfaceC2262671DaY2.LJJJ();
            } else {
                iLJJJ = 0;
            }
            if (!LJIIIZ() && (c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.b)) != null) {
                c19291410SnLIZLLL.y4(iLJJJ, false);
            }
            InterfaceC2262671DaY interfaceC2262671DaY3 = this.d;
            if (interfaceC2262671DaY3 != null) {
                interfaceC2262671DaY3.clearData();
            }
            ((ArrayList) this.e).clear();
        }
    }
}
