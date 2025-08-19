package com.ss.android.ugc.aweme.newdetail.widget.trip;

import X.AnonymousClass0979;
import X.C041T;
import X.C085A;
import X.C08RD;
import X.C0BIF;
import X.C0WEO;
import X.C0WP0;
import X.C0XNL;
import X.C1111404Gf;
import X.C164E;
import X.C164Y;
import X.C1670206Zd;
import X.C1913180zmD;
import X.C20646215jt;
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
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dito.poi.player.ui.HorizontalOverScrollLayout;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.newdetail.widget.trip.TripPoiHeadGuideWidget;
import com.ss.android.ugc.aweme.newdetail.widget.trip.TripPoiHeadTagsWidget;
import com.ss.android.ugc.aweme.newdetail.widget.trip.TripPoiHeadWidget;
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
public final class TripPoiHeadWidget extends C1670206Zd {
    public HeadVideoStrict A;
    public final LinearLayout B;
    public C164Y C;
    public C0BIF D;
    public String E;
    public final List<Integer> F;
    public final Paint G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11444J;
    public boolean K;
    public boolean L;
    public final List<PoiPhoto> M;
    public final Set<Integer> N;

    /* renamed from: O, reason: collision with root package name */
    public final List<String> f11445O;
    public final List<Integer> P;
    public final List<Integer> Q;
    public int R;
    public final C08RD S;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final HorizontalOverScrollLayout f11446m;
    public final ViewPager2 n;
    public C0WP0 o;
    public final SmartImageView p;
    public int q;
    public TripPoiHeadTagsWidget r;
    public final TripPoiHeadTagsWidget s;

    /* renamed from: t, reason: collision with root package name */
    public final TripPoiHeadTagsWidget f11447t;
    public final ConstraintLayout u;
    public final RelativeLayout v;
    public final FrameLayout w;
    public final DmtTextView x;
    public final View y;
    public Integer z;

    public final boolean getHeadImageTagOpt() {
        return this.g;
    }

    public final int getPageTopOffset() {
        return this.k;
    }

    public final boolean getShowAlbumText() {
        return this.h;
    }

