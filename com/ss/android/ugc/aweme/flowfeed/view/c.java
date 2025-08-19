package com.ss.android.ugc.aweme.flowfeed.view;

import X.AbstractC1074370dxI;
import X.C0LOC;
import X.C0MF9;
import X.C0Y1C;
import X.C0Y1L;
import X.C0YVD;
import X.C0YVO;
import X.C1074340dxF;
import X.C819590Vyk;
import X.C868340XvB;
import X.InterfaceC1017880cUB;
import X.InterfaceC1512505pI;
import X.InterfaceC2239708jI;
import X.InterfaceC869940Xxl;
import X.InterfaceC887930Ylg;
import X.ViewOnAttachStateChangeListenerC868360XvD;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.flowfeed.ui.h;
import com.ss.android.ugc.aweme.flowfeed.utils.k;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;

/* loaded from: classes15.dex */
public abstract class c<T extends C0YVO, D extends BaseFlowFeed> implements InterfaceC2239708jI, InterfaceC1512505pI, h, InterfaceC869940Xxl<RecyclerView.ViewHolder>, SwipeRefreshLayout.OnRefreshListener {
    public InterfaceC1017880cUB a;
    public NestedScrollingRecyclerView b;
    public DmtStatusView c;
    public T d;
    public WrapLinearLayoutManager e;
    public C0YVO f;
    public AbsFragment g;
    public C1074340dxF h;
    public boolean i;

    public void LJ(String str) {
    }

