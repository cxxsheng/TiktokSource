package com.bytedance.locallife.poi.newdetail.widget.contentplayer;

import X.AbstractC207579164o;
import X.C0WEQ;
import X.C0XNL;
import X.C1299110jnm;
import X.C164B;
import X.C165D;
import X.C1670706Zi;
import X.C20646115js;
import X.C207581164q;
import X.C305480BrT;
import X.InterfaceC1228440hxn;
import X.InterfaceC20645715jo;
import X.InterfaceC207586164v;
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
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.interact.BounceExpandBehavior;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.interact.HeadUnfoldState;
import com.bytedance.locallife.poi.experiment.PoiBigFontExperiment;
import com.bytedance.locallife.poi.newdetail.widget.contentplayer.PoiContentPlayerView;
import com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadTagsWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dito.poi.player.ui.HorizontalOverScrollLayout;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiContentPlayerView extends C1670706Zi {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public boolean F;
    public final List<Integer> G;
    public final AObserverS271S0100000_42 H;
    public final AObserverS271S0100000_42 I;

    /* renamed from: J, reason: collision with root package name */
    public final C207581164q f8047J;
    public boolean h;
    public BaseDitoView<?> i;
    public int j;
    public int k;
    public List<C20646115js> l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8048m;
    public final TripPoiHeadTagsWidget n;
    public final ViewPager2 o;
    public C164B p;
    public final ConstraintLayout q;
    public final SmartImageView r;
    public final HorizontalOverScrollLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final RelativeLayout f8049t;
    public int u;
    public int v;
    public int w;
    public int x;
    public InterfaceC207586164v y;
    public final Set<Integer> z;

    public final int getPageTopOffset() {
        return this.j;
    }

    private final C0WEQ getContentClickCallback() {
        return new C0WEQ() { // from class: X.1650
            @Override // X.C0WEQ
            public final void LJII(C20646115js itemData) {
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                InterfaceC207586164v interfaceC207586164v = this.LIZ.y;
                if (interfaceC207586164v != null) {
                    interfaceC207586164v.LJII(itemData);
                }
            }
        };
    }

    public final void LIZJ() {
        C164B c164b = this.p;
        if (c164b != null) {
            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c164b.q.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                if (abstractC207579164o != null) {
                    abstractC207579164o.l2();
                }
            }
        }
        this.n.LIZIZ();
    }

    public final void LJFF() {
        C164B c164b = this.p;
        if (c164b != null) {
            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c164b.q.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                if (abstractC207579164o != null) {
                    abstractC207579164o.p2();
                }
            }
        }
    }

    public final void LJI() {
        C164B c164b = this.p;
        if (c164b != null) {
            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c164b.q.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                if (abstractC207579164o != null) {
                    abstractC207579164o.q2();
                }
            }
        }
        List<C20646115js> list = this.l;
        if (list != null && !this.A) {
            InterfaceC207586164v interfaceC207586164v = this.y;
            if (interfaceC207586164v != null) {
                interfaceC207586164v.LIZIZ(list);
            }
            this.A = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C164B c164b = this.p;
        if (c164b != null) {
            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c164b.q.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                if (abstractC207579164o != null) {
                    abstractC207579164o.onDestroy();
                }
            }
        }
    }

    public final void LIZLLL() {
        C164B c164b = this.p;
        if (c164b != null) {
            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c164b.q.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                if (abstractC207579164o != null) {
                    abstractC207579164o.m2();
                }
            }
        }
        TripPoiHeadTagsWidget tripPoiHeadTagsWidget = this.n;
        tripPoiHeadTagsWidget.getClass();
        boolean z = HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", "poi_head_video_play_mute_status", true);
        tripPoiHeadTagsWidget.v = z;
        tripPoiHeadTagsWidget.setVideoMuteRes(z);
    }

    public final void LJIIIIZZ(boolean z) {
        List<C20646115js> list = this.l;
        if (list != null) {
            if (z) {
                this.n.LIZLLL(list, list.size(), "", this.f8047J, true);
            } else {
                this.n.LJ(list, list.size(), this.f8047J, false);
            }
        }
    }

    @Override // X.C1670706Zi, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.contentplayer.PoiContentPlayerView", "com_bytedance_locallife_poi_newdetail_widget_contentplayer_PoiContentPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(Integer num) {
        InterfaceC207586164v interfaceC207586164v;
        int i;
        C164B c164b = this.p;
        if (c164b != null) {
            if (num != null && num.intValue() == 9) {
                i = 2;
            } else {
                i = 1;
            }
            c164b.p = i;
            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c164b.q.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                if (abstractC207579164o != null) {
                    abstractC207579164o.o2(c164b.l, c164b.p);
                }
            }
        }
        if (!this.D && num != null && num.intValue() == 9) {
            List<C20646115js> list = this.l;
            if (list != null && (interfaceC207586164v = this.y) != null) {
                interfaceC207586164v.LJIIIZ(this.E, list.get(this.x));
            }
            this.D = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r7) {
        /*
            r6 = this;
            boolean r0 = r6.h
            r5 = 0
            if (r0 == 0) goto L5e
            boolean r0 = r6.F
            if (r0 == 0) goto Ld
            if (r7 != 0) goto Ld
            r6.F = r5
        Ld:
            boolean r0 = r6.F
            if (r0 == 0) goto L5e
        L11:
            androidx.constraintlayout.widget.ConstraintLayout r2 = r6.q
            r3 = 0
            if (r2 == 0) goto L2e
            int r0 = r6.u
            int r0 = r0 - r7
            r6.v = r0
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            boolean r0 = r1 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L5c
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            if (r1 == 0) goto L2b
            int r0 = r6.v
            r1.topMargin = r0
        L2b:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
        L2e:
            X.164B r4 = r6.p
            if (r4 == 0) goto Lac
            java.util.HashMap<java.lang.Integer, java.lang.ref.WeakReference<X.164o>> r0 = r4.q
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L3c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            java.lang.Object r1 = r0.get()
            X.164o r1 = (X.AbstractC207579164o) r1
            if (r1 == 0) goto L3c
            int r0 = r4.p
            r1.o2(r7, r0)
            goto L3c
        L5c:
            r1 = r3
            goto L2b
        L5e:
            if (r7 > 0) goto L64
            int r0 = r6.f8048m
            if (r0 != 0) goto L11
        L64:
            return
        L65:
            int r0 = r4.e
            int r0 = r0 - r7
            r4.k = r0
            r4.l = r7
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r4.s
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = X.C1906080zal.LIZLLL(r0)
            int r0 = r0 + 12
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "height"
            r2.put(r0, r1)
            int r0 = r4.p
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "style_mode"
            r2.put(r0, r1)
            java.lang.String r1 = "session_id"
            java.lang.String r0 = r4.h
            r2.put(r1, r0)
            java.lang.String r1 = "tab_id"
            java.lang.String r0 = r4.o
            r2.put(r1, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.String r0 = "should_reset"
            r2.put(r0, r1)
            java.lang.String r2 = r4.h
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r4.s
            java.lang.String r0 = "poi_header"
            X.C1508910pGA.LJ(r1, r2, r0)
        Lac:
            android.widget.RelativeLayout r0 = r6.f8049t
            if (r0 == 0) goto Lc3
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            if (r3 == 0) goto Lc3
            int r0 = r6.v
            float r1 = (float) r0
            r0 = 47
            float r0 = X.C1299110jnm.LIZ(r0)
            float r1 = r1 + r0
            int r0 = (int) r1
            r3.height = r0
        Lc3:
            android.widget.RelativeLayout r0 = r6.f8049t
            if (r0 == 0) goto Lca
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r3)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.newdetail.widget.contentplayer.PoiContentPlayerView.LJ(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.164q] */
    public PoiContentPlayerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.f8048m = 2;
        this.w = -1;
        this.z = new LinkedHashSet();
        this.E = "pull_down";
        this.G = new ArrayList();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2d3a, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.txc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.poi_content_player_tags)");
        this.n = (TripPoiHeadTagsWidget) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e6i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.content_view_pager)");
        this.o = (ViewPager2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.q = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e5w);
        this.r = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e6g);
        this.f8049t = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e6h);
        HorizontalOverScrollLayout horizontalOverScrollLayout = (HorizontalOverScrollLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e5t);
        this.s = horizontalOverScrollLayout;
        if (horizontalOverScrollLayout != null) {
            horizontalOverScrollLayout.setMaxOverScrollDistance(150);
        }
        this.H = new AObserverS271S0100000_42(this, 35);
        this.I = new AObserverS271S0100000_42(this, 36);
        this.f8047J = new InterfaceC20645715jo() { // from class: X.164q
            @Override // X.InterfaceC20645715jo
            public final void LIZIZ(List<String> tabs) {
                Intrinsics.checkNotNullParameter(tabs, "tabs");
            }

            @Override // X.InterfaceC20645715jo
            public final void LIZ() {
                InterfaceC207586164v interfaceC207586164v;
                PoiContentPlayerView poiContentPlayerView = this.LIZ;
                List<C20646115js> list = poiContentPlayerView.l;
                if (list != null && (interfaceC207586164v = poiContentPlayerView.y) != null) {
                    interfaceC207586164v.LJFF(poiContentPlayerView.w, list);
                }
            }

            @Override // X.InterfaceC20645715jo
            public final void LIZJ() {
                InterfaceC207586164v interfaceC207586164v;
                PoiContentPlayerView poiContentPlayerView = this.LIZ;
                if (poiContentPlayerView.B) {
                    return;
                }
                poiContentPlayerView.B = true;
                List<C20646115js> list = poiContentPlayerView.l;
                if (list != null && (interfaceC207586164v = poiContentPlayerView.y) != null) {
                    interfaceC207586164v.LJ(poiContentPlayerView.w, list);
                }
            }

            @Override // X.InterfaceC20645715jo
            public final void LJ(boolean z, boolean z2) {
                InterfaceC207586164v interfaceC207586164v;
                C164B c164b = this.LIZ.p;
                if (c164b != null) {
                    c164b.LLLLIL(z);
                }
                PoiContentPlayerView poiContentPlayerView = this.LIZ;
                List<C20646115js> list = poiContentPlayerView.l;
                if (list != null && (interfaceC207586164v = poiContentPlayerView.y) != null) {
                    interfaceC207586164v.LIZLLL(poiContentPlayerView.w, list, z, z2);
                }
            }

            @Override // X.InterfaceC20645715jo
            public final void LIZLLL(int i, int i2, List list) {
                InterfaceC207586164v interfaceC207586164v;
                PoiContentPlayerView poiContentPlayerView = this.LIZ;
                poiContentPlayerView.E = "click";
                poiContentPlayerView.o.setCurrentItem(i2, false);
                PoiContentPlayerView poiContentPlayerView2 = this.LIZ;
                List<C20646115js> list2 = poiContentPlayerView2.l;
                if (list2 != null && (interfaceC207586164v = poiContentPlayerView2.y) != null) {
                    interfaceC207586164v.LIZJ(i2, list2);
                }
                final PoiContentPlayerView poiContentPlayerView3 = this.LIZ;
                if (poiContentPlayerView3.x != i2) {
                    poiContentPlayerView3.x = i2;
                    TimonTransmit.android_view_View_post(poiContentPlayerView3, new Runnable() { // from class: X.164r
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW;
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW2;
                            CustomBottomBehavior customBottomBehavior;
                            AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW3;
                            int i3;
                            CustomBottomBehavior customBottomBehavior2;
                            DitoViewModel ditoViewModel;
                            DitoFragment ditoFragment;
                            DitoViewModel ditoViewModel2;
                            DitoFragment ditoFragment2;
                            BounceExpandBehavior bounceExpandBehavior;
                            DitoViewModel ditoViewModel3;
                            DitoFragment ditoFragment3;
                            BaseDitoView<?> baseDitoView = poiContentPlayerView3.i;
                            HeadUnfoldState headUnfoldState = null;
                            if (baseDitoView != null && (ditoViewModel3 = baseDitoView.getDitoViewModel()) != null && (ditoFragment3 = ditoViewModel3.a) != null) {
                                abstractInteractBehaviorGW = ditoFragment3.gW();
                            } else {
                                abstractInteractBehaviorGW = null;
                            }
                            if ((abstractInteractBehaviorGW instanceof BounceExpandBehavior) && (bounceExpandBehavior = (BounceExpandBehavior) abstractInteractBehaviorGW) != null) {
                                bounceExpandBehavior.LJIILL();
                            }
                            BaseDitoView<?> baseDitoView2 = poiContentPlayerView3.i;
                            if (baseDitoView2 != null && (ditoViewModel2 = baseDitoView2.getDitoViewModel()) != null && (ditoFragment2 = ditoViewModel2.a) != null) {
                                abstractInteractBehaviorGW2 = ditoFragment2.gW();
                            } else {
                                abstractInteractBehaviorGW2 = null;
                            }
                            if ((abstractInteractBehaviorGW2 instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW2) != null) {
                                PoiContentPlayerView poiContentPlayerView4 = poiContentPlayerView3;
                                HeadUnfoldState headUnfoldState2 = customBottomBehavior.B;
                                HeadUnfoldState headUnfoldState3 = HeadUnfoldState.STATE_HEAD_UNFOLD;
                                if (headUnfoldState2 != headUnfoldState3) {
                                    poiContentPlayerView4.F = true;
                                    BaseDitoView<?> baseDitoView3 = poiContentPlayerView4.i;
                                    if (baseDitoView3 != null && (ditoViewModel = baseDitoView3.getDitoViewModel()) != null && (ditoFragment = ditoViewModel.a) != null) {
                                        abstractInteractBehaviorGW3 = ditoFragment.gW();
                                    } else {
                                        abstractInteractBehaviorGW3 = null;
                                    }
                                    if ((abstractInteractBehaviorGW3 instanceof CustomBottomBehavior) && (customBottomBehavior2 = (CustomBottomBehavior) abstractInteractBehaviorGW3) != null) {
                                        headUnfoldState = customBottomBehavior2.B;
                                    }
                                    if (headUnfoldState == headUnfoldState3) {
                                        i3 = 9;
                                    } else {
                                        i3 = 6;
                                    }
                                    poiContentPlayerView4.LIZIZ(Integer.valueOf(i3));
                                    customBottomBehavior.LJIILL();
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

    public final void LJII(final BaseDitoView ditoView, boolean z, int i, int i2, final List tabList, List subTabList, String str, String sessionId, final InterfaceC207586164v interfaceC207586164v) {
        int i3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        CustomBottomBehavior customBottomBehavior;
        String str2 = str;
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(subTabList, "subTabList");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.y = interfaceC207586164v;
        this.l = tabList;
        this.j = i;
        this.i = ditoView;
        this.h = z;
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 12.0f);
        if (this.f8048m == 2) {
            i3 = i2 + iDip2Px;
        } else {
            i3 = i + iDip2Px;
        }
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams4);
        }
        if (this.p == null) {
            int i4 = this.f8048m;
            if (str2 == null) {
                str2 = "";
            }
            this.p = new C164B(ditoView, z, i4, i, i2, str2, sessionId, subTabList, getContentClickCallback());
        }
        int size = tabList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((ArrayList) this.G).add(0);
        }
        C164B c164b = this.p;
        if (c164b != null) {
            List<Integer> showTypeList = this.G;
            Intrinsics.checkNotNullParameter(showTypeList, "showTypeList");
            c164b.f4232m = tabList;
            c164b.r = showTypeList;
        }
        this.o.setAdapter(this.p);
        this.o.setNestedScrollingEnabled(true);
        ViewPager2 viewPager2 = this.o;
        int childCount = viewPager2.getChildCount();
        int i6 = 0;
        while (true) {
            layoutParams = null;
            if (i6 >= childCount) {
                break;
            }
            View childAt = viewPager2.getChildAt(i6);
            if (childAt instanceof RecyclerView) {
                ((RecyclerView) childAt).setItemAnimator(null);
            }
            i6++;
        }
        this.o.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.164l
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i7) {
                PoiContentPlayerView poiContentPlayerView;
                int i8;
                CustomBottomBehavior customBottomBehavior2;
                int i9;
                CustomBottomBehavior customBottomBehavior3;
                BounceExpandBehavior bounceExpandBehavior;
                super.onPageScrollStateChanged(i7);
                if (i7 == 0 && (i8 = (poiContentPlayerView = this).w) != -1) {
                    if (poiContentPlayerView.x != i8) {
                        poiContentPlayerView.x = i8;
                        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = ditoView.getDitoViewModel().a.gW();
                        HeadUnfoldState headUnfoldState = null;
                        if ((abstractInteractBehaviorGW instanceof BounceExpandBehavior) && (bounceExpandBehavior = (BounceExpandBehavior) abstractInteractBehaviorGW) != null) {
                            bounceExpandBehavior.LJIILL();
                        }
                        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW2 = ditoView.getDitoViewModel().a.gW();
                        if ((abstractInteractBehaviorGW2 instanceof CustomBottomBehavior) && (customBottomBehavior2 = (CustomBottomBehavior) abstractInteractBehaviorGW2) != null) {
                            PoiContentPlayerView poiContentPlayerView2 = this;
                            BaseDitoView<?> baseDitoView = ditoView;
                            HeadUnfoldState headUnfoldState2 = customBottomBehavior2.B;
                            HeadUnfoldState headUnfoldState3 = HeadUnfoldState.STATE_HEAD_UNFOLD;
                            if (headUnfoldState2 != headUnfoldState3) {
                                poiContentPlayerView2.F = true;
                                AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW3 = baseDitoView.getDitoViewModel().a.gW();
                                if ((abstractInteractBehaviorGW3 instanceof CustomBottomBehavior) && (customBottomBehavior3 = (CustomBottomBehavior) abstractInteractBehaviorGW3) != null) {
                                    headUnfoldState = customBottomBehavior3.B;
                                }
                                if (headUnfoldState == headUnfoldState3) {
                                    i9 = 9;
                                } else {
                                    i9 = 6;
                                }
                                poiContentPlayerView2.LIZIZ(Integer.valueOf(i9));
                                customBottomBehavior2.LJIILL();
                            }
                        }
                    }
                    PoiContentPlayerView poiContentPlayerView3 = this;
                    if (!poiContentPlayerView3.D) {
                        if (!Intrinsics.areEqual(poiContentPlayerView3.E, "click")) {
                            this.E = "slide";
                        }
                        InterfaceC207586164v interfaceC207586164v2 = interfaceC207586164v;
                        if (interfaceC207586164v2 != null) {
                            PoiContentPlayerView poiContentPlayerView4 = this;
                            interfaceC207586164v2.LJIIIZ(poiContentPlayerView4.E, tabList.get(poiContentPlayerView4.x));
                        }
                        this.D = true;
                    }
                }
                PoiContentPlayerView poiContentPlayerView5 = this;
                if (!poiContentPlayerView5.C) {
                    InterfaceC207586164v interfaceC207586164v3 = interfaceC207586164v;
                    if (interfaceC207586164v3 != null) {
                        interfaceC207586164v3.LJI(poiContentPlayerView5.w, tabList);
                    }
                    this.C = true;
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i7) {
                boolean z2;
                AbstractC207579164o abstractC207579164o;
                AbstractC207579164o abstractC207579164o2;
                String strLIZJ;
                AnonymousClass1649 anonymousClass1649;
                C20646115js c20646115js;
                AbstractC207579164o abstractC207579164o3;
                List<PoiPhoto> listLIZLLL;
                PoiPhoto poiPhoto;
                super.onPageSelected(i7);
                AnonymousClass1645 anonymousClass1645LIZIZ = tabList.get(i7).LIZIZ();
                if (anonymousClass1645LIZIZ != null && (listLIZLLL = anonymousClass1645LIZIZ.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(tabList.get(i7).LJIIIIZZ)) != null && poiPhoto.mediaType == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.n.setMuteViewVisible(z2);
                this.n.setCurrentTabIndex(i7);
                PoiContentPlayerView poiContentPlayerView = this;
                int i8 = poiContentPlayerView.w;
                if (i8 != i7) {
                    C164B c164b2 = poiContentPlayerView.p;
                    if (c164b2 != null) {
                        if (i8 == i7) {
                            WeakReference<AbstractC207579164o> weakReference = c164b2.q.get(Integer.valueOf(i7));
                            if (weakReference != null && (abstractC207579164o3 = weakReference.get()) != null) {
                                abstractC207579164o3.a = 0;
                                abstractC207579164o3.LJJIZ();
                            }
                        } else {
                            WeakReference<AbstractC207579164o> weakReference2 = c164b2.q.get(Integer.valueOf(i8));
                            if (weakReference2 != null && (abstractC207579164o2 = weakReference2.get()) != null) {
                                abstractC207579164o2.a = 1;
                                abstractC207579164o2.k2();
                            }
                            WeakReference<AbstractC207579164o> weakReference3 = c164b2.q.get(Integer.valueOf(i7));
                            if (weakReference3 != null && (abstractC207579164o = weakReference3.get()) != null) {
                                abstractC207579164o.a = 0;
                                abstractC207579164o.LJJIZ();
                            }
                        }
                        List<C20646115js> list = c164b2.f4232m;
                        if (list == null || (c20646115js = list.get(i7)) == null || (strLIZJ = c20646115js.LIZJ()) == null) {
                            strLIZJ = "";
                        }
                        c164b2.o = strLIZJ;
                        Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c164b2.q.entrySet().iterator();
                        while (it.hasNext()) {
                            AbstractC207579164o abstractC207579164o4 = it.next().getValue().get();
                            if ((abstractC207579164o4 instanceof AnonymousClass1649) && (anonymousClass1649 = (AnonymousClass1649) abstractC207579164o4) != null) {
                                String tabId = c164b2.o;
                                Intrinsics.checkNotNullParameter(tabId, "tabId");
                                anonymousClass1649.f4231m = tabId;
                            }
                        }
                    }
                    this.w = i7;
                }
                this.LJIIIIZZ(false);
                if (!this.z.contains(Integer.valueOf(i7))) {
                    this.z.add(Integer.valueOf(i7));
                    InterfaceC207586164v interfaceC207586164v2 = interfaceC207586164v;
                    if (interfaceC207586164v2 != null) {
                        interfaceC207586164v2.LJIIIIZZ(tabList.get(i7));
                    }
                }
            }
        });
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load("https://lf3-static.bytednsdoc.com/obj/eden-cn/fvyeh7pflpxbvg/ic_bounce_goto.png");
        lightenImageRequestBuilderLoad.into(this.r);
        lightenImageRequestBuilderLoad.display();
        this.k = C305480BrT.LIZJ() + ((int) UIUtils.dip2Px(getContext(), 8.0f));
        HorizontalOverScrollLayout horizontalOverScrollLayout = this.s;
        if (horizontalOverScrollLayout != null) {
            horizontalOverScrollLayout.setListener(new InterfaceC1228440hxn() { // from class: X.164x
                @Override // X.InterfaceC1228440hxn
                public final void LIZ() {
                    InterfaceC207586164v interfaceC207586164v2 = interfaceC207586164v;
                    if (interfaceC207586164v2 != null) {
                        interfaceC207586164v2.LIZ();
                    }
                }

                @Override // X.InterfaceC1228440hxn
                public final void LIZIZ(int i7) {
                    SmartImageView smartImageView = this.LIZ.r;
                    if (smartImageView != null) {
                        ViewCompat.offsetLeftAndRight(smartImageView, (this.LIZ.k + i7) - smartImageView.getLeft());
                    }
                }
            });
        }
        this.n.setVisibility(0);
        this.n.setShowAlbumText(true);
        ConstraintLayout constraintLayout = this.q;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams5 = this.n.getLayoutParams();
        if (layoutParams5 instanceof ConstraintLayout.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5;
        } else {
            marginLayoutParams = null;
        }
        if (PoiBigFontExperiment.LIZ()) {
            if (marginLayoutParams != null) {
                marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        } else if (marginLayoutParams != null) {
            marginLayoutParams.height = (int) C1299110jnm.LIZ(48);
        }
        ConstraintLayout constraintLayout2 = this.q;
        if (constraintLayout2 != null) {
            layoutParams2 = constraintLayout2.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
            if (layoutParams3 != null) {
                layoutParams3.topMargin = this.v;
            }
        } else {
            layoutParams3 = null;
        }
        ConstraintLayout constraintLayout3 = this.q;
        if (constraintLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, layoutParams3);
        }
        this.n.setContainerBackground(R.drawable.__res_0x7f084cd2);
        LJIIIIZZ(true);
        RelativeLayout relativeLayout = this.f8049t;
        if (relativeLayout != null && (layoutParams = relativeLayout.getLayoutParams()) != null) {
            layoutParams.height = (int) (this.v + C1299110jnm.LIZ(47));
        }
        RelativeLayout relativeLayout2 = this.f8049t;
        if (relativeLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, layoutParams);
        }
        int iDip2Px2 = (i - ((int) UIUtils.dip2Px(getContext(), 47.0f))) + iDip2Px;
        this.u = iDip2Px2;
        this.v = iDip2Px2;
        if (!z && !this.A) {
            if (interfaceC207586164v != null) {
                interfaceC207586164v.LIZIZ(tabList);
            }
            this.A = true;
        }
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = ditoView.getDitoViewModel().a.gW();
        if ((abstractInteractBehaviorGW instanceof CustomBottomBehavior) && (customBottomBehavior = (CustomBottomBehavior) abstractInteractBehaviorGW) != null) {
            customBottomBehavior.W = new C165D() { // from class: X.164p
                @Override // X.C165D
                public final void LIZ(HeadUnfoldState oldState, HeadUnfoldState newState) {
                    AnonymousClass1649 anonymousClass1649;
                    Intrinsics.checkNotNullParameter(oldState, "oldState");
                    Intrinsics.checkNotNullParameter(newState, "newState");
                    if (oldState == HeadUnfoldState.STATE_HEAD_TRANSITION && newState == HeadUnfoldState.STATE_HEAD_FOLD) {
                        C164B c164b2 = this.LIZ.p;
                        if (c164b2 != null) {
                            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c164b2.q.entrySet().iterator();
                            while (it.hasNext()) {
                                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                                if ((abstractC207579164o instanceof AnonymousClass1649) && (anonymousClass1649 = (AnonymousClass1649) abstractC207579164o) != null) {
                                    anonymousClass1649.n = true;
                                }
                            }
                        }
                        PoiContentPlayerView poiContentPlayerView = this.LIZ;
                        poiContentPlayerView.x = 0;
                        poiContentPlayerView.o.setCurrentItem(0, false);
                    }
                }
            };
        }
        DitoDataCenter ditoDataCenter = ditoView.getDitoViewModel().g;
        ditoDataCenter.LJJJJZI(1, "poi_header_content_change").observe(ditoView, this.H);
        ditoDataCenter.LJJJJZI(1, "poi_header_content_muted_change").observe(ditoView, this.I);
        ditoDataCenter.LJJJJZI(1, "poi_detail_fmp_complete").observe(ditoView, new Observer() { // from class: X.164u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.a.o.setOffscreenPageLimit(tabList.size());
            }
        });
    }
}
