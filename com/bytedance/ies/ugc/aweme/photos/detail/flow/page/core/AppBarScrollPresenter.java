package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core;

import X.AbstractC1071370dsS;
import X.C1071240dsF;
import X.C1071660dsv;
import X.C1072130dtg;
import X.C1663080tGp;
import X.C1919010zvc;
import X.C506720JnH;
import X.C550890LcK;
import X.C964050b5M;
import X.InterfaceC2296101EnN;
import X.RunnableC2387661ISb;
import Y.AObserverS278S0100000_52;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailPageRelatedRecommendExperiment;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.AppBarScrollPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.HeaderState;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.CustomCoordinatorLayout;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.DoubleClickDiggLayout;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.SlidesDetailAppbarBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class AppBarScrollPresenter extends AbstractC1071370dsS {
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS883S0100000_52(this, 39), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C550890LcK.class), new ALambdaS883S0100000_52(this, 41), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS883S0100000_52(this, 38), null);
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS883S0100000_52(this, 40), null);
    public CustomCoordinatorLayout l;

    /* renamed from: m, reason: collision with root package name */
    public AppBarLayout f7772m;
    public SlidesDetailAppbarBehavior n;
    public RecyclerView o;
    public View p;
    public View q;
    public DoubleClickDiggLayout r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public RunnableC2387661ISb f7773t;
    public boolean u;
    public int v;
    public boolean w;

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        this.u = false;
    }

    public final C1071660dsv LJJJ() {
        return (C1071660dsv) this.h.getValue();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1ISb, java.lang.Runnable] */
    public final void LJJIZ() {
        final SlidesDetailAppbarBehavior slidesDetailAppbarBehavior;
        final AppBarLayout appBarLayout = this.f7772m;
        if (appBarLayout == null || (slidesDetailAppbarBehavior = this.n) == null) {
            return;
        }
        RunnableC2387661ISb runnableC2387661ISb = this.f7773t;
        if (runnableC2387661ISb != null) {
            TimonTransmit.android_view_View_removeCallbacks(appBarLayout, runnableC2387661ISb);
        }
        ?? r2 = new Runnable() { // from class: X.1ISb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppBarScrollPresenter appBarScrollPresenter = this.a;
                appBarScrollPresenter.f7773t = null;
                slidesDetailAppbarBehavior.adjustAppBarOffset(appBarScrollPresenter.l, appBarLayout);
            }
        };
        this.f7773t = r2;
        TimonTransmit.android_view_View_postDelayed(appBarLayout, r2, 50L);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ViewGroup.LayoutParams layoutParams;
        Object behavior;
        final View viewLJJII;
        CoordinatorLayout.LayoutParams layoutParams2;
        AppBarLayout appBarLayout = (AppBarLayout) LJJII(R.id.a06);
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.1ISZ
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                boolean z;
                AppBarScrollPresenter appBarScrollPresenter = this.a;
                Intrinsics.checkNotNull(appBarLayout2);
                appBarScrollPresenter.LJJJI(appBarLayout2, i);
                AppBarScrollPresenter appBarScrollPresenter2 = this.a;
                AppBarLayout appBarLayout3 = appBarScrollPresenter2.f7772m;
                boolean z2 = true;
                if (appBarLayout3 != null && PhotosService.LIZIZ.LJJIIZI()) {
                    if (Math.abs(i) >= appBarLayout3.getTotalScrollRange()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    appBarScrollPresenter2.w = z;
                }
                C1071660dsv c1071660dsvLJJJ = this.a.LJJJ();
                if ((-i) >= appBarLayout2.getHeight()) {
                    z2 = false;
                }
                c1071660dsvLJJJ.o.LJIIIIZZ(Boolean.valueOf(z2));
            }
        });
        this.f7772m = appBarLayout;
        this.q = LJJIII(R.id.tbe);
        AppBarLayout appBarLayout2 = this.f7772m;
        SlidesDetailAppbarBehavior slidesDetailAppbarBehavior = null;
        if (appBarLayout2 != null) {
            layoutParams = appBarLayout2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if (behavior instanceof SlidesDetailAppbarBehavior) {
            slidesDetailAppbarBehavior = (SlidesDetailAppbarBehavior) behavior;
        }
        this.n = slidesDetailAppbarBehavior;
        if (C1919010zvc.LIZIZ && slidesDetailAppbarBehavior != null) {
            slidesDetailAppbarBehavior.setHorizontalDegreeFraction(C1919010zvc.LIZ);
        }
        final CustomCoordinatorLayout customCoordinatorLayout = (CustomCoordinatorLayout) LJJII(R.id.fht);
        this.l = customCoordinatorLayout;
        ViewTreeObserver viewTreeObserverLIZ = C1071240dsF.LIZ(customCoordinatorLayout);
        if (viewTreeObserverLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserverLIZ, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1ISc
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ((C550890LcK) this.a.i.getValue()).a = customCoordinatorLayout.getMeasuredHeight();
                }
            });
        }
        this.l = customCoordinatorLayout;
        C964050b5M c964050b5M = PhotoDetailPageRelatedRecommendExperiment.LIZ;
        if (PhotoDetailPageRelatedRecommendExperiment.LIZ(LJJJ().a)) {
            viewLJJII = LJJII(R.id.s___res_0x7f0a7f28);
        } else {
            viewLJJII = LJJII(R.id.sxi);
        }
        ViewTreeObserver viewTreeObserverLIZ2 = C1071240dsF.LIZ(viewLJJII);
        if (viewTreeObserverLIZ2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserverLIZ2, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1ISa
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int measuredHeight = viewLJJII.getMeasuredHeight();
                    AppBarScrollPresenter appBarScrollPresenter = this;
                    if (appBarScrollPresenter.s != measuredHeight) {
                        appBarScrollPresenter.s = measuredHeight;
                        C550890LcK c550890LcK = (C550890LcK) appBarScrollPresenter.i.getValue();
                        int i = c550890LcK.c;
                        if (i != measuredHeight) {
                            c550890LcK.c = measuredHeight;
                            if (i > measuredHeight) {
                                c550890LcK.b.setValue(Unit.INSTANCE);
                            }
                        }
                    }
                }
            });
        }
        ((C550890LcK) this.i.getValue()).b.observe(getOwner(), new AObserverS278S0100000_52(this, 0));
        CustomCoordinatorLayout customCoordinatorLayout2 = this.l;
        if (customCoordinatorLayout2 != null) {
            customCoordinatorLayout2.setGestureListener(new InterfaceC2296101EnN() { // from class: X.1ISY
                @Override // X.InterfaceC2296101EnN
                public final void LJIJJ() {
                }

                @Override // X.InterfaceC2296101EnN
                public final void LJIJ() {
                    AppBarScrollPresenter appBarScrollPresenter = this.LIZ;
                    appBarScrollPresenter.u = true;
                    appBarScrollPresenter.LJJJ().y = null;
                }

                @Override // X.InterfaceC2296101EnN
                public final void onPointerDown() {
                    DoubleClickDiggLayout doubleClickDiggLayout = this.LIZ.r;
                    if (doubleClickDiggLayout != null) {
                        doubleClickDiggLayout.LIZJ();
                    }
                }

                @Override // X.InterfaceC2296101EnN
                public final boolean LJIJJLI() {
                    SlidesDetailAppbarBehavior slidesDetailAppbarBehavior2;
                    if (!this.LIZ.LJJIJL().isPullDownCloseable() || ((C1663080tGp) this.LIZ.k.getValue()).a || Intrinsics.areEqual(((C1663080tGp) this.LIZ.k.getValue()).e.getValue(), Boolean.TRUE) || (slidesDetailAppbarBehavior2 = this.LIZ.n) == null || slidesDetailAppbarBehavior2.getTopAndBottomOffset() != 0) {
                        return false;
                    }
                    this.LIZ.LJJJ().Zk1("pull_down");
                    return true;
                }

                @Override // X.InterfaceC2296101EnN
                public final void LJIJI(String enterMethod) {
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                }

                @Override // X.InterfaceC2296101EnN
                public final void LJIL(MotionEvent e2, float f, float f2) {
                    RecyclerView recyclerView;
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    DoubleClickDiggLayout doubleClickDiggLayout = this.LIZ.r;
                    if (doubleClickDiggLayout != null) {
                        doubleClickDiggLayout.LIZJ();
                    }
                    if (this.LIZ.u) {
                        if (Math.abs(f2) > Math.abs(f) && f2 > 0.0f) {
                            AppBarScrollPresenter appBarScrollPresenter = this.LIZ;
                            appBarScrollPresenter.getClass();
                            Rect rect = new Rect();
                            if (appBarScrollPresenter.o == null) {
                                appBarScrollPresenter.o = (RecyclerView) appBarScrollPresenter.LJJIII(R.id.rou);
                            }
                            RecyclerView recyclerView2 = appBarScrollPresenter.o;
                            if (recyclerView2 != null) {
                                recyclerView2.getGlobalVisibleRect(rect);
                            }
                            Rect rect2 = new Rect();
                            if (appBarScrollPresenter.p == null) {
                                appBarScrollPresenter.p = appBarScrollPresenter.LJJIII(R.id.syk);
                            }
                            View view = appBarScrollPresenter.p;
                            if (view != null) {
                                view.getGlobalVisibleRect(rect2);
                            }
                            if (rect.bottom > rect2.top || (recyclerView = appBarScrollPresenter.o) == null || recyclerView.canScrollVertically(1)) {
                                this.LIZ.LJJJ().w++;
                            }
                        }
                        this.LIZ.u = false;
                    }
                }
            });
        }
        LJJJ().f2897t.LJFF(getOwner(), new C506720JnH(new ALambdaS936S0100000_52(this, 86)));
        LJJJ().c.LIZLLL(getOwner(), new C506720JnH(new ALambdaS936S0100000_52(this, 87)));
        ((LargeScreenPageVM) this.j.getValue()).e.LJFF(getOwner(), new C506720JnH(new ALambdaS936S0100000_52(this, 88)));
    }

    public final void LJJJI(AppBarLayout v, int i) {
        boolean z;
        HeaderState headerState;
        Intrinsics.checkNotNullParameter(v, "v");
        if (i < 0 && this.v == 0) {
            this.v = v.getHeight();
        }
        if (!((C550890LcK) this.i.getValue()).e && this.v > 0 && v.getHeight() != this.v) {
            v.getHeight();
            LJJJ().getClass();
        }
        C1071660dsv c1071660dsvLJJJ = LJJJ();
        c1071660dsvLJJJ.p.LJIIIIZZ(Integer.valueOf(i));
        int i2 = -i;
        if (c1071660dsvLJJJ.f2896m != i2) {
            c1071660dsvLJJJ.f2896m = i2;
            if (c1071660dsvLJJJ.e > 0) {
                PhotosService photosService = PhotosService.LIZIZ;
                boolean z2 = false;
                if (photosService.LJJIIZI()) {
                    c1071660dsvLJJJ.k.LJIIIIZZ(Boolean.TRUE);
                } else {
                    C1072130dtg<Boolean> c1072130dtg = c1071660dsvLJJJ.k;
                    if (c1071660dsvLJJJ.f2896m <= c1071660dsvLJJJ.e) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1072130dtg.LJIIIIZZ(Boolean.valueOf(z));
                }
                if (c1071660dsvLJJJ.f2896m > 0) {
                    z2 = true;
                }
                if (photosService.LJJIIZI()) {
                    if (c1071660dsvLJJJ.f2896m > 1) {
                        c1071660dsvLJJJ.l.LJIIIIZZ(HeaderState.AUTHOR_INFO);
                        return;
                    } else {
                        c1071660dsvLJJJ.l.LJIIIIZZ(HeaderState.AUTHOR_INFO_WITHOUT_DIVIDER);
                        return;
                    }
                }
                C1072130dtg<HeaderState> c1072130dtg2 = c1071660dsvLJJJ.l;
                if (z2) {
                    headerState = HeaderState.AUTHOR_INFO;
                } else {
                    headerState = HeaderState.ONLY_ICONS;
                }
                c1072130dtg2.LJIIIIZZ(headerState);
            }
        }
    }
}