    public final void LIZIZ() {
        this.K = false;
        ViewPager2 viewPager2 = this.n;
        if (viewPager2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewPager2, this.S);
        }
    }

    public final void LIZLLL() {
        C0WP0 c0wp0 = this.o;
        if (c0wp0 != null) {
            Iterator<Map.Entry<Integer, WeakReference<C164E>>> it = c0wp0.k.entrySet().iterator();
            while (it.hasNext()) {
                C164E c164e = it.next().getValue().get();
                if (c164e != null) {
                    c164e.p2();
                }
            }
        }
    }

    public final void LJFF() {
        if (!this.M.isEmpty()) {
            if ((((PoiPhoto) ((ArrayList) this.M).get(0)).mediaType == 0 || !NetworkUtils.isWifi(getContext())) && this.K) {
                this.K = false;
                ViewPager2 viewPager2 = this.n;
                if (viewPager2 != null) {
                    TimonTransmit.android_view_View_postDelayed(viewPager2, this.S, PageSessionHandleDelay.DEFAULT);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0WP0 c0wp0 = this.o;
        if (c0wp0 != null) {
            Iterator<Map.Entry<Integer, WeakReference<C164E>>> it = c0wp0.k.entrySet().iterator();
            while (it.hasNext()) {
                C164E c164e = it.next().getValue().get();
                if (c164e != null) {
                    c164e.onDestroy();
                }
            }
        }
        LIZIZ();
    }

    public final void LJ() {
        HeadVideoStrict headVideoStrict;
        String entryDesc;
        C164Y c164y;
        C0WP0 c0wp0 = this.o;
        if (c0wp0 != null) {
            Iterator<Map.Entry<Integer, WeakReference<C164E>>> it = c0wp0.k.entrySet().iterator();
            while (it.hasNext()) {
                C164E c164e = it.next().getValue().get();
                if (c164e != null) {
                    c164e.q2();
                }
            }
        }
        if (this.f11444J) {
            return;
        }
        this.f11444J = true;
        if (this.i) {
            C0BIF c0bif = this.D;
            if (c0bif != null) {
                c0bif.LIZIZ(this.f11445O);
            }
            if (((ArrayList) this.M).size() > 0) {
                this.N.add(0);
                C164Y c164y2 = this.C;
                if (c164y2 != null) {
                    c164y2.LJ(0, (PoiPhoto) ((ArrayList) this.M).get(0));
                }
            }
            LJFF();
            Integer num = this.z;
            if (num != null && num.intValue() == 1 && (headVideoStrict = this.A) != null && (entryDesc = headVideoStrict.getEntryDesc()) != null && C041T.LIZ(entryDesc) && (c164y = this.C) != null) {
                c164y.LIZJ();
                return;
            }
            return;
        }
        if (this.j != 2) {
            return;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 1).getBoolean("first_enter_head_image", false)) {
            LJFF();
        } else {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.08RB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final TripPoiHeadWidget tripPoiHeadWidget = this.a;
                    int i = tripPoiHeadWidget.k;
                    tripPoiHeadWidget.getClass();
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 1).getBoolean("first_enter_head_image", false)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 1).storeBoolean("first_enter_head_image", true);
                        Context context = tripPoiHeadWidget.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        TripPoiHeadGuideWidget tripPoiHeadGuideWidget = new TripPoiHeadGuideWidget(context, i);
                        tripPoiHeadGuideWidget.setOnGuideEndListener(new C08MF() { // from class: X.08RC
                            @Override // X.C08MF
                            public final void LIZ() {
                                TripPoiHeadWidget tripPoiHeadWidget2 = tripPoiHeadWidget;
                                ViewPager2 viewPager2 = tripPoiHeadWidget2.n;
                                if (viewPager2 != null) {
                                    TimonTransmit.android_view_View_postDelayed(viewPager2, tripPoiHeadWidget2.S, PageSessionHandleDelay.DEFAULT);
                                }
                            }
                        });
                        FrameLayout frameLayout = tripPoiHeadWidget.w;
                        if (frameLayout != null) {
                            frameLayout.addView(tripPoiHeadGuideWidget);
                        }
                        FrameLayout frameLayout2 = tripPoiHeadWidget.w;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(0);
                        }
                    }
                }
            });
        }
    }

    public final void LJI() {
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
        Integer num = this.z;
        int iMeasureText = 0;
        FrameLayout.LayoutParams layoutParams7 = null;
        LinearLayout.LayoutParams layoutParams8 = null;
        if (num != null && num.intValue() == 1 && (headVideoStrict = this.A) != null && (entryDesc = headVideoStrict.getEntryDesc()) != null && C041T.LIZ(entryDesc)) {
            this.r = this.f11447t;
            ConstraintLayout constraintLayout = this.u;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget = this.r;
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
            if (AnonymousClass0979.LIZ()) {
                if (marginLayoutParams != null) {
                    marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else if (marginLayoutParams != null) {
                marginLayoutParams.height = (int) C085A.LIZIZ(48);
            }
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget2 = this.r;
            if (tripPoiHeadTagsWidget2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tripPoiHeadTagsWidget2, marginLayoutParams);
            }
            ConstraintLayout constraintLayout2 = this.u;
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
                layoutParams4.topMargin = this.l - ((int) C085A.LIZIZ(28));
            }
            ConstraintLayout constraintLayout3 = this.u;
            if (constraintLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, layoutParams4);
            }
            float fLIZIZ = C085A.LIZIZ(118);
            HeadVideoStrict headVideoStrict2 = this.A;
            if (headVideoStrict2 != null && (entryDesc2 = headVideoStrict2.getEntryDesc()) != null && entryDesc2.length() != 0) {
                this.G.setTextSize(UIUtils.sp2px(getContext(), 12) + 0.5f);
                iMeasureText = (int) this.G.measureText(entryDesc2);
            }
            float f = fLIZIZ + iMeasureText;
            RelativeLayout relativeLayout = this.v;
            if (relativeLayout != null) {
                layoutParams5 = relativeLayout.getLayoutParams();
            } else {
                layoutParams5 = null;
            }
            if (layoutParams5 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.width = (int) f;
                    marginLayoutParams2.topMargin = (int) C085A.LIZIZ(28);
                }
            } else {
                marginLayoutParams2 = null;
            }
            RelativeLayout relativeLayout2 = this.v;
            if (relativeLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, marginLayoutParams2);
            }
            View view = this.y;
            if (view != null) {
                layoutParams6 = view.getLayoutParams();
            } else {
                layoutParams6 = null;
            }
            if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams8 = (LinearLayout.LayoutParams) layoutParams6) != null) {
                layoutParams8.width = (int) (f - C085A.LIZIZ(56));
            }
            View view2 = this.y;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout4 = this.u;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        TripPoiHeadTagsWidget tripPoiHeadTagsWidget3 = this.s;
        this.r = tripPoiHeadTagsWidget3;
        if (tripPoiHeadTagsWidget3 != null) {
            tripPoiHeadTagsWidget3.setVisibility(0);
        }
        TripPoiHeadTagsWidget tripPoiHeadTagsWidget4 = this.r;
        if (tripPoiHeadTagsWidget4 != null) {
            layoutParams = tripPoiHeadTagsWidget4.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams7 = (FrameLayout.LayoutParams) layoutParams;
        }
        if (AnonymousClass0979.LIZ()) {
            if (layoutParams7 != null) {
                layoutParams7.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams7.topMargin = this.l;
            }
        } else if (layoutParams7 != null) {
            layoutParams7.height = (int) C085A.LIZIZ(20);
            layoutParams7.topMargin = this.l;
        }
        TripPoiHeadTagsWidget tripPoiHeadTagsWidget5 = this.r;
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
        this.g = z;
    }

    public final void setShowAlbumText(boolean z) {
        this.h = z;
    }

    public final void setPoiEnterId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.E = str;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.trip.TripPoiHeadWidget", "com_ss_android_ugc_aweme_newdetail_widget_trip_TripPoiHeadWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.08RD] */
    public TripPoiHeadWidget(Context context, AttributeSet attrs) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.F = new ArrayList();
        this.G = new Paint();
        this.K = true;
        this.M = new ArrayList();
        this.N = new LinkedHashSet();
        this.f11445O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.S = new Runnable() { // from class: X.08RD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPager2 viewPager2;
                TripPoiHeadWidget tripPoiHeadWidget = this.a;
                if (tripPoiHeadWidget.R < ((ArrayList) tripPoiHeadWidget.Q).size()) {
                    TripPoiHeadWidget tripPoiHeadWidget2 = this.a;
                    List<Integer> list = tripPoiHeadWidget2.Q;
                    int i = tripPoiHeadWidget2.R;
                    tripPoiHeadWidget2.R = i + 1;
                    int iIntValue = ((Number) ((ArrayList) list).get(i)).intValue();
                    ViewPager2 viewPager22 = this.a.n;
                    if (viewPager22 != null) {
                        viewPager22.setCurrentItem(iIntValue, false);
                    }
                    TripPoiHeadWidget tripPoiHeadWidget3 = this.a;
                    if (tripPoiHeadWidget3.R < ((ArrayList) tripPoiHeadWidget3.Q).size() && (viewPager2 = this.a.n) != null) {
                        TimonTransmit.android_view_View_postDelayed(viewPager2, this, PageSessionHandleDelay.DEFAULT);
                    }
                }
            }
        };
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d29b6, this);
        HorizontalOverScrollLayout horizontalOverScrollLayout = (HorizontalOverScrollLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07v_res_0x7f0ab0cb);
        this.f11446m = horizontalOverScrollLayout;
        this.p = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07__res_0x7f0ab0dc);
        ViewPager2 viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._070_res_0x7f0ab0d0);
        this.n = viewPager2;
        this.w = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._07r_res_0x7f0ab0c7);
        if (viewPager2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager2, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        boolean z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(2);
        }
        this.s = (TripPoiHeadTagsWidget) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._071_res_0x7f0ab0d1);
        this.f11447t = (TripPoiHeadTagsWidget) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._077_res_0x7f0ab0d7);
        this.v = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4da_res_0x7f0ac52f);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4db_res_0x7f0ac530);
        this.B = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.be_);
        this.u = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.exr);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0en_res_0x7f0aac1f);
        this.x = dmtTextView;
        C1111404Gf.LIZ(dmtTextView, 12.0f);
        if (horizontalOverScrollLayout != null) {
            horizontalOverScrollLayout.setMaxOverScrollDistance(150);
        }
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [X.164X] */
    public final void LIZJ(String str, int i, Integer num, List list) {
        boolean z;
        C0BIF c0bif;
        String str2;
        if (list != null && num != null) {
            if (TextUtils.isEmpty(((PoiPhoto) list.get(0)).tabId)) {
                int iMin = Math.min(4, list.size());
                for (int i2 = 1; i2 < iMin; i2++) {
                    ((ArrayList) this.Q).add(Integer.valueOf(i2));
                }
            }
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((ArrayList) this.M).add(list.get(i3));
                ((ArrayList) this.F).add(0);
                if (i3 > 0) {
                    str2 = ((PoiPhoto) list.get(i3 - 1)).tabId;
                } else {
                    str2 = null;
                }
                if (!TextUtils.isEmpty(((PoiPhoto) list.get(i3)).tabName) && !TextUtils.equals(str2, ((PoiPhoto) list.get(i3)).tabId)) {
                    List<String> list2 = this.f11445O;
                    String str3 = ((PoiPhoto) list.get(i3)).tabName;
                    Intrinsics.checkNotNull(str3);
                    ((ArrayList) list2).add(str3);
                    if (i3 > 0 && ((ArrayList) this.Q).size() < 3) {
                        ((ArrayList) this.Q).add(Integer.valueOf(i3));
                    }
                }
                ((ArrayList) this.P).add(Integer.valueOf(((ArrayList) this.f11445O).size() - 1));
            }
            ((ArrayList) this.Q).add(0);
            if (!this.i && (c0bif = this.D) != null) {
                c0bif.LIZIZ(this.f11445O);
            }
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget = this.r;
            if (tripPoiHeadTagsWidget != null) {
                tripPoiHeadTagsWidget.setShowAlbumText(this.h);
            }
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget2 = this.r;
            if (tripPoiHeadTagsWidget2 != null) {
                tripPoiHeadTagsWidget2.setHeadImageTagOpt(this.g);
            }
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget3 = this.r;
            if (tripPoiHeadTagsWidget3 != null) {
                List<String> tags = this.f11445O;
                int iIntValue = num.intValue();
                C0BIF c0bif2 = new C0BIF() { // from class: X.164N
                    @Override // X.C0BIF
                    public final void LIZIZ(List<String> tabs) {
                        Intrinsics.checkNotNullParameter(tabs, "tabs");
                    }

                    @Override // X.C0BIF
                    public final void LIZ() {
                        this.LIZ.LIZIZ();
                        C0BIF c0bif3 = this.LIZ.D;
                        if (c0bif3 != null) {
                            c0bif3.LIZ();
                        }
                    }

                    @Override // X.C0BIF
                    public final void LIZJ() {
                        this.LIZ.LIZIZ();
                        C0BIF c0bif3 = this.LIZ.D;
                        if (c0bif3 != null) {
                            c0bif3.LIZJ();
                        }
                    }

                    @Override // X.C0BIF
                    public final void LJ(boolean z2, boolean z3) {
                        C165U c165u;
                        C0WP0 c0wp0 = this.LIZ.o;
                        if (c0wp0 != null) {
                            Iterator<Map.Entry<Integer, WeakReference<C164E>>> it = c0wp0.k.entrySet().iterator();
                            while (it.hasNext()) {
                                C164E c164e = it.next().getValue().get();
                                if ((c164e instanceof C165U) && (c165u = (C165U) c164e) != null) {
                                    c165u.h = z2;
                                    c165u.f4241t.setMute(z2);
                                }
                            }
                        }
                        C0BIF c0bif3 = this.LIZ.D;
                        if (c0bif3 != null) {
                            c0bif3.LJ(z2, z3);
                        }
                    }

                    @Override // X.C0BIF
                    public final void LIZLLL(int i4, int i5, List list3) {
                        ViewPager2 viewPager2;
                        this.LIZ.LIZIZ();
                        if (i5 >= 0 && i5 < ((ArrayList) this.LIZ.f11445O).size()) {
                            int iIndexOf = ((ArrayList) this.LIZ.P).indexOf(Integer.valueOf(i5));
                            if (iIndexOf >= 0 && (viewPager2 = this.LIZ.n) != null) {
                                viewPager2.setCurrentItem(iIndexOf, false);
                            }
                            C0BIF c0bif3 = this.LIZ.D;
                            if (c0bif3 != null) {
                                c0bif3.LIZLLL(i4, i5, list3);
                            }
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(tags, "tags");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tags, 10));
                Iterator it = ((ArrayList) tags).iterator();
                while (it.hasNext()) {
                    arrayList.add(new C20646215jt((String) it.next(), null, null, 1, null, null, null, null, 1));
                }
                tripPoiHeadTagsWidget3.LIZLLL(arrayList, iIntValue, str, c0bif2, false);
            }
            if (C1913180zmD.LIZ(getContext()) >= 2) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.i;
            int i4 = this.j;
            String str4 = this.E;
            if (str4 == null) {
                str4 = "";
            }
            C0WP0 c0wp0 = new C0WP0(z2, i4, z, i, str4, this.C, new C0WEO() { // from class: X.164X
                @Override // X.C0WEO
                public final void LIZ() {
                    this.LIZ.LIZIZ();
                }

                @Override // X.C0WEO
                public final void LIZJ() {
                    this.LIZ.LIZIZ();
                }

                @Override // X.C0WEO
                public final void LIZIZ() {
                    TripPoiHeadWidget tripPoiHeadWidget = this.LIZ;
                    if (!tripPoiHeadWidget.I) {
                        tripPoiHeadWidget.I = true;
                        C164Y c164y = tripPoiHeadWidget.C;
                        if (c164y != null) {
                            c164y.LIZIZ();
                        }
                    }
                }
            });
            this.o = c0wp0;
            List<PoiPhoto> itemList = this.M;
            List<Integer> showTypeList = this.F;
            Intrinsics.checkNotNullParameter(itemList, "itemList");
            Intrinsics.checkNotNullParameter(showTypeList, "showTypeList");
            c0wp0.i = itemList;
            c0wp0.j = showTypeList;
            ViewPager2 viewPager2 = this.n;
            if (viewPager2 != null) {
                viewPager2.setAdapter(this.o);
            }
        }
        ViewPager2 viewPager22 = this.n;
        if (viewPager22 != null) {
            viewPager22.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.164O
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrollStateChanged(int i5) {
                    ViewPager2 viewPager23;
                    super.onPageScrollStateChanged(i5);
                    TripPoiHeadWidget tripPoiHeadWidget = this.a;
                    if (tripPoiHeadWidget.H >= 0 && !tripPoiHeadWidget.L && i5 == 1 && (viewPager23 = tripPoiHeadWidget.n) != null && !viewPager23.isFakeDragging()) {
                        TripPoiHeadWidget tripPoiHeadWidget2 = this.a;
                        tripPoiHeadWidget2.L = true;
                        tripPoiHeadWidget2.LIZIZ();
                        TripPoiHeadWidget tripPoiHeadWidget3 = this.a;
                        C164Y c164y = tripPoiHeadWidget3.C;
                        if (c164y != null) {
                            int i6 = tripPoiHeadWidget3.H;
                            c164y.LJI(i6, (PoiPhoto) ((ArrayList) tripPoiHeadWidget3.M).get(i6));
                        }
                    }
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i5) {
                    TripPoiHeadTagsWidget tripPoiHeadTagsWidget4;
                    C164E c164e;
                    C164E c164e2;
                    C164E c164e3;
                    if (i5 >= 0 && i5 < ((ArrayList) this.a.M).size()) {
                        TripPoiHeadWidget tripPoiHeadWidget = this.a;
                        C0WP0 c0wp02 = tripPoiHeadWidget.o;
                        boolean z3 = true;
                        if (c0wp02 != null) {
                            int i6 = tripPoiHeadWidget.H;
                            if (i6 == i5) {
                                WeakReference<C164E> weakReference = c0wp02.k.get(Integer.valueOf(i5));
                                if (weakReference != null && (c164e3 = weakReference.get()) != null) {
                                    c164e3.a = 0;
                                    c164e3.LJJIZ();
                                }
                            } else {
                                WeakReference<C164E> weakReference2 = c0wp02.k.get(Integer.valueOf(i6));
                                if (weakReference2 != null && (c164e2 = weakReference2.get()) != null) {
                                    c164e2.a = 1;
                                    c164e2.k2();
                                }
                                WeakReference<C164E> weakReference3 = c0wp02.k.get(Integer.valueOf(i5));
                                if (weakReference3 != null && (c164e = weakReference3.get()) != null) {
                                    c164e.a = 0;
                                    c164e.LJJIZ();
                                }
                            }
                        }
                        TripPoiHeadWidget tripPoiHeadWidget2 = this.a;
                        tripPoiHeadWidget2.H = i5;
                        TripPoiHeadTagsWidget tripPoiHeadTagsWidget5 = tripPoiHeadWidget2.r;
                        if (tripPoiHeadTagsWidget5 != null) {
                            tripPoiHeadTagsWidget5.setCurrentPictureIndex(i5);
                        }
                        int iIntValue2 = ((Number) ((ArrayList) this.a.P).get(i5)).intValue();
                        if (iIntValue2 >= 0 && (tripPoiHeadTagsWidget4 = this.a.r) != null) {
                            tripPoiHeadTagsWidget4.setCurrentTabIndex(iIntValue2);
                        }
                        if (((PoiPhoto) ((ArrayList) this.a.M).get(i5)).mediaType != 1) {
                            z3 = false;
                        }
                        TripPoiHeadTagsWidget tripPoiHeadTagsWidget6 = this.a.r;
                        if (tripPoiHeadTagsWidget6 != null) {
                            tripPoiHeadTagsWidget6.setMuteViewVisible(z3);
                        }
                        TripPoiHeadWidget tripPoiHeadWidget3 = this.a;
                        if ((!tripPoiHeadWidget3.i || tripPoiHeadWidget3.f11444J) && !tripPoiHeadWidget3.N.contains(Integer.valueOf(i5))) {
                            this.a.N.add(Integer.valueOf(i5));
                            TripPoiHeadWidget tripPoiHeadWidget4 = this.a;
                            C164Y c164y = tripPoiHeadWidget4.C;
                            if (c164y != null) {
                                c164y.LJ(i5, (PoiPhoto) ((ArrayList) tripPoiHeadWidget4.M).get(i5));
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (ABManager.getInstance().getIntValue(true, "poi_head_widget_onlayout_opt", 31744, 0) == 1) {
            LJI();
        }
    }
}