    @Override // X.InterfaceC869940Xxl
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
    }

    public abstract void LJII();

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final void onItemDiggSuccess(Pair<String, Integer> pair) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final Context getContext() {
        AbsFragment absFragment = this.g;
        if (absFragment != null) {
            return absFragment.getActivity();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final boolean isViewValid() {
        AbsFragment absFragment = this.g;
        if (absFragment != null && absFragment.isViewValid()) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        T t2 = this.d;
        if (t2 == null || CollectionUtils.isEmpty(t2.C)) {
            return false;
        }
        for (ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD : t2.C) {
            if ((viewOnAttachStateChangeListenerC868360XvD instanceof C868340XvB) && ((C868340XvB) viewOnAttachStateChangeListenerC868360XvD).isPlaying()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        if (!isViewValid()) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
        } else {
            LJII();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final void setPresenter(C1074340dxF c1074340dxF) {
        this.h = c1074340dxF;
    }

    public void LIZJ(String str) {
        int iLLLZI = this.d.LLLZI(str);
        if (iLLLZI >= 0) {
            this.d.LLZILL(iLLLZI);
        }
    }

    public void LJIIJ(int i) {
        T t2;
        if (!isViewValid()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (t2 = this.d) != null) {
                    t2.LLLLLLLLLL();
                    return;
                }
                return;
            }
            T t3 = this.d;
            if (t3 != null) {
                t3.showLoadMoreLoading();
                return;
            }
            return;
        }
        T t4 = this.d;
        if (t4 != null) {
            t4.LLLLLLLZIL(this.b, true);
        }
    }

    public final void LIZ(String str) {
        Aweme awemeById;
        T t2 = this.d;
        int iLLLZI = t2.LLLZI(str);
        if (iLLLZI >= 0 && (awemeById = AwemeService.LJIJI().getAwemeById(str)) != null) {
            t2.LLLZIL(iLLLZI).getAweme().setUserDigg(awemeById.getUserDigg());
            t2.LLLZIL(iLLLZI).getAweme().setStatistics(awemeById.getStatistics());
            Object objFindViewHolderForAdapterPosition = t2.I.findViewHolderForAdapterPosition(iLLLZI);
            if (objFindViewHolderForAdapterPosition instanceof InterfaceC887930Ylg) {
                ((InterfaceC887930Ylg) objFindViewHolderForAdapterPosition).l0();
                return;
            }
            if (objFindViewHolderForAdapterPosition != null) {
                return;
            }
            int i = t2.S;
            if (i == -1) {
                if (t2.T == -1) {
                    t2.S = iLLLZI;
                    t2.T = iLLLZI;
                    return;
                }
            } else if (iLLLZI < i) {
                t2.S = iLLLZI;
                return;
            }
            if (iLLLZI <= t2.T) {
                return;
            }
            t2.T = iLLLZI;
        }
    }

    public void LJIIJJI(int i) {
        DmtStatusView dmtStatusView;
        DmtStatusView dmtStatusView2;
        if (!isViewValid()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4 && (dmtStatusView2 = this.c) != null) {
                        dmtStatusView2.reset();
                        this.c.setVisibility(8);
                        return;
                    }
                    return;
                }
                T t2 = this.d;
                if (t2 != null) {
                    t2.setData(null);
                }
                DmtStatusView dmtStatusView3 = this.c;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.setVisibility(8);
                }
                T t3 = this.d;
                if (t3 == null) {
                    return;
                }
                t3.LLLLLLLLLL();
                return;
            }
            if (this.d == null || (dmtStatusView = this.c) == null) {
                return;
            }
            dmtStatusView.setVisibility(0);
            this.c.showLoading();
            return;
        }
        DmtStatusView dmtStatusView4 = this.c;
        if (dmtStatusView4 != null) {
            dmtStatusView4.setVisibility(0);
            this.b.setVisibility(4);
            this.c.showError();
        }
        T t4 = this.d;
        if (t4 == null) {
            return;
        }
        t4.LLLLLLLLLL();
    }

    public final void LJIIIZ(Aweme aweme, boolean z) {
        int i;
        RecyclerView.ViewHolder viewHolderLLLZL;
        Rect rectLIZ;
        T t2 = this.d;
        if (z) {
            if (aweme != null && (viewHolderLLLZL = t2.LLLZL(aweme)) != null && (rectLIZ = C0MF9.LIZ(viewHolderLLLZL)) != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(t2.I, iArr);
                i = rectLIZ.top - iArr[1];
            } else {
                i = 0;
            }
            t2.U = i;
        } else {
            i = -t2.U;
            t2.U = 0;
        }
        RecyclerView recyclerView = t2.I;
        if (recyclerView != null) {
            recyclerView.smoothScrollBy(0, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
    public final void oZ(Exception exc, Aweme aweme) {
        int iLJIIJJI;
        int i;
        if (!isViewValid()) {
            return;
        }
        T t2 = this.d;
        T t3 = this.h.mModel;
        if (t3 == 0) {
            iLJIIJJI = 0;
        } else {
            iLJIIJJI = ((AbstractC1074370dxI) t3).LJIIJJI();
        }
        Object objLLLZL = t2.LLLZL(aweme);
        if (objLLLZL instanceof InterfaceC887930Ylg) {
            ((InterfaceC887930Ylg) objLLLZL).y(aweme);
        }
        Context context = t2.H.getContext();
        if (iLJIIJJI == 1) {
            i = R.string.__res_0x7f112497;
        } else {
            i = R.string.__res_0x7f11b4dc;
        }
        C819590Vyk.LJFF(context, exc, i);
    }

    public final void LIZIZ(String str, String str2) {
        Aweme aweme;
        T t2 = this.d;
        int iLLLZI = t2.LLLZI(str);
        if (iLLLZI >= 0) {
            BaseFlowFeed baseFlowFeedLLLZIL = t2.LLLZIL(iLLLZI);
            if (baseFlowFeedLLLZIL != null && (aweme = baseFlowFeedLLLZIL.getAweme()) != null) {
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null && statistics.getCommentCount() > 0) {
                    statistics.setCommentCount(statistics.getCommentCount() - 1);
                }
                aweme.setStatistics(statistics);
            }
            int iLIZJ = k.LIZJ(t2.LLLZIL(iLLLZI), str2);
            Object objFindViewHolderForAdapterPosition = t2.I.findViewHolderForAdapterPosition(iLLLZI);
            if (iLIZJ >= 0 && (objFindViewHolderForAdapterPosition instanceof InterfaceC887930Ylg)) {
                InterfaceC887930Ylg interfaceC887930Ylg = (InterfaceC887930Ylg) objFindViewHolderForAdapterPosition;
                interfaceC887930Ylg.Q(iLIZJ);
                interfaceC887930Ylg.N0();
            }
        }
    }

    public final void LJIIIIZZ(String str, Aweme aweme) {
        T t2 = this.d;
        if (aweme != null) {
            if (TextUtils.equals(str, t2.K)) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) t2.I.getLayoutManager();
                for (T t3 : t2.mItems) {
                    if (t3.getAweme() != null && t3.getFeedType() == 65280 && TextUtils.equals(t3.getAweme().getAid(), aweme.getAid())) {
                        linearLayoutManager.scrollToPositionWithOffset(t2.mItems.indexOf(t3), 0);
                        return;
                    }
                }
                return;
            }
            return;
        }
        t2.getClass();
    }

    public final void LIZLLL(int i, String str, Boolean bool, String str2) {
        T t2 = this.d;
        int iLLLZI = t2.LLLZI(str);
        if (iLLLZI >= 0) {
            int iLIZLLL = k.LIZLLL(t2.LLLZIL(iLLLZI), str2, bool, i);
            Object objFindViewHolderForAdapterPosition = t2.I.findViewHolderForAdapterPosition(iLLLZI);
            if (iLIZLLL >= 0 && (objFindViewHolderForAdapterPosition instanceof InterfaceC887930Ylg)) {
                ((InterfaceC887930Ylg) objFindViewHolderForAdapterPosition).LLLZ(iLIZLLL, bool);
            }
        }
    }

    public final void LJIIL(long j, Aweme aweme, String str, boolean z) {
        int i;
        T t2 = this.d;
        if (!TextUtils.equals(str, t2.K)) {
            IPlayerManager iPlayerManagerLIZ = C0Y1L.LIZIZ().LIZ();
            C0Y1L.LIZIZ().LIZLLL(null);
            if (iPlayerManagerLIZ != null) {
                iPlayerManagerLIZ.release();
            }
            int i2 = C0YVD.LIZJ;
            C0LOC.LIZ.LIZIZ(iPlayerManagerLIZ);
            return;
        }
        if (aweme == null) {
            return;
        }
        String strLIZ = p.LIZ(t2.H.getIdentifier(), aweme.getAid());
        q qVar = q.a.LIZ;
        p pVarLIZJ = qVar.LIZJ(strLIZ);
        if (pVarLIZJ == null) {
            pVarLIZJ = new p(aweme, new C0Y1C(1), strLIZ);
        }
        pVarLIZJ.LJI = C0Y1L.LIZIZ().LIZ();
        C0Y1L.LIZIZ().LIZLLL(null);
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        pVarLIZJ.LIZIZ = i;
        pVarLIZJ.LIZLLL = j;
        qVar.LIZLLL(pVarLIZJ, strLIZ);
    }
}
