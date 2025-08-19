package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.AbstractC982700bZR;
import X.C01A4;
import X.C0GAN;
import X.C1002760c5n;
import X.C213200lD;
import X.C781130Udo;
import X.C973980bLN;
import X.C976290bP6;
import X.C982690bZQ;
import X.C983450bae;
import X.InterfaceC1002100c4j;
import X.InterfaceC1002810c5s;
import X.InterfaceC991420bnV;
import Y.ASListenerS6S0000000_23;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.GrouponFeedFmpComponent;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedFmpComponent extends AbstractC982700bZR implements InterfaceC991420bnV {
    public final C1002760c5n j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8720m;
    public FpsMonitor n;

    @Override // X.InterfaceC991420bnV
    public final void LJJJJLI() {
        this.j.al1();
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onDestroy() {
        this.j.destroy();
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        RecyclerView recyclerView;
        FpsRecyclerView fpsRecyclerView;
        C2Feed c2Feed = this.a.LJIILJJIL;
        RecyclerView recyclerView2 = null;
        if (c2Feed != null) {
            recyclerView = c2Feed.getRecyclerView();
        } else {
            recyclerView = null;
        }
        if ((recyclerView instanceof FpsRecyclerView) && (fpsRecyclerView = (FpsRecyclerView) recyclerView) != null) {
            fpsRecyclerView.LJIJJLI(this);
        }
        C1002760c5n c1002760c5n = this.j;
        C2Feed c2Feed2 = this.a.LJIILJJIL;
        if (c2Feed2 != null) {
            recyclerView2 = c2Feed2.getRecyclerView();
        }
        c1002760c5n.Yk1(recyclerView2);
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LIZ() {
        C2Feed c2Feed;
        RecyclerView recyclerView;
        String str;
        RecyclerView recyclerView2;
        if (C01A4.LIZIZ) {
            if (this.n == null) {
                int i = C0GAN.LIZ[this.f.getPageType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        str = "homepage_fresh_dual";
                    } else {
                        str = "homepage_groupon_page";
                    }
                } else {
                    str = "homepage_groupon_tab";
                }
                FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(str);
                this.n = fpsMonitorCreate;
                if (fpsMonitorCreate != null) {
                    C2Feed c2Feed2 = this.a.LJIILJJIL;
                    if (c2Feed2 != null) {
                        recyclerView2 = c2Feed2.getRecyclerView();
                    } else {
                        recyclerView2 = null;
                    }
                    fpsMonitorCreate.startRecyclerView(recyclerView2);
                }
                FpsMonitor fpsMonitor = this.n;
                if (fpsMonitor != null) {
                    fpsMonitor.LIZJ(new ALambdaS854S0100000_23(this, 217));
                }
            }
            FpsMonitor fpsMonitor2 = this.n;
            if (fpsMonitor2 != null) {
                fpsMonitor2.LIZ(Integer.valueOf(this.a.LJI), "tab_id");
            }
        }
        C781130Udo c781130Udo = NearbyC2FeedMemoryDetailUploadExp.LIZ;
        if (NearbyC2FeedMemoryDetailUploadExp.LIZ(this.g) && (c2Feed = this.a.LJIILJJIL) != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(new ASListenerS6S0000000_23(1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponFeedFmpComponent(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new C1002760c5n(false);
        this.k = true;
        this.l = true;
        this.f8720m = true;
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LIZLLL(final NearbyC2FeedData<?> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!C213200lD.LIZ && this.a.LIZIZ.LIZ != FeedTab.RECOMMEND.getTabId()) {
            C2Feed c2Feed = this.a.LJIILJJIL;
            if (c2Feed != null) {
                c2Feed.LIZ(new InterfaceC1002100c4j() { // from class: X.0bZV
                    @Override // X.InterfaceC1002100c4j
                    public final void onComplete() {
                        C2Feed c2Feed2 = this.LIZ.a.LJIILJJIL;
                        if (c2Feed2 != null) {
                            c2Feed2.LJIJJLI(this);
                        }
                    }
                });
                return;
            }
            return;
        }
        C2Feed c2Feed2 = this.a.LJIILJJIL;
        if (c2Feed2 == null) {
            return;
        }
        c2Feed2.LIZ(new InterfaceC1002100c4j() { // from class: X.0bZf
            @Override // X.InterfaceC1002100c4j
            public final void onComplete() {
                Boolean boolValueOf;
                RecyclerView.LayoutManager layoutManager;
                StaggeredGridLayoutManager staggeredGridLayoutManager;
                int iIntValue;
                NearbyC2FmpManager nearbyC2FmpManager;
                RecyclerView recyclerView;
                C2Feed c2Feed3 = this.LIZ.a.LJIILJJIL;
                if (c2Feed3 != null) {
                    c2Feed3.LJIJJLI(this);
                }
                NearbyC2FmpManager nearbyC2FmpManager2 = this.LIZ.i;
                if (nearbyC2FmpManager2 != null) {
                    boolValueOf = Boolean.valueOf(nearbyC2FmpManager2.LJJJLL);
                } else {
                    boolValueOf = null;
                }
                if (C547560LSt.LIZLLL(boolValueOf, false)) {
                    C2Feed c2Feed4 = this.LIZ.a.LJIILJJIL;
                    if (c2Feed4 != null && (recyclerView = c2Feed4.getRecyclerView()) != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                        GrouponFeedFmpComponent grouponFeedFmpComponent = this.LIZ;
                        NearbyC2FeedData<?> nearbyC2FeedData = data;
                        int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                        Intrinsics.checkNotNull(iArrFindLastVisibleItemPositions);
                        Integer orNull = ArraysKt___ArraysKt.getOrNull(iArrFindLastVisibleItemPositions, iArrFindLastVisibleItemPositions.length - 1);
                        if (orNull != null && (iIntValue = orNull.intValue()) > 0 && (nearbyC2FmpManager = grouponFeedFmpComponent.i) != null) {
                            nearbyC2FmpManager.LIZJ(iIntValue, nearbyC2FeedData.isCache());
                        }
                    }
                }
            }
        });
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJI(final NearbyC2FeedData<?> data) {
        RecyclerView recyclerView;
        ViewTreeObserver viewTreeObserver;
        NearbyC2FmpManager nearbyC2FmpManager;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        C983450bae c983450bae = this.h;
        if (c983450bae.LJ <= 0) {
            c983450bae.LJ = System.currentTimeMillis();
        }
        C973980bLN c973980bLNLIZ = C976290bP6.LIZ(this.a.LIZJ.getFragment());
        if (c973980bLNLIZ != null) {
            Integer numValueOf = Integer.valueOf(this.a.LIZIZ.LIZ);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (numValueOf != null) {
                numValueOf.intValue();
                if (jCurrentTimeMillis > 0) {
                    c973980bLNLIZ.e.put(numValueOf, Long.valueOf(jCurrentTimeMillis));
                }
            }
        }
        if (!C213200lD.LIZ && this.a.LIZIZ.LIZ != FeedTab.RECOMMEND.getTabId()) {
            this.j.cl1(new InterfaceC1002810c5s() { // from class: X.0bZS
                @Override // X.InterfaceC1002810c5s
                public final void LIZ() {
                }

                @Override // X.InterfaceC1002810c5s
                public final void LIZIZ(long j) {
                    InterfaceC982730bZU interfaceC982730bZUDq;
                    this.LIZ.l = false;
                    if (!data.isCache() && (interfaceC982730bZUDq = this.LIZ.a.LJIILIIL.Dq()) != null) {
                        interfaceC982730bZUDq.LJJJLL();
                    }
                    C973980bLN c973980bLNLIZ2 = C976290bP6.LIZ(this.LIZ.a.LIZJ.getFragment());
                    if (c973980bLNLIZ2 != null) {
                        Integer numValueOf2 = Integer.valueOf(this.LIZ.h.LIZ);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (numValueOf2 != null) {
                            numValueOf2.intValue();
                            if (jCurrentTimeMillis2 > 0) {
                                c973980bLNLIZ2.f.put(numValueOf2, Long.valueOf(jCurrentTimeMillis2));
                            }
                        }
                    }
                    C973980bLN c973980bLNLIZ3 = C976290bP6.LIZ(this.LIZ.f.getFragment());
                    if (c973980bLNLIZ3 != null) {
                        c973980bLNLIZ3.Yk1(Integer.valueOf(this.LIZ.h.LIZ));
                    }
                }
            });
            return;
        }
        if (data.getPullType() == 0 && (nearbyC2FmpManager = this.i) != null) {
            int size = data.getCardList().size();
            boolean zIsCache = data.isCache();
            String serverLatency = data.getServerLatency();
            Extra extra = data.getExtra();
            if (extra != null) {
                strLIZIZ = extra.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            nearbyC2FmpManager.LJJJJI(size, serverLatency, strLIZIZ, zIsCache);
        }
        this.j.cl1(new InterfaceC1002810c5s() { // from class: X.0bZT
            @Override // X.InterfaceC1002810c5s
            public final void LIZ() {
                NearbyC2FmpManager nearbyC2FmpManager2;
                GrouponFeedFmpComponent grouponFeedFmpComponent = this.LIZ;
                if (grouponFeedFmpComponent.l && (nearbyC2FmpManager2 = grouponFeedFmpComponent.i) != null) {
                    nearbyC2FmpManager2.LJ(ProfileManager.VERSION, data.isCache());
                }
            }

            @Override // X.InterfaceC1002810c5s
            public final void LIZIZ(long j) {
                InterfaceC982730bZU interfaceC982730bZUDq;
                GrouponFeedFmpComponent grouponFeedFmpComponent = this.LIZ;
                if (grouponFeedFmpComponent.l) {
                    if (grouponFeedFmpComponent.k) {
                        grouponFeedFmpComponent.k = false;
                        NearbyC2FmpManager nearbyC2FmpManager2 = grouponFeedFmpComponent.i;
                        if (nearbyC2FmpManager2 != null) {
                            nearbyC2FmpManager2.LJJJ(j);
                        }
                    }
                    NearbyC2FmpManager nearbyC2FmpManager3 = this.LIZ.i;
                    if (nearbyC2FmpManager3 != null) {
                        nearbyC2FmpManager3.LJJIZ(j, data.isCache());
                    }
                    if (!data.isCache()) {
                        GrouponFeedFmpComponent grouponFeedFmpComponent2 = this.LIZ;
                        grouponFeedFmpComponent2.l = false;
                        NearbyC2FmpManager nearbyC2FmpManager4 = grouponFeedFmpComponent2.i;
                        if (nearbyC2FmpManager4 != null) {
                            nearbyC2FmpManager4.LJJIL = true;
                        }
                    }
                    C973980bLN c973980bLNLIZ2 = C976290bP6.LIZ(this.LIZ.a.LIZJ.getFragment());
                    if (c973980bLNLIZ2 != null) {
                        Integer numValueOf2 = Integer.valueOf(this.LIZ.h.LIZ);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (numValueOf2 != null) {
                            numValueOf2.intValue();
                            if (jCurrentTimeMillis2 > 0) {
                                c973980bLNLIZ2.f.put(numValueOf2, Long.valueOf(jCurrentTimeMillis2));
                            }
                        }
                    }
                    C973980bLN c973980bLNLIZ3 = C976290bP6.LIZ(this.LIZ.f.getFragment());
                    if (c973980bLNLIZ3 != null) {
                        c973980bLNLIZ3.Yk1(Integer.valueOf(this.LIZ.h.LIZ));
                    }
                }
                if (!data.isCache() && (interfaceC982730bZUDq = this.LIZ.a.LJIILIIL.Dq()) != null) {
                    interfaceC982730bZUDq.LJJJLL();
                }
            }
        });
        if (this.f8720m) {
            this.f8720m = false;
            C2Feed c2Feed = this.a.LJIILJJIL;
            if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0bZW
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        RecyclerView recyclerView2;
                        ViewTreeObserver viewTreeObserver2;
                        NearbyC2FmpManager nearbyC2FmpManager2 = this.a.i;
                        if (nearbyC2FmpManager2 != null) {
                            nearbyC2FmpManager2.LJJJIL(System.currentTimeMillis());
                        }
                        C2Feed c2Feed2 = this.a.a.LJIILJJIL;
                        if (c2Feed2 != null && (recyclerView2 = c2Feed2.getRecyclerView()) != null && (viewTreeObserver2 = recyclerView2.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            }
        }
        NearbyC2FmpManager nearbyC2FmpManager2 = this.i;
        if (nearbyC2FmpManager2 == null) {
            return;
        }
        nearbyC2FmpManager2.LJJLIIJ(data.isCache());
    }
}
