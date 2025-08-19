package com.bytedance.locallife.poi.newdetail.widget.trip;

import X.AbstractC207579164o;
import X.AnonymousClass1654;
import X.C028N;
import X.C09FK;
import X.C0WEP;
import X.C0WP2;
import X.C0XNL;
import X.C1299110jnm;
import X.C1670706Zi;
import X.C1905550zZu;
import X.C20646115js;
import X.InterfaceC20645715jo;
import X.RunnableC207584164t;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.experiment.PoiBigFontExperiment;
import com.bytedance.locallife.poi.experiment.PoiHeadWidgetOnLayoutExperiment;
import com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadGuideWidget;
import com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadTagsWidget;
import com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dito.poi.player.ui.HorizontalOverScrollLayout;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.poi.model.HeadVideoStrict;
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
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class TripPoiHeadWidget extends C1670706Zi {
    public final FrameLayout A;
    public final DuxTextView B;
    public final ImageView C;
    public final View D;
    public Integer E;
    public HeadVideoStrict F;
    public final LinearLayout G;
    public AnonymousClass1654 H;
    public final RunnableC207584164t H0;
    public InterfaceC20645715jo I;

    /* renamed from: J, reason: collision with root package name */
    public String f8055J;
    public final List<Integer> K;
    public final Paint L;
    public int M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f8056O;
    public boolean P;
    public boolean Q;
    public final List<PoiPhoto> R;
    public final Set<Integer> S;
    public final List<String> T;
    public final List<Integer> U;
    public final List<Integer> V;
    public int W;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8057m;
    public int n;
    public int o;
    public int p;
    public final HorizontalOverScrollLayout q;
    public final ViewPager2 r;
    public C0WP2 s;

    /* renamed from: t, reason: collision with root package name */
    public final SmartImageView f8058t;
    public int u;
    public TripPoiHeadTagsWidget v;
    public final TripPoiHeadTagsWidget w;
    public final TripPoiHeadTagsWidget x;
    public final ConstraintLayout y;
    public final RelativeLayout z;

    public final boolean getHeadImageTagOpt() {
        return this.h;
    }

    public final int getPageTopOffset() {
        return this.n;
    }

    public final boolean getShowAlbumText() {
        return this.i;
    }

    public final void LIZIZ() {
        this.P = false;
        ViewPager2 viewPager2 = this.r;
        if (viewPager2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewPager2, this.H0);
        }
    }

    public final void LIZLLL() {
        C0WP2 c0wp2 = this.s;
        if (c0wp2 != null) {
            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c0wp2.k.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                if (abstractC207579164o != null) {
                    abstractC207579164o.l2();
                }
            }
        }
        TripPoiHeadTagsWidget tripPoiHeadTagsWidget = this.v;
        if (tripPoiHeadTagsWidget != null) {
            tripPoiHeadTagsWidget.LIZIZ();
        }
    }

    public final void LJFF() {
        C0WP2 c0wp2 = this.s;
        if (c0wp2 != null) {
            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c0wp2.k.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                if (abstractC207579164o != null) {
                    abstractC207579164o.p2();
                }
            }
        }
    }

    public final void LJIIIIZZ() {
        if (!this.R.isEmpty()) {
            if ((((PoiPhoto) ((ArrayList) this.R).get(0)).mediaType == 0 || !NetworkUtils.isWifi(getContext())) && this.P) {
                this.P = false;
                ViewPager2 viewPager2 = this.r;
                if (viewPager2 != null) {
                    TimonTransmit.android_view_View_postDelayed(viewPager2, this.H0, PageSessionHandleDelay.DEFAULT);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0WP2 c0wp2 = this.s;
        if (c0wp2 != null) {
            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c0wp2.k.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                if (abstractC207579164o != null) {
                    abstractC207579164o.onDestroy();
                }
            }
        }
        LIZIZ();
    }

    public final void LJ() {
        C0WP2 c0wp2 = this.s;
        if (c0wp2 != null) {
            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c0wp2.k.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                if (abstractC207579164o != null) {
                    abstractC207579164o.m2();
                }
            }
        }
        TripPoiHeadTagsWidget tripPoiHeadTagsWidget = this.v;
        if (tripPoiHeadTagsWidget != null) {
            boolean z = HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", "poi_head_video_play_mute_status", true);
            tripPoiHeadTagsWidget.v = z;
            tripPoiHeadTagsWidget.setVideoMuteRes(z);
        }
    }

    public final void LJI() {
        HeadVideoStrict headVideoStrict;
        String entryDesc;
        AnonymousClass1654 anonymousClass1654;
        C0WP2 c0wp2 = this.s;
        if (c0wp2 != null) {
            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c0wp2.k.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                if (abstractC207579164o != null) {
                    abstractC207579164o.q2();
                }
            }
        }
        if (this.f8056O) {
            return;
        }
        this.f8056O = true;
        if (this.j) {
            InterfaceC20645715jo interfaceC20645715jo = this.I;
            if (interfaceC20645715jo != null) {
                interfaceC20645715jo.LIZIZ(this.T);
            }
            if (((ArrayList) this.R).size() > 0) {
                this.S.add(0);
                AnonymousClass1654 anonymousClass16542 = this.H;
                if (anonymousClass16542 != null) {
                    anonymousClass16542.LJ(0, (PoiPhoto) ((ArrayList) this.R).get(0));
                }
            }
            LJIIIIZZ();
            Integer num = this.E;
            if (num != null && num.intValue() == 1 && (headVideoStrict = this.F) != null && (entryDesc = headVideoStrict.getEntryDesc()) != null && C028N.LIZ(entryDesc) && (anonymousClass1654 = this.H) != null) {
                anonymousClass1654.LIZJ();
                return;
            }
            return;
        }
        if (this.k != 2) {
            return;
        }
        if (HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", "first_enter_head_image", false)) {
            LJIIIIZZ();
        } else {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.164s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final TripPoiHeadWidget tripPoiHeadWidget = this.a;
                    int i = tripPoiHeadWidget.n;
                    tripPoiHeadWidget.getClass();
                    if (!HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", "first_enter_head_image", false)) {
                        HostServiceUtilsKt.LJJJJZ().LIZIZ("poi_repo", "first_enter_head_image", true);
                        Context context = tripPoiHeadWidget.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        TripPoiHeadGuideWidget tripPoiHeadGuideWidget = new TripPoiHeadGuideWidget(context, i);
                        tripPoiHeadGuideWidget.setOnGuideEndListener(new C08MD() { // from class: X.164y
                            @Override // X.C08MD
                            public final void LIZ() {
                                TripPoiHeadWidget tripPoiHeadWidget2 = tripPoiHeadWidget;
                                ViewPager2 viewPager2 = tripPoiHeadWidget2.r;
                                if (viewPager2 != null) {
                                    TimonTransmit.android_view_View_postDelayed(viewPager2, tripPoiHeadWidget2.H0, PageSessionHandleDelay.DEFAULT);
                                }
                            }
                        });
                        FrameLayout frameLayout = tripPoiHeadWidget.A;
                        if (frameLayout != null) {
                            frameLayout.addView(tripPoiHeadGuideWidget);
                        }
                        FrameLayout frameLayout2 = tripPoiHeadWidget.A;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(0);
                        }
                    }
                }
            });
        }
    }

    public final void LJIIIZ() {
        Object layoutParams;
        HeadVideoStrict headVideoStrict;
        String entryDesc;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams3;
        FrameLayout.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams6;
        String entryDesc2;
        Integer num = this.E;
        int iMeasureText = 0;
        FrameLayout.LayoutParams layoutParams7 = null;
        LinearLayout.LayoutParams layoutParams8 = null;
        if (num != null && num.intValue() == 1 && (headVideoStrict = this.F) != null && (entryDesc = headVideoStrict.getEntryDesc()) != null && C028N.LIZ(entryDesc)) {
            this.v = this.x;
            ConstraintLayout constraintLayout = this.y;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget = this.v;
            if (tripPoiHeadTagsWidget != null) {
                layoutParams2 = tripPoiHeadTagsWidget.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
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
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget2 = this.v;
            if (tripPoiHeadTagsWidget2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tripPoiHeadTagsWidget2, marginLayoutParams);
            }
            ConstraintLayout constraintLayout2 = this.y;
            if (constraintLayout2 != null) {
                layoutParams3 = constraintLayout2.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            } else {
                layoutParams4 = null;
            }
            if (layoutParams4 != null) {
                layoutParams4.topMargin = this.p - ((int) C1299110jnm.LIZ(28));
            }
            ConstraintLayout constraintLayout3 = this.y;
            if (constraintLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, layoutParams4);
            }
            float fLIZ = C1299110jnm.LIZ(118);
            HeadVideoStrict headVideoStrict2 = this.F;
            if (headVideoStrict2 != null && (entryDesc2 = headVideoStrict2.getEntryDesc()) != null && entryDesc2.length() != 0) {
                this.L.setTextSize(UIUtils.sp2px(getContext(), 12) + 0.5f);
                iMeasureText = (int) this.L.measureText(entryDesc2);
            }
            float f = fLIZ + iMeasureText;
            RelativeLayout relativeLayout = this.z;
            if (relativeLayout != null) {
                layoutParams5 = relativeLayout.getLayoutParams();
            } else {
                layoutParams5 = null;
            }
            if (layoutParams5 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.width = (int) f;
                    marginLayoutParams2.topMargin = (int) C1299110jnm.LIZ(28);
                }
            } else {
                marginLayoutParams2 = null;
            }
            RelativeLayout relativeLayout2 = this.z;
            if (relativeLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, marginLayoutParams2);
            }
            View view = this.D;
            if (view != null) {
                layoutParams6 = view.getLayoutParams();
            } else {
                layoutParams6 = null;
            }
            if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams8 = (LinearLayout.LayoutParams) layoutParams6) != null) {
                layoutParams8.width = (int) (f - C1299110jnm.LIZ(56));
            }
            View view2 = this.D;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout4 = this.y;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        TripPoiHeadTagsWidget tripPoiHeadTagsWidget3 = this.w;
        this.v = tripPoiHeadTagsWidget3;
        if (tripPoiHeadTagsWidget3 != null) {
            tripPoiHeadTagsWidget3.setVisibility(0);
        }
        TripPoiHeadTagsWidget tripPoiHeadTagsWidget4 = this.v;
        if (tripPoiHeadTagsWidget4 != null) {
            layoutParams = tripPoiHeadTagsWidget4.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams7 = (FrameLayout.LayoutParams) layoutParams;
        }
        if (PoiBigFontExperiment.LIZ()) {
            if (layoutParams7 != null) {
                layoutParams7.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams7.topMargin = this.p;
            }
        } else if (layoutParams7 != null) {
            layoutParams7.height = (int) C1299110jnm.LIZ(20);
            layoutParams7.topMargin = this.p;
        }
        TripPoiHeadTagsWidget tripPoiHeadTagsWidget5 = this.v;
        if (tripPoiHeadTagsWidget5 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tripPoiHeadTagsWidget5, layoutParams7);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public final void setHeadImageTagOpt(boolean z) {
        this.h = z;
    }

    public final void setShowAlbumText(boolean z) {
        this.i = z;
    }

    public final void setPoiEnterId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f8055J = str;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.trip.TripPoiHeadWidget", "com_bytedance_locallife_poi_newdetail_widget_trip_TripPoiHeadWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.164t] */
    public TripPoiHeadWidget(Context context, AttributeSet attrs) {
        View childAt;
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.K = new ArrayList();
        this.L = new Paint();
        this.P = true;
        this.R = new ArrayList();
        this.S = new LinkedHashSet();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.H0 = new Runnable() { // from class: X.164t
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPager2 viewPager2;
                TripPoiHeadWidget tripPoiHeadWidget = this.a;
                if (tripPoiHeadWidget.W < ((ArrayList) tripPoiHeadWidget.V).size()) {
                    TripPoiHeadWidget tripPoiHeadWidget2 = this.a;
                    List<Integer> list = tripPoiHeadWidget2.V;
                    int i = tripPoiHeadWidget2.W;
                    tripPoiHeadWidget2.W = i + 1;
                    int iIntValue = ((Number) ((ArrayList) list).get(i)).intValue();
                    ViewPager2 viewPager22 = this.a.r;
                    if (viewPager22 != null) {
                        viewPager22.setCurrentItem(iIntValue, false);
                    }
                    TripPoiHeadWidget tripPoiHeadWidget3 = this.a;
                    if (tripPoiHeadWidget3.W < ((ArrayList) tripPoiHeadWidget3.V).size() && (viewPager2 = this.a.r) != null) {
                        TimonTransmit.android_view_View_postDelayed(viewPager2, this, PageSessionHandleDelay.DEFAULT);
                    }
                }
            }
        };
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2d5c, this);
        HorizontalOverScrollLayout horizontalOverScrollLayout = (HorizontalOverScrollLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07v_res_0x7f0ab0cb);
        this.q = horizontalOverScrollLayout;
        this.f8058t = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07__res_0x7f0ab0dc);
        ViewPager2 viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._070_res_0x7f0ab0d0);
        this.r = viewPager2;
        this.A = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07r_res_0x7f0ab0c7);
        if (viewPager2 != null) {
            childAt = viewPager2.getChildAt(0);
        } else {
            childAt = null;
        }
        boolean z = childAt instanceof RecyclerView;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(2);
        }
        this.w = (TripPoiHeadTagsWidget) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._071_res_0x7f0ab0d1);
        this.x = (TripPoiHeadTagsWidget) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._077_res_0x7f0ab0d7);
        this.z = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4da_res_0x7f0ac52f);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4db_res_0x7f0ac530);
        this.G = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.be_);
        this.y = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.exr);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0en_res_0x7f0aac1f);
        this.B = duxTextView;
        C09FK.LIZ(duxTextView, 12.0f);
        this.C = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nr3);
        if (horizontalOverScrollLayout != null) {
            horizontalOverScrollLayout.setMaxOverScrollDistance(150);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (((Number) PoiHeadWidgetOnLayoutExperiment.LIZ.getValue()).intValue() != 1) {
            LJIIIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [X.1653] */
    public final void LIZJ(String str, int i, Integer num, int i2, List list) {
        boolean z;
        InterfaceC20645715jo interfaceC20645715jo;
        String str2;
        if (list != null && num != null) {
            if (TextUtils.isEmpty(((PoiPhoto) list.get(0)).tabId)) {
                int iMin = Math.min(4, list.size());
                for (int i3 = 1; i3 < iMin; i3++) {
                    ((ArrayList) this.V).add(Integer.valueOf(i3));
                }
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((ArrayList) this.R).add(list.get(i4));
                ((ArrayList) this.K).add(0);
                if (i4 > 0) {
                    str2 = ((PoiPhoto) list.get(i4 - 1)).tabId;
                } else {
                    str2 = null;
                }
                if (!TextUtils.isEmpty(((PoiPhoto) list.get(i4)).tabName) && !TextUtils.equals(str2, ((PoiPhoto) list.get(i4)).tabId)) {
                    List<String> list2 = this.T;
                    String str3 = ((PoiPhoto) list.get(i4)).tabName;
                    Intrinsics.checkNotNull(str3);
                    ((ArrayList) list2).add(str3);
                    if (i4 > 0 && ((ArrayList) this.V).size() < 3) {
                        ((ArrayList) this.V).add(Integer.valueOf(i4));
                    }
                }
                ((ArrayList) this.U).add(Integer.valueOf(((ArrayList) this.T).size() - 1));
            }
            ((ArrayList) this.V).add(0);
            if (!this.j && (interfaceC20645715jo = this.I) != null) {
                interfaceC20645715jo.LIZIZ(this.T);
            }
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget = this.v;
            if (tripPoiHeadTagsWidget != null) {
                tripPoiHeadTagsWidget.setShowAlbumText(this.i);
            }
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget2 = this.v;
            if (tripPoiHeadTagsWidget2 != null) {
                tripPoiHeadTagsWidget2.setHeadImageTagOpt(this.h);
            }
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget3 = this.v;
            if (tripPoiHeadTagsWidget3 != null) {
                List<String> tags = this.T;
                int iIntValue = num.intValue();
                InterfaceC20645715jo interfaceC20645715jo2 = new InterfaceC20645715jo() { // from class: X.164D
                    @Override // X.InterfaceC20645715jo
                    public final void LIZIZ(List<String> tabs) {
                        Intrinsics.checkNotNullParameter(tabs, "tabs");
                    }

                    @Override // X.InterfaceC20645715jo
                    public final void LIZ() {
                        this.LIZ.LIZIZ();
                        InterfaceC20645715jo interfaceC20645715jo3 = this.LIZ.I;
                        if (interfaceC20645715jo3 != null) {
                            interfaceC20645715jo3.LIZ();
                        }
                    }

                    @Override // X.InterfaceC20645715jo
                    public final void LIZJ() {
                        this.LIZ.LIZIZ();
                        InterfaceC20645715jo interfaceC20645715jo3 = this.LIZ.I;
                        if (interfaceC20645715jo3 != null) {
                            interfaceC20645715jo3.LIZJ();
                        }
                    }

                    @Override // X.InterfaceC20645715jo
                    public final void LJ(boolean z2, boolean z3) {
                        C165V c165v;
                        C0WP2 c0wp2 = this.LIZ.s;
                        if (c0wp2 != null) {
                            Iterator<Map.Entry<Integer, WeakReference<AbstractC207579164o>>> it = c0wp2.k.entrySet().iterator();
                            while (it.hasNext()) {
                                AbstractC207579164o abstractC207579164o = it.next().getValue().get();
                                if ((abstractC207579164o instanceof C165V) && (c165v = (C165V) abstractC207579164o) != null) {
                                    c165v.h = z2;
                                    c165v.r.setMute(z2);
                                }
                            }
                        }
                        InterfaceC20645715jo interfaceC20645715jo3 = this.LIZ.I;
                        if (interfaceC20645715jo3 != null) {
                            interfaceC20645715jo3.LJ(z2, z3);
                        }
                    }

                    @Override // X.InterfaceC20645715jo
                    public final void LIZLLL(int i5, int i6, List list3) {
                        ViewPager2 viewPager2;
                        this.LIZ.LIZIZ();
                        if (i6 >= 0 && i6 < ((ArrayList) this.LIZ.T).size()) {
                            int iIndexOf = ((ArrayList) this.LIZ.U).indexOf(Integer.valueOf(i6));
                            if (iIndexOf >= 0 && (viewPager2 = this.LIZ.r) != null) {
                                viewPager2.setCurrentItem(iIndexOf, false);
                            }
                            InterfaceC20645715jo interfaceC20645715jo3 = this.LIZ.I;
                            if (interfaceC20645715jo3 != null) {
                                interfaceC20645715jo3.LIZLLL(i5, i6, list3);
                            }
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(tags, "tags");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tags, 10));
                Iterator it = ((ArrayList) tags).iterator();
                while (it.hasNext()) {
                    arrayList.add(new C20646115js((String) it.next(), null, null, 1, null, null, null, null, 1));
                }
                tripPoiHeadTagsWidget3.LIZLLL(arrayList, iIntValue, str, interfaceC20645715jo2, false);
            }
            int i5 = C1905550zZu.LIZ;
            if (C1905550zZu.LIZ(getContext()) >= 2) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.j;
            int i6 = this.k;
            String str4 = this.f8055J;
            if (str4 == null) {
                str4 = "";
            }
            C0WP2 c0wp2 = new C0WP2(z2, i6, z, i, i2, str4, this.H, new C0WEP() { // from class: X.1653
                @Override // X.C0WEP
                public final void LIZ() {
                    this.LIZ.LIZIZ();
                }

                @Override // X.C0WEP
                public final void LIZJ() {
                    this.LIZ.LIZIZ();
                }

                @Override // X.C0WEP
                public final void LIZIZ() {
                    TripPoiHeadWidget tripPoiHeadWidget = this.LIZ;
                    if (!tripPoiHeadWidget.N) {
                        tripPoiHeadWidget.N = true;
                        AnonymousClass1654 anonymousClass1654 = tripPoiHeadWidget.H;
                        if (anonymousClass1654 != null) {
                            anonymousClass1654.LIZIZ();
                        }
                    }
                }
            });
            this.s = c0wp2;
            List<PoiPhoto> itemList = this.R;
            List<Integer> showTypeList = this.K;
            Intrinsics.checkNotNullParameter(itemList, "itemList");
            Intrinsics.checkNotNullParameter(showTypeList, "showTypeList");
            c0wp2.i = itemList;
            c0wp2.j = showTypeList;
            ViewPager2 viewPager2 = this.r;
            if (viewPager2 != null) {
                viewPager2.setAdapter(this.s);
            }
        }
        ViewPager2 viewPager22 = this.r;
        if (viewPager22 != null) {
            viewPager22.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.164m
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrollStateChanged(int i7) {
                    ViewPager2 viewPager23;
                    super.onPageScrollStateChanged(i7);
                    TripPoiHeadWidget tripPoiHeadWidget = this.a;
                    if (tripPoiHeadWidget.M >= 0 && !tripPoiHeadWidget.Q && i7 == 1 && (viewPager23 = tripPoiHeadWidget.r) != null && !viewPager23.isFakeDragging()) {
                        TripPoiHeadWidget tripPoiHeadWidget2 = this.a;
                        tripPoiHeadWidget2.Q = true;
                        tripPoiHeadWidget2.LIZIZ();
                        TripPoiHeadWidget tripPoiHeadWidget3 = this.a;
                        AnonymousClass1654 anonymousClass1654 = tripPoiHeadWidget3.H;
                        if (anonymousClass1654 != null) {
                            int i8 = tripPoiHeadWidget3.M;
                            anonymousClass1654.LJI(i8, (PoiPhoto) ((ArrayList) tripPoiHeadWidget3.R).get(i8));
                        }
                    }
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i7) {
                    TripPoiHeadTagsWidget tripPoiHeadTagsWidget4;
                    AbstractC207579164o abstractC207579164o;
                    AbstractC207579164o abstractC207579164o2;
                    AbstractC207579164o abstractC207579164o3;
                    if (i7 >= 0 && i7 < ((ArrayList) this.a.R).size()) {
                        TripPoiHeadWidget tripPoiHeadWidget = this.a;
                        C0WP2 c0wp22 = tripPoiHeadWidget.s;
                        boolean z3 = true;
                        if (c0wp22 != null) {
                            int i8 = tripPoiHeadWidget.M;
                            if (i8 == i7) {
                                WeakReference<AbstractC207579164o> weakReference = c0wp22.k.get(Integer.valueOf(i7));
                                if (weakReference != null && (abstractC207579164o3 = weakReference.get()) != null) {
                                    abstractC207579164o3.a = 0;
                                    abstractC207579164o3.LJJIZ();
                                }
                            } else {
                                WeakReference<AbstractC207579164o> weakReference2 = c0wp22.k.get(Integer.valueOf(i8));
                                if (weakReference2 != null && (abstractC207579164o2 = weakReference2.get()) != null) {
                                    abstractC207579164o2.a = 1;
                                    abstractC207579164o2.k2();
                                }
                                WeakReference<AbstractC207579164o> weakReference3 = c0wp22.k.get(Integer.valueOf(i7));
                                if (weakReference3 != null && (abstractC207579164o = weakReference3.get()) != null) {
                                    abstractC207579164o.a = 0;
                                    abstractC207579164o.LJJIZ();
                                }
                            }
                        }
                        TripPoiHeadWidget tripPoiHeadWidget2 = this.a;
                        tripPoiHeadWidget2.M = i7;
                        TripPoiHeadTagsWidget tripPoiHeadTagsWidget5 = tripPoiHeadWidget2.v;
                        if (tripPoiHeadTagsWidget5 != null) {
                            tripPoiHeadTagsWidget5.setCurrentPictureIndex(i7);
                        }
                        int iIntValue2 = ((Number) ((ArrayList) this.a.U).get(i7)).intValue();
                        if (iIntValue2 >= 0 && (tripPoiHeadTagsWidget4 = this.a.v) != null) {
                            tripPoiHeadTagsWidget4.setCurrentTabIndex(iIntValue2);
                        }
                        if (((PoiPhoto) ((ArrayList) this.a.R).get(i7)).mediaType != 1) {
                            z3 = false;
                        }
                        TripPoiHeadTagsWidget tripPoiHeadTagsWidget6 = this.a.v;
                        if (tripPoiHeadTagsWidget6 != null) {
                            tripPoiHeadTagsWidget6.setMuteViewVisible(z3);
                        }
                        TripPoiHeadWidget tripPoiHeadWidget3 = this.a;
                        if ((!tripPoiHeadWidget3.j || tripPoiHeadWidget3.f8056O) && !tripPoiHeadWidget3.S.contains(Integer.valueOf(i7))) {
                            this.a.S.add(Integer.valueOf(i7));
                            TripPoiHeadWidget tripPoiHeadWidget4 = this.a;
                            AnonymousClass1654 anonymousClass1654 = tripPoiHeadWidget4.H;
                            if (anonymousClass1654 != null) {
                                anonymousClass1654.LJ(i7, (PoiPhoto) ((ArrayList) tripPoiHeadWidget4.R).get(i7));
                            }
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(boolean r21, int r22, int r23, java.util.List<? extends com.ss.android.ugc.aweme.poi.model.PoiPhoto> r24, java.lang.Integer r25, com.ss.android.ugc.aweme.poi.model.HeadVideoStrict r26, java.lang.Integer r27, X.AnonymousClass1654 r28, X.InterfaceC20645715jo r29) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadWidget.LJII(boolean, int, int, java.util.List, java.lang.Integer, com.ss.android.ugc.aweme.poi.model.HeadVideoStrict, java.lang.Integer, X.1654, X.15jo):void");
    }
}
