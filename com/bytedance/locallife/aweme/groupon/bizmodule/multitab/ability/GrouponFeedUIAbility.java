package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability;

import X.AbstractC982700bZR;
import X.C982690bZQ;
import X.C983430bac;
import X.C983450bae;
import X.C984690bce;
import X.C985080bdH;
import X.C985090bdI;
import X.C985100bdJ;
import X.C997000bwV;
import X.InterfaceC973680bKt;
import X.InterfaceC975880bOR;
import X.InterfaceC983740bb7;
import android.animation.AnimatorSet;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.basic.ui.CustomTabLayout;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.view.DelegateLayoutManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedUIAbility;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.LifemallStaggeredGridLayoutManager;
import com.bytedance.locallife.aweme.groupon.struct.InterruptedReason;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class GrouponFeedUIAbility extends AbstractC982700bZR implements InterfaceC983740bb7 {
    public final CopyOnWriteArrayList<Pair<View, Pair<AnimatorSet, AnimatorSet>>> j;
    public final AppBarLayout k;
    public final CustomTabLayout l;

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onPause() {
        LJJLIIIJILLIZJL();
    }

    @Override // X.InterfaceC983740bb7
    public final void LJJJJIZL() {
        AppBarLayout appBarLayout = this.k;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(false, true);
        }
    }

    @Override // X.InterfaceC983740bb7
    public final void LJJIJL() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GrouponFeedUIAbility_scrollFeedTopNoAnimation_mainHandler");
        transmitHandler.post(new Runnable() { // from class: X.0bbK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView;
                C2Feed c2Feed = this.a.a.LJIILJJIL;
                if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
                    InterfaceC984800bcp interfaceC984800bcp = this.a.a.LJFF;
                    if (interfaceC984800bcp != null) {
                        interfaceC984800bcp.LJJJJJL(false);
                    }
                    recyclerView.scrollToPosition(0);
                    InterfaceC984800bcp interfaceC984800bcp2 = this.a.a.LJFF;
                    if (interfaceC984800bcp2 != null) {
                        interfaceC984800bcp2.LJJIJLIJ(false);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC983740bb7
    public final void LJFF() {
        CardFrameAttr cardFrameAttr;
        int i = 0;
        for (Object obj : this.c) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) obj;
            if ((nearbyC2CardData instanceof NearbyC2CardData) && nearbyC2CardData != null && (cardFrameAttr = nearbyC2CardData.getCardFrameAttr()) != null && cardFrameAttr.getHighLightAttr() != null) {
                LJIILL(i, null);
            }
            i = i2;
        }
    }

    @Override // X.InterfaceC983740bb7
    public final void LJIIJJI() {
        final RecyclerView recyclerView;
        LifemallStaggeredGridLayoutManager lifemallStaggeredGridLayoutManager;
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LifemallStaggeredGridLayoutManager) && (lifemallStaggeredGridLayoutManager = (LifemallStaggeredGridLayoutManager) layoutManager) != null && lifemallStaggeredGridLayoutManager.g == lifemallStaggeredGridLayoutManager.LJIJ()) {
                return;
            }
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bdK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    recyclerView.requestLayout();
                }
            });
        }
    }

    public final void LJJLIIIJILLIZJL() {
        Iterator<Pair<View, Pair<AnimatorSet, AnimatorSet>>> it = this.j.iterator();
        while (it.hasNext()) {
            Pair<View, Pair<AnimatorSet, AnimatorSet>> next = it.next();
            next.getSecond().getFirst().cancel();
            next.getSecond().getSecond().cancel();
            ViewExtensionsKt.LJIIIZ(next.getFirst());
        }
        this.j.clear();
    }

    @Override // X.InterfaceC983740bb7
    public final void Fb(int i) {
        LJIILL(i, null);
    }

    @Override // X.InterfaceC983740bb7
    public final View Re(int i) {
        CustomTabLayout customTabLayout = this.l;
        if (customTabLayout != null) {
            return customTabLayout.LJ(i);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponFeedUIAbility(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new CopyOnWriteArrayList<>();
        C983450bae c983450bae = feedContext.LIZIZ;
        this.k = c983450bae.LJIIJ;
        this.l = c983450bae.LJIIZILJ;
    }

    @Override // X.InterfaceC983740bb7
    public final void LJJJ(boolean z) {
        if (z) {
            C2Feed c2Feed = this.a.LJIILJJIL;
            if (c2Feed != null) {
                c2Feed.f11458t = true;
                c2Feed.u = true;
                SmartRefreshLayout smartRefreshLayout = c2Feed.f;
                if (smartRefreshLayout != null) {
                    smartRefreshLayout.setEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        C2Feed c2Feed2 = this.a.LJIILJJIL;
        if (c2Feed2 == null) {
            return;
        }
        c2Feed2.f11458t = true;
        if (c2Feed2 == null) {
            return;
        }
        c2Feed2.u = false;
        SmartRefreshLayout smartRefreshLayout2 = c2Feed2.f;
        if (smartRefreshLayout2 == null) {
            return;
        }
        smartRefreshLayout2.setEnabled(false);
    }

    @Override // X.InterfaceC983740bb7
    public final void kb(Integer num) {
        RecyclerView recyclerView;
        if (num != null) {
            num.intValue();
            if (num.intValue() == 0) {
                j5(false);
                return;
            }
            if (num.intValue() <= 0) {
                return;
            }
            C984690bce c984690bce = this.a.LIZLLL;
            if (c984690bce != null) {
                c984690bce.bl1(num.intValue());
            }
            LJJLIIIJJIZ(true, false);
            C2Feed c2Feed = this.a.LJIILJJIL;
            if (c2Feed == null || (recyclerView = c2Feed.getRecyclerView()) == null) {
                return;
            }
            recyclerView.smoothScrollBy(0, num.intValue());
        }
    }

    @Override // X.InterfaceC984410bcC
    public final boolean LJIIZILJ(NearbyC2FeedData<NearbyC2CardData> data) {
        NearbyC2FmpManager nearbyC2FmpManager;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.getCardList().isEmpty()) {
            return false;
        }
        if (data.getPullType() == 0 && (nearbyC2FmpManager = this.i) != null) {
            nearbyC2FmpManager.LJIJI(System.currentTimeMillis(), InterruptedReason.FEED_EMPTY);
        }
        if (!data.isLoadMore()) {
            LJJJ(false);
            this.c.clear();
            C2Feed c2Feed = this.a.LJIILJJIL;
            if (c2Feed != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(C985080bdH.a);
                C2Feed.feed$default(c2Feed, arrayList, false, false, false, 0, 30, null);
            }
            return true;
        }
        C2Feed c2Feed2 = this.a.LJIILJJIL;
        if (c2Feed2 != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.c);
            C2Feed.feed$default(c2Feed2, arrayList2, false, false, false, 0, 28, null);
        }
        return true;
    }

    @Override // X.InterfaceC984410bcC
    public final boolean LJJJJJ(NearbyC2FeedData<NearbyC2CardData> data) {
        RecyclerView recyclerView;
        NearbyC2FmpManager nearbyC2FmpManager;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.isError()) {
            return false;
        }
        if (data.getPullType() == 0 && (nearbyC2FmpManager = this.i) != null) {
            nearbyC2FmpManager.LJIJI(System.currentTimeMillis(), InterruptedReason.FEED_REQUEST_FAILED);
        }
        if (this.c.size() <= 0) {
            LJJJ(false);
            this.c.clear();
            C2Feed c2Feed = this.a.LJIILJJIL;
            if (c2Feed != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(C985090bdI.a);
                C2Feed.feed$default(c2Feed, arrayList, false, false, false, 0, 30, null);
            }
            return true;
        }
        C2Feed c2Feed2 = this.a.LJIILJJIL;
        if (c2Feed2 != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.c);
            C2Feed.feed$default(c2Feed2, arrayList2, true, false, false, 0, 28, null);
        }
        C2Feed c2Feed3 = this.a.LJIILJJIL;
        if (c2Feed3 != null && (recyclerView = c2Feed3.getRecyclerView()) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0FTf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络错误", null, null, 0, true, null, false, 220, null);
                }
            });
        }
        return true;
    }

    @Override // X.InterfaceC984410bcC
    public final boolean LJJJLZIJ(NearbyC2FeedData<NearbyC2CardData> data) {
        NearbyC2FmpManager nearbyC2FmpManager;
        Intrinsics.checkNotNullParameter(data, "data");
        if (AccountProxyService.userService().isLogin()) {
            return false;
        }
        if (data.getPullType() == 0 && (nearbyC2FmpManager = this.i) != null) {
            nearbyC2FmpManager.LJIJI(System.currentTimeMillis(), InterruptedReason.FEED_NO_LOGIN);
        }
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null) {
            c2Feed.u = false;
            SmartRefreshLayout smartRefreshLayout = c2Feed.f;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setEnabled(false);
            }
        }
        this.c.clear();
        C2Feed c2Feed2 = this.a.LJIILJJIL;
        if (c2Feed2 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(C985100bdJ.a);
            C2Feed.feed$default(c2Feed2, arrayList, false, false, false, 0, 30, null);
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    @Override // X.InterfaceC983740bb7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j5(final boolean r7) {
        /*
            r6 = this;
            X.0bZQ r0 = r6.a
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r0 = r0.LJIILJJIL
            r5 = 0
            if (r0 == 0) goto L4d
            com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = r0.f
            if (r0 == 0) goto L4d
            X.1Ea4 r1 = r0.getRefreshFooter()
        Lf:
            boolean r0 = r1 instanceof X.C991860boD
            if (r0 == 0) goto L16
            r5 = r1
            X.0boD r5 = (X.C991860boD) r5
        L16:
            X.0bZQ r4 = r6.a
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r3 = r4.LJIILJJIL
            r2 = 0
            r1 = 1
            if (r3 == 0) goto L30
            boolean r0 = r3.r
            if (r0 != r1) goto L30
        L22:
            r3.LJIIIZ()
        L25:
            if (r5 == 0) goto L2f
            X.0bbT r0 = new X.0bbT
            r0.<init>()
            r5.setListenerTask(r0)
        L2f:
            return
        L30:
            if (r5 == 0) goto L39
            boolean r0 = r5.i
            if (r0 != r1) goto L39
            if (r3 == 0) goto L25
            goto L22
        L39:
            X.0bcp r0 = r4.LJFF
            if (r0 == 0) goto L40
            r0.LJJJJJL(r7)
        L40:
            r6.LJJLIIIJJI(r2, r2, r2, r2)
            X.0bZQ r0 = r6.a
            X.0bcp r0 = r0.LJFF
            if (r0 == 0) goto L2f
            r0.LJJIJLIJ(r7)
            return
        L4d:
            r1 = r5
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedUIAbility.j5(boolean):void");
    }

    public final void LJJLIIIJJIZ(boolean z, boolean z2) {
        int totalScrollRange;
        InterfaceC973680bKt interfaceC973680bKt;
        NearbyContainerViewModel nearbyContainerViewModelLJII;
        MutableLiveData<Integer> setAppbarLayoutOffset;
        C983430bac viewModel;
        boolean z3 = !z;
        if (z) {
            AppBarLayout appBarLayout = this.k;
            boolean z4 = false;
            if (appBarLayout != null) {
                totalScrollRange = appBarLayout.getTotalScrollRange();
            } else {
                totalScrollRange = 0;
            }
            float fDip2Px = totalScrollRange - UIUtils.dip2Px(this.a.LIZJ.getFragment().getContext(), 8.0f);
            InterfaceC975880bOR interfaceC975880bORLIZ = C997000bwV.LIZIZ.LIZ(this.a.LIZJ.getLifecycleOwner());
            if (interfaceC975880bORLIZ != null && (viewModel = interfaceC975880bORLIZ.getViewModel()) != null) {
                z4 = viewModel.LIZLLL;
            }
            if (fDip2Px > 0.0f && !z4) {
                C982690bZQ c982690bZQ = this.a;
                if (c982690bZQ != null && (interfaceC973680bKt = c982690bZQ.LIZJ) != null && (nearbyContainerViewModelLJII = interfaceC973680bKt.LJII()) != null && (setAppbarLayoutOffset = nearbyContainerViewModelLJII.getSetAppbarLayoutOffset()) != null) {
                    setAppbarLayoutOffset.setValue(Integer.valueOf((int) (-fDip2Px)));
                    return;
                }
                return;
            }
            AppBarLayout appBarLayout2 = this.k;
            if (appBarLayout2 == null) {
                return;
            }
            appBarLayout2.setExpanded(z3, z2);
            return;
        }
        AppBarLayout appBarLayout3 = this.k;
        if (appBarLayout3 == null) {
            return;
        }
        appBarLayout3.setExpanded(z3, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021 A[PHI: r11
      0x0021: PHI (r11v1 com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr) = 
      (r11v0 com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr)
      (r11v4 com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr)
     binds: [B:8:0x0017, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC983740bb7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r10, com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr r11) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedUIAbility.LJIILL(int, com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr):void");
    }

    @Override // X.InterfaceC983740bb7
    public final void LJJLIIIJ(int i, boolean z, Integer num) {
        if (num != null) {
            num.intValue();
            LJJLIIIJJI(num.intValue(), i, z, true);
        }
    }

    @Override // X.InterfaceC983740bb7
    public final void LJJIJIIJI(boolean z, Integer num, int i, Integer num2) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else if (num2 == null) {
            return;
        } else {
            iIntValue = num2.intValue();
        }
        LJJLIIIJJI(iIntValue, i, z, true);
    }

    public final void LJJLIIIJJI(final int i, final int i2, final boolean z, final boolean z2) {
        if (!this.h.LIZJ) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GrouponFeedUIAbility_scrollFeed_mainHandler");
        transmitHandler.post(new Runnable() { // from class: X.0bbO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView;
                GrouponFeedUIAbility grouponFeedUIAbility = this.a;
                int i3 = i;
                int i4 = i2;
                boolean z3 = z;
                boolean z4 = z2;
                C2Feed c2Feed = grouponFeedUIAbility.a.LJIILJJIL;
                if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
                    grouponFeedUIAbility.LJJLIIIJJIZ(z3, z4);
                    if (i4 > 0) {
                        RecyclerView.LayoutManager layoutManager = null;
                        if (z4) {
                            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                            if (layoutManager2 instanceof DelegateLayoutManager) {
                                layoutManager = layoutManager2;
                            }
                            DelegateLayoutManager delegateLayoutManager = (DelegateLayoutManager) layoutManager;
                            if (delegateLayoutManager != null) {
                                new RecyclerView.State();
                                delegateLayoutManager.LJIJ(recyclerView, i3, i4);
                                return;
                            }
                            return;
                        }
                        RecyclerView.LayoutManager layoutManager3 = recyclerView.getLayoutManager();
                        if (layoutManager3 instanceof DelegateLayoutManager) {
                            layoutManager = layoutManager3;
                        }
                        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                        if (staggeredGridLayoutManager == null) {
                            return;
                        }
                        staggeredGridLayoutManager.scrollToPositionWithOffset(i3, i4);
                        return;
                    }
                    if (z4) {
                        RecyclerView.LayoutManager layoutManager4 = recyclerView.getLayoutManager();
                        if (layoutManager4 == null) {
                            return;
                        }
                        layoutManager4.smoothScrollToPosition(recyclerView, new RecyclerView.State(), i3);
                        return;
                    }
                    recyclerView.scrollToPosition(i3);
                }
            }
        });
    }
}
