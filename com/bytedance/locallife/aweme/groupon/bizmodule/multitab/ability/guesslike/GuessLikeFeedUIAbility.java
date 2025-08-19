package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.guesslike;

import X.AbstractC982660bZN;
import X.C982670bZO;
import X.C983430bac;
import X.C983450bae;
import X.C984690bce;
import X.C987080bgV;
import X.C997000bwV;
import X.InterfaceC973680bKt;
import X.InterfaceC975880bOR;
import X.InterfaceC982810bZc;
import X.InterfaceC983740bb7;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.locallife.aweme.groupon.basic.ui.CustomTabLayout;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.view.DelegateLayoutManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.guesslike.GuessLikeFeedUIAbility;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.LifemallStaggeredGridLayoutManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS136S0110000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class GuessLikeFeedUIAbility extends AbstractC982660bZN implements InterfaceC983740bb7 {
    public final AppBarLayout h;
    public final CustomTabLayout i;

    @Override // X.InterfaceC984410bcC
    public final boolean LJIIZILJ(NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return false;
    }

    @Override // X.InterfaceC983740bb7
    public final void LJJJ(boolean z) {
    }

    @Override // X.InterfaceC984410bcC
    public final boolean LJJJJJ(NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return false;
    }

    @Override // X.InterfaceC984410bcC
    public final boolean LJJJLZIJ(NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return false;
    }

    @Override // X.InterfaceC983740bb7
    public final void LJFF() {
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null) {
            interfaceC982810bZc.LJFF();
        }
    }

    @Override // X.InterfaceC983740bb7
    public final void LJJJJIZL() {
        AppBarLayout appBarLayout = this.h;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(false, true);
        }
    }

    @Override // X.InterfaceC983740bb7
    public final void LJJIJL() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GuessLikeFeedUIAbility_scrollFeedTopNoAnimation_mainHandler");
        transmitHandler.post(new Runnable() { // from class: X.0bbI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GuessLikeRecyclerView recyclerView;
                InterfaceC982810bZc interfaceC982810bZc = this.a.a.LJIIL;
                if (interfaceC982810bZc != null && (recyclerView = interfaceC982810bZc.getRecyclerView()) != null) {
                    InterfaceC984800bcp interfaceC984800bcp = this.a.a.LJ;
                    if (interfaceC984800bcp != null) {
                        interfaceC984800bcp.LJJJJJL(false);
                    }
                    recyclerView.scrollToPosition(0);
                    InterfaceC984800bcp interfaceC984800bcp2 = this.a.a.LJ;
                    if (interfaceC984800bcp2 != null) {
                        interfaceC984800bcp2.LJJIJLIJ(false);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC983740bb7
    public final void LJIIJJI() {
        final GuessLikeRecyclerView recyclerView;
        LifemallStaggeredGridLayoutManager lifemallStaggeredGridLayoutManager;
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null && (recyclerView = interfaceC982810bZc.getRecyclerView()) != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LifemallStaggeredGridLayoutManager) && (lifemallStaggeredGridLayoutManager = (LifemallStaggeredGridLayoutManager) layoutManager) != null && lifemallStaggeredGridLayoutManager.g == lifemallStaggeredGridLayoutManager.LJIJ()) {
                return;
            }
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bbJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    recyclerView.requestLayout();
                }
            });
        }
    }

    @Override // X.InterfaceC983740bb7
    public final void Fb(int i) {
        LJIILL(i, null);
    }

    @Override // X.InterfaceC983740bb7
    public final View Re(int i) {
        CustomTabLayout customTabLayout = this.i;
        if (customTabLayout != null) {
            return customTabLayout.LJ(i);
        }
        return null;
    }

    @Override // X.InterfaceC983740bb7
    public final void j5(boolean z) {
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null) {
            interfaceC982810bZc.LJIIIIZZ(new ALambdaS136S0110000_23(this, z, 0));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeFeedUIAbility(C982670bZO feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        C983450bae c983450bae = feedContext.LIZ;
        this.h = c983450bae.LJIIJ;
        this.i = c983450bae.LJIIZILJ;
    }

    @Override // X.InterfaceC983740bb7
    public final void kb(Integer num) {
        GuessLikeRecyclerView recyclerView;
        if (num != null) {
            num.intValue();
            if (num.intValue() == 0) {
                j5(false);
                return;
            }
            if (num.intValue() <= 0) {
                return;
            }
            C984690bce c984690bce = this.a.LIZJ;
            if (c984690bce != null) {
                c984690bce.bl1(num.intValue());
            }
            LJ(true, false);
            InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
            if (interfaceC982810bZc == null || (recyclerView = interfaceC982810bZc.getRecyclerView()) == null) {
                return;
            }
            recyclerView.smoothScrollBy(0, num.intValue());
        }
    }

    @Override // X.InterfaceC983740bb7
    public final void LJIILL(int i, CardFrameAttr cardFrameAttr) {
        C987080bgV highLightAttr;
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        if (interfaceC982810bZc != null) {
            if (cardFrameAttr != null) {
                highLightAttr = cardFrameAttr.getHighLightAttr();
            } else {
                highLightAttr = null;
            }
            interfaceC982810bZc.LJIILIIL(i, highLightAttr);
        }
    }

    public final void LJ(boolean z, boolean z2) {
        int totalScrollRange;
        InterfaceC973680bKt interfaceC973680bKt;
        NearbyContainerViewModel nearbyContainerViewModelLJII;
        MutableLiveData<Integer> setAppbarLayoutOffset;
        C983430bac viewModel;
        boolean z3 = !z;
        if (z) {
            AppBarLayout appBarLayout = this.h;
            boolean z4 = false;
            if (appBarLayout != null) {
                totalScrollRange = appBarLayout.getTotalScrollRange();
            } else {
                totalScrollRange = 0;
            }
            float fDip2Px = totalScrollRange - UIUtils.dip2Px(this.a.LIZIZ.getFragment().getContext(), 8.0f);
            InterfaceC975880bOR interfaceC975880bORLIZ = C997000bwV.LIZIZ.LIZ(this.a.LIZIZ.getLifecycleOwner());
            if (interfaceC975880bORLIZ != null && (viewModel = interfaceC975880bORLIZ.getViewModel()) != null) {
                z4 = viewModel.LIZLLL;
            }
            if (fDip2Px > 0.0f && !z4) {
                C982670bZO c982670bZO = this.a;
                if (c982670bZO != null && (interfaceC973680bKt = c982670bZO.LIZIZ) != null && (nearbyContainerViewModelLJII = interfaceC973680bKt.LJII()) != null && (setAppbarLayoutOffset = nearbyContainerViewModelLJII.getSetAppbarLayoutOffset()) != null) {
                    setAppbarLayoutOffset.setValue(Integer.valueOf((int) (-fDip2Px)));
                    return;
                }
                return;
            }
            AppBarLayout appBarLayout2 = this.h;
            if (appBarLayout2 == null) {
                return;
            }
            appBarLayout2.setExpanded(z3, z2);
            return;
        }
        AppBarLayout appBarLayout3 = this.h;
        if (appBarLayout3 == null) {
            return;
        }
        appBarLayout3.setExpanded(z3, z2);
    }

    @Override // X.InterfaceC983740bb7
    public final void LJJLIIIJ(int i, boolean z, Integer num) {
        if (num != null) {
            num.intValue();
            LIZIZ(num.intValue(), i, z, true);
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
        LIZIZ(iIntValue, i, z, true);
    }

    public final void LIZIZ(final int i, final int i2, final boolean z, final boolean z2) {
        Integer value = this.f.LJFF.getValue();
        int i3 = this.f.LIZ;
        if (value != null && value.intValue() == i3) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "GuessLikeFeedUIAbility_scrollFeed_mainHandler");
            transmitHandler.post(new Runnable() { // from class: X.0bbL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GuessLikeRecyclerView recyclerView;
                    StaggeredGridLayoutManager staggeredGridLayoutManager;
                    int[] iArrFindFirstCompletelyVisibleItemPositions;
                    GuessLikeFeedUIAbility guessLikeFeedUIAbility = this.a;
                    int i4 = i;
                    int i5 = i2;
                    boolean z3 = z;
                    boolean z4 = z2;
                    InterfaceC982810bZc interfaceC982810bZc = guessLikeFeedUIAbility.a.LJIIL;
                    if (interfaceC982810bZc != null && (recyclerView = interfaceC982810bZc.getRecyclerView()) != null) {
                        guessLikeFeedUIAbility.LJ(z3, z4);
                        RecyclerView.LayoutManager layoutManager = null;
                        if (i5 > 0) {
                            if (z4) {
                                RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                                if (layoutManager2 instanceof DelegateLayoutManager) {
                                    layoutManager = layoutManager2;
                                }
                                DelegateLayoutManager delegateLayoutManager = (DelegateLayoutManager) layoutManager;
                                if (delegateLayoutManager != null) {
                                    new RecyclerView.State();
                                    delegateLayoutManager.LJIJ(recyclerView, i4, i5);
                                    return;
                                }
                                return;
                            }
                            RecyclerView.LayoutManager layoutManager3 = recyclerView.getLayoutManager();
                            if (layoutManager3 instanceof DelegateLayoutManager) {
                                layoutManager = layoutManager3;
                            }
                            StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) layoutManager;
                            if (staggeredGridLayoutManager2 == null) {
                                return;
                            }
                            staggeredGridLayoutManager2.scrollToPositionWithOffset(i4, i5);
                            return;
                        }
                        RecyclerView.LayoutManager layoutManager4 = recyclerView.getLayoutManager();
                        if ((layoutManager4 instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager4) != null && (iArrFindFirstCompletelyVisibleItemPositions = staggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(null)) != null && iArrFindFirstCompletelyVisibleItemPositions[0] == 0) {
                            InterfaceC991760bo3 scrollStrategy = recyclerView.getScrollStrategy();
                            if (scrollStrategy instanceof C984720bch) {
                                ((C984720bch) scrollStrategy).h = true;
                            }
                        }
                        if (z4) {
                            RecyclerView.LayoutManager layoutManager5 = recyclerView.getLayoutManager();
                            if (layoutManager5 == null) {
                                return;
                            }
                            layoutManager5.smoothScrollToPosition(recyclerView, new RecyclerView.State(), i4);
                            return;
                        }
                        recyclerView.scrollToPosition(i4);
                    }
                }
            });
        }
    }
}
