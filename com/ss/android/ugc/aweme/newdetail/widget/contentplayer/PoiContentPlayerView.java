package com.ss.android.ugc.aweme.newdetail.widget.contentplayer;

import X.AnonymousClass0979;
import X.AnonymousClass1646;
import X.C0BIF;
import X.C0XNL;
import X.C164E;
import X.C164H;
import X.C164J;
import X.C1670206Zd;
import X.C20646215jt;
import X.C510410JtE;
import X.C840850Wrw;
import X.InterfaceC1228440hxn;
import X.InterfaceC550150Lb8;
import Y.AObserverS271S0100000_42;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.ies.ugc.aweme.dito.interact.BounceExpandBehavior;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.ies.ugc.aweme.dito.interact.HeadUnfoldState;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dito.poi.player.ui.HorizontalOverScrollLayout;
import com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView;
import com.ss.android.ugc.aweme.newdetail.widget.trip.TripPoiHeadTagsWidget;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiContentPlayerView extends C1670206Zd {
    public boolean A;
    public boolean B;
    public boolean C;
    public String D;
    public boolean E;
    public final List<Integer> F;
    public final AObserverS271S0100000_42 G;
    public final AObserverS271S0100000_42 H;
    public final C164H I;
    public boolean g;
    public BaseDitoView<?> h;
    public int i;
    public int j;
    public List<C20646215jt> k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final TripPoiHeadTagsWidget f11439m;
    public final ViewPager2 n;
    public AnonymousClass1646 o;
    public final ConstraintLayout p;
    public final SmartImageView q;
    public final HorizontalOverScrollLayout r;
    public final RelativeLayout s;

    /* renamed from: t, reason: collision with root package name */
    public int f11440t;
    public int u;
    public int v;
    public int w;
    public C164J x;
    public final Set<Integer> y;
    public boolean z;

    public final int getPageTopOffset() {
        return this.i;
    }

    private final InterfaceC550150Lb8 getContentClickCallback() {
        return new InterfaceC550150Lb8() { // from class: X.164L
            @Override // X.InterfaceC550150Lb8
            public final void LJII(C20646215jt itemData) {
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                C164J c164j = this.LIZ.x;
                if (c164j != null) {
                    c164j.LJII(itemData);
                }
            }
        };
    }

    public final void LIZJ() {
        AnonymousClass1646 anonymousClass1646 = this.o;
        if (anonymousClass1646 != null) {
            Iterator<Map.Entry<Integer, WeakReference<C164E>>> it = anonymousClass1646.q.entrySet().iterator();
            while (it.hasNext()) {
                C164E c164e = it.next().getValue().get();
                if (c164e != null) {
                    c164e.p2();
                }
            }
        }
    }

    public final void LIZLLL() {
        AnonymousClass1646 anonymousClass1646 = this.o;
        if (anonymousClass1646 != null) {
            Iterator<Map.Entry<Integer, WeakReference<C164E>>> it = anonymousClass1646.q.entrySet().iterator();
            while (it.hasNext()) {
                C164E c164e = it.next().getValue().get();
                if (c164e != null) {
                    c164e.q2();
                }
            }
        }
        List<C20646215jt> list = this.k;
        if (list != null && !this.z) {
            C164J c164j = this.x;
            if (c164j != null) {
                c164j.LIZIZ(list);
            }
            this.z = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnonymousClass1646 anonymousClass1646 = this.o;
        if (anonymousClass1646 != null) {
            Iterator<Map.Entry<Integer, WeakReference<C164E>>> it = anonymousClass1646.q.entrySet().iterator();
            while (it.hasNext()) {
                C164E c164e = it.next().getValue().get();
                if (c164e != null) {
                    c164e.onDestroy();
                }
            }
        }
    }

    public final void LJFF(boolean z) {
        List<C20646215jt> list = this.k;
        if (list != null) {
            if (z) {
                this.f11439m.LIZLLL(list, list.size(), "", this.I, true);
            } else {
                this.f11439m.LJ(list, list.size(), this.I);
            }
        }
    }

    @Override // X.C1670206Zd, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.contentplayer.PoiContentPlayerView", "com_ss_android_ugc_aweme_newdetail_widget_contentplayer_PoiContentPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(Integer num) {
        C164J c164j;
        int i;
        AnonymousClass1646 anonymousClass1646 = this.o;
        if (anonymousClass1646 != null) {
            if (num != null && num.intValue() == 9) {
                i = 2;
            } else {
                i = 1;
            }
            anonymousClass1646.p = i;
            Iterator<Map.Entry<Integer, WeakReference<C164E>>> it = anonymousClass1646.q.entrySet().iterator();
            while (it.hasNext()) {
                C164E c164e = it.next().getValue().get();
                if (c164e != null) {
                    c164e.o2(anonymousClass1646.l, anonymousClass1646.p);
                }
            }
        }
        if (!this.C && num != null && num.intValue() == 9) {
            List<C20646215jt> list = this.k;
            if (list != null && (c164j = this.x) != null) {
                c164j.LJIIIZ(this.D, list.get(this.w));
            }
            this.C = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.164H] */
    public PoiContentPlayerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.l = 2;
        this.v = -1;
        this.y = new LinkedHashSet();
        this.D = "pull_down";
        this.F = new ArrayList();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2955, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.txc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f11439m = (TripPoiHeadTagsWidget) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e6i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.n = (ViewPager2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.p = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e5w);
        this.q = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e6g);
        this.s = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e6h);
        HorizontalOverScrollLayout horizontalOverScrollLayout = (HorizontalOverScrollLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e5t);
        this.r = horizontalOverScrollLayout;
        if (horizontalOverScrollLayout != null) {
            horizontalOverScrollLayout.setMaxOverScrollDistance(150);
        }
        this.G = new AObserverS271S0100000_42(this, 47);
        this.H = new AObserverS271S0100000_42(this, 48);
        this.I = new C0BIF() { // from class: X.164H
            @Override // X.C0BIF
            public final void LIZIZ(List<String> tabs) {
                Intrinsics.checkNotNullParameter(tabs, "tabs");
            }

            @Override // X.C0BIF
            public final void LIZ() {
                C164J c164j;
                PoiContentPlayerView poiContentPlayerView = this.LIZ;
                List<C20646215jt> list = poiContentPlayerView.k;
                if (list != null && (c164j = poiContentPlayerView.x) != null) {
                    c164j.LJFF(poiContentPlayerView.v, list);
                }
            }

            @Override // X.C0BIF
            public final void LIZJ() {
                C164J c164j;
                PoiContentPlayerView poiContentPlayerView = this.LIZ;
                if (poiContentPlayerView.A) {
                    return;
                }
                poiContentPlayerView.A = true;
                List<C20646215jt> list = poiContentPlayerView.k;
                if (list != null && (c164j = poiContentPlayerView.x) != null) {
                    c164j.LJ(poiContentPlayerView.v, list);
                }
            }

            @Override // X.C0BIF
            public final void LJ(boolean z, boolean z2) {
                C164J c164j;
                AnonymousClass1646 anonymousClass1646 = this.LIZ.o;
                if (anonymousClass1646 != null) {
                    anonymousClass1646.LLLLIL(z);
                }
                PoiContentPlayerView poiContentPlayerView = this.LIZ;
                List<C20646215jt> list = poiContentPlayerView.k;
                if (list != null && (c164j = poiContentPlayerView.x) != null) {
                    c164j.LIZLLL(poiContentPlayerView.v, list, z, z2);
                }
            }

            @Override // X.C0BIF
            public final void LIZLLL(int i, int i2, List list) {
                C164J c164j;
                PoiContentPlayerView poiContentPlayerView = this.LIZ;
                poiContentPlayerView.D = "click";
                poiContentPlayerView.n.setCurrentItem(i2, false);
                PoiContentPlayerView poiContentPlayerView2 = this.LIZ;
                List<C20646215jt> list2 = poiContentPlayerView2.k;
                if (list2 != null && (c164j = poiContentPlayerView2.x) != null) {
                    c164j.LIZJ(i2, list2);
                }
                final PoiContentPlayerView poiContentPlayerView3 = this.LIZ;
                if (poiContentPlayerView3.w != i2) {
                    poiContentPlayerView3.w = i2;
                    TimonTransmit.android_view_View_post(poiContentPlayerView3, new Runnable() { // from class: X.164I
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW;
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW2;
                            CustomBottomBehavior customBottomBehavior;
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW3;
                            int i3;
                            CustomBottomBehavior customBottomBehavior2;
                            DitoViewModel ditoViewModel;
                            DitoFragment ditoFragment;
                            DitoViewModel ditoViewModel2;
                            DitoFragment ditoFragment2;
                            DitoViewModel ditoViewModel3;
                            DitoFragment ditoFragment3;
                            BaseDitoView<?> baseDitoView = poiContentPlayerView3.h;
                            HeadUnfoldState headUnfoldState = null;
                            if (baseDitoView != null && (ditoViewModel3 = baseDitoView.getDitoViewModel()) != null && (ditoFragment3 = ditoViewModel3.a) != null) {
                                abstractInteractBehaviorDW = ditoFragment3.dW();
                            } else {
                                abstractInteractBehaviorDW = null;
                            }
                            boolean z = abstractInteractBehaviorDW instanceof BounceExpandBehavior;
                            BaseDitoView<?> baseDitoView2 = poiContentPlayerView3.h;
                            if (baseDitoView2 != null && (ditoViewModel2 = baseDitoView2.getDitoViewModel()) != null && (ditoFragment2 = ditoViewModel2.a) != null) {
                                abstractInteractBehaviorDW2 = ditoFragment2.dW();
                            } else {
                                abstractInteractBehaviorDW2 = null;
                            }
                            if ((abstractInteractBehaviorDW2 instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorDW2) != null) {
                                PoiContentPlayerView poiContentPlayerView4 = poiContentPlayerView3;
                                HeadUnfoldState headUnfoldState2 = customBottomBehavior.B;
                                HeadUnfoldState headUnfoldState3 = HeadUnfoldState.STATE_HEAD_UNFOLD;
                                if (headUnfoldState2 != headUnfoldState3) {
                                    poiContentPlayerView4.E = true;
                                    BaseDitoView<?> baseDitoView3 = poiContentPlayerView4.h;
                                    if (baseDitoView3 != null && (ditoViewModel = baseDitoView3.getDitoViewModel()) != null && (ditoFragment = ditoViewModel.a) != null) {
                                        abstractInteractBehaviorDW3 = ditoFragment.dW();
                                    } else {
                                        abstractInteractBehaviorDW3 = null;
                                    }
                                    if ((abstractInteractBehaviorDW3 instanceof CustomBottomBehavior) && (customBottomBehavior2 = (CustomBottomBehavior) abstractInteractBehaviorDW3) != null) {
                                        headUnfoldState = customBottomBehavior2.B;
                                    }
                                    if (headUnfoldState == headUnfoldState3) {
                                        i3 = 9;
                                    } else {
                                        i3 = 6;
                                    }
                                    poiContentPlayerView4.LIZIZ(Integer.valueOf(i3));
                                }
                            }
                        }
                    });
                }
            }
        };
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    public final void LJ(final BaseDitoView ditoView, int i, int i2, final List tabList, List subTabList, String str, String sessionId, final C164J c164j) {
        int i3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        String str2 = str;
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(subTabList, "subTabList");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.x = c164j;
        this.k = tabList;
        this.i = i;
        this.h = ditoView;
        this.g = true;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context, 12.0f);
        if (this.l == 2) {
            i3 = i2 + iDip2Px;
        } else {
            i3 = i + iDip2Px;
        }
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams4);
        }
        if (this.o == null) {
            int i4 = this.l;
            if (str2 == null) {
                str2 = "";
            }
            this.o = new AnonymousClass1646(ditoView, i4, i, i2, str2, sessionId, subTabList, getContentClickCallback());
        }
        int size = tabList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((ArrayList) this.F).add(0);
        }
        AnonymousClass1646 anonymousClass1646 = this.o;
        if (anonymousClass1646 != null) {
            List<Integer> showTypeList = this.F;
            Intrinsics.checkNotNullParameter(showTypeList, "showTypeList");
            anonymousClass1646.f4229m = tabList;
            anonymousClass1646.r = showTypeList;
        }
        this.n.setAdapter(this.o);
        this.n.setNestedScrollingEnabled(true);
        ViewPager2 viewPager2 = this.n;
        int childCount = viewPager2.getChildCount();
        int i6 = 0;
        while (true) {
            layoutParams = null;
            if (i6 >= childCount) {
                break;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager2, i6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) {
                ((RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setItemAnimator(null);
            }
            i6++;
        }
        this.n.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.164G
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i7) {
                PoiContentPlayerView poiContentPlayerView;
                int i8;
                CustomBottomBehavior customBottomBehavior;
                int i9;
                CustomBottomBehavior customBottomBehavior2;
                super.onPageScrollStateChanged(i7);
                if (i7 == 0 && (i8 = (poiContentPlayerView = this).v) != -1) {
                    if (poiContentPlayerView.w != i8) {
                        poiContentPlayerView.w = i8;
                        boolean z = ditoView.getDitoViewModel().a.dW() instanceof BounceExpandBehavior;
                        AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = ditoView.getDitoViewModel().a.dW();
                        HeadUnfoldState headUnfoldState = null;
                        if ((abstractInteractBehaviorDW instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorDW) != null) {
                            PoiContentPlayerView poiContentPlayerView2 = this;
                            BaseDitoView<?> baseDitoView = ditoView;
                            HeadUnfoldState headUnfoldState2 = customBottomBehavior.B;
                            HeadUnfoldState headUnfoldState3 = HeadUnfoldState.STATE_HEAD_UNFOLD;
                            if (headUnfoldState2 != headUnfoldState3) {
                                poiContentPlayerView2.E = true;
                                AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW2 = baseDitoView.getDitoViewModel().a.dW();
                                if ((abstractInteractBehaviorDW2 instanceof CustomBottomBehavior) && (customBottomBehavior2 = (CustomBottomBehavior) abstractInteractBehaviorDW2) != null) {
                                    headUnfoldState = customBottomBehavior2.B;
                                }
                                if (headUnfoldState == headUnfoldState3) {
                                    i9 = 9;
                                } else {
                                    i9 = 6;
                                }
                                poiContentPlayerView2.LIZIZ(Integer.valueOf(i9));
                            }
                        }
                    }
                    PoiContentPlayerView poiContentPlayerView3 = this;
                    if (!poiContentPlayerView3.C) {
                        if (!Intrinsics.areEqual(poiContentPlayerView3.D, "click")) {
                            this.D = "slide";
                        }
                        C164J c164j2 = c164j;
                        if (c164j2 != null) {
                            PoiContentPlayerView poiContentPlayerView4 = this;
                            c164j2.LJIIIZ(poiContentPlayerView4.D, tabList.get(poiContentPlayerView4.w));
                        }
                        this.C = true;
                    }
                }
                PoiContentPlayerView poiContentPlayerView5 = this;
                if (!poiContentPlayerView5.B) {
                    C164J c164j3 = c164j;
                    if (c164j3 != null) {
                        c164j3.LJI(poiContentPlayerView5.v, tabList);
                    }
                    this.B = true;
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i7) throws JSONException {
                boolean z;
                C164E c164e;
                C164E c164e2;
                String strLIZJ;
                AnonymousClass1642 anonymousClass1642;
                C20646215jt c20646215jt;
                C164E c164e3;
                List<PoiPhoto> listLIZLLL;
                PoiPhoto poiPhoto;
                super.onPageSelected(i7);
                AnonymousClass1644 anonymousClass1644LIZIZ = tabList.get(i7).LIZIZ();
                if (anonymousClass1644LIZIZ != null && (listLIZLLL = anonymousClass1644LIZIZ.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(tabList.get(i7).LJIIIIZZ)) != null && poiPhoto.mediaType == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.f11439m.setMuteViewVisible(z);
                this.f11439m.setCurrentTabIndex(i7);
                PoiContentPlayerView poiContentPlayerView = this;
                int i8 = poiContentPlayerView.v;
                if (i8 != i7) {
                    AnonymousClass1646 anonymousClass16462 = poiContentPlayerView.o;
                    if (anonymousClass16462 != null) {
                        if (i8 == i7) {
                            WeakReference<C164E> weakReference = anonymousClass16462.q.get(Integer.valueOf(i7));
                            if (weakReference != null && (c164e3 = weakReference.get()) != null) {
                                c164e3.a = 0;
                                c164e3.LJJIZ();
                            }
                        } else {
                            WeakReference<C164E> weakReference2 = anonymousClass16462.q.get(Integer.valueOf(i8));
                            if (weakReference2 != null && (c164e2 = weakReference2.get()) != null) {
                                c164e2.a = 1;
                                c164e2.k2();
                            }
                            WeakReference<C164E> weakReference3 = anonymousClass16462.q.get(Integer.valueOf(i7));
                            if (weakReference3 != null && (c164e = weakReference3.get()) != null) {
                                c164e.a = 0;
                                c164e.LJJIZ();
                            }
                        }
                        List<C20646215jt> list = anonymousClass16462.f4229m;
                        if (list == null || (c20646215jt = list.get(i7)) == null || (strLIZJ = c20646215jt.LIZJ()) == null) {
                            strLIZJ = "";
                        }
                        anonymousClass16462.o = strLIZJ;
                        Iterator<Map.Entry<Integer, WeakReference<C164E>>> it = anonymousClass16462.q.entrySet().iterator();
                        while (it.hasNext()) {
                            C164E c164e4 = it.next().getValue().get();
                            if ((c164e4 instanceof AnonymousClass1642) && (anonymousClass1642 = (AnonymousClass1642) c164e4) != null) {
                                anonymousClass1642.s2(anonymousClass16462.o);
                            }
                        }
                    }
                    this.v = i7;
                }
                this.LJFF(false);
                if (!this.y.contains(Integer.valueOf(i7))) {
                    this.y.add(Integer.valueOf(i7));
                    C164J c164j2 = c164j;
                    if (c164j2 != null) {
                        c164j2.LJIIIIZZ(tabList.get(i7));
                    }
                }
            }
        });
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load("https://lf3-static.bytednsdoc.com/obj/eden-cn/zljybvzly_lcpahu_lmps_shjvs/ljhwZthlaukjlkulzlp/general/ic_bounce_goto.png");
        lightenImageRequestBuilderLoad.into(this.q);
        lightenImageRequestBuilderLoad.display();
        int iLIZJ = C840850Wrw.LIZJ();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.j = iLIZJ + ((int) UIUtils.dip2Px(context2, 8.0f));
        HorizontalOverScrollLayout horizontalOverScrollLayout = this.r;
        if (horizontalOverScrollLayout != null) {
            horizontalOverScrollLayout.setListener(new InterfaceC1228440hxn() { // from class: X.164K
                @Override // X.InterfaceC1228440hxn
                public final void LIZ() {
                    C164J c164j2 = c164j;
                    if (c164j2 != null) {
                        c164j2.LIZ();
                    }
                }

                @Override // X.InterfaceC1228440hxn
                public final void LIZIZ(int i7) {
                    PoiContentPlayerView poiContentPlayerView = this.LIZ;
                    SmartImageView smartImageView = poiContentPlayerView.q;
                    if (smartImageView != null) {
                        ViewCompat.offsetLeftAndRight(smartImageView, (poiContentPlayerView.j + i7) - smartImageView.getLeft());
                    }
                }
            });
        }
        this.f11439m.setVisibility(0);
        this.f11439m.setShowAlbumText(true);
        ConstraintLayout constraintLayout = this.p;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams5 = this.f11439m.getLayoutParams();
        if (layoutParams5 instanceof ConstraintLayout.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5;
        } else {
            marginLayoutParams = null;
        }
        if (AnonymousClass0979.LIZ()) {
            if (marginLayoutParams != null) {
                marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        } else if (marginLayoutParams != null) {
            marginLayoutParams.height = DimensUtilKt.LIZ(48);
        }
        ConstraintLayout constraintLayout2 = this.p;
        if (constraintLayout2 != null) {
            layoutParams2 = constraintLayout2.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
            if (layoutParams3 != null) {
                layoutParams3.topMargin = this.u;
            }
        } else {
            layoutParams3 = null;
        }
        ConstraintLayout constraintLayout3 = this.p;
        if (constraintLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, layoutParams3);
        }
        this.f11439m.setContainerBackground(R.drawable.__res_0x7f080db7);
        LJFF(true);
        RelativeLayout relativeLayout = this.s;
        if (relativeLayout != null && (layoutParams = relativeLayout.getLayoutParams()) != null) {
            layoutParams.height = this.u + DimensUtilKt.LIZ(47);
        }
        RelativeLayout relativeLayout2 = this.s;
        if (relativeLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, layoutParams);
        }
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iDip2Px2 = (i - ((int) UIUtils.dip2Px(context3, 47.0f))) + iDip2Px;
        this.f11440t = iDip2Px2;
        this.u = iDip2Px2;
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = ditoView.getDitoViewModel().a.dW();
        if ((abstractInteractBehaviorDW instanceof CustomBottomBehavior) && abstractInteractBehaviorDW != null) {
            new Object(this) { // from class: X.164M
            };
            abstractInteractBehaviorDW.getClass();
        }
        DitoDataCenter ditoDataCenter = ditoView.getDitoViewModel().g;
        ditoDataCenter.LJJJJZ(1, "poi_header_content_change").observe(ditoView, this.G);
        ditoDataCenter.LJJJJZ(1, "poi_header_content_muted_change").observe(ditoView, this.H);
        ditoDataCenter.LJJJJZ(1, "poi_detail_fmp_complete").observe(ditoView, new C510410JtE(new ALambdaS515S0200000_42(this, (PoiContentPlayerView) tabList, (List<C20646215jt>) 69)));
    }
}
