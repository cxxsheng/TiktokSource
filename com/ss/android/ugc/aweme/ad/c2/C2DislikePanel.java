package com.ss.android.ugc.aweme.ad.c2;

import X.C0XNL;
import X.C21540519Bo;
import X.C21540719Bq;
import X.C951690alQ;
import X.InterfaceC2205381BCz;
import X.InterpolatorC699100RNp;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.c2.C2DislikePanel;
import com.ss.android.ugc.aweme.ad.c2.report.ActionAnchor;
import com.ss.android.ugc.aweme.ad.c2.report.DislikeReportVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes40.dex */
public final class C2DislikePanel extends FrameLayout implements InterfaceC2205381BCz {
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public ImageView A;
    public final Lazy B;
    public DuxTextView a;
    public RecyclerView b;
    public DuxTextView c;
    public RecyclerView d;
    public DuxTextView e;
    public RecyclerView f;
    public Aweme g;
    public final List<C21540719Bq> h;
    public final List<C21540719Bq> i;
    public final List<C21540719Bq> j;
    public final Rect k;
    public final Point l;

    /* renamed from: m, reason: collision with root package name */
    public float f8463m;
    public float n;
    public boolean o;
    public boolean p;
    public final int q;
    public DislikeReportVM r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public Function0<Unit> f8464t;
    public String u;
    public boolean v;
    public View w;
    public ActionAnchor x;
    public ActionAnchor y;
    public View z;

    public final Aweme getAweme() {
        return this.g;
    }

    private final int getActionHeight() {
        return this.q + E;
    }

    private final int getAnchorMinX() {
        return ((Number) this.s.getValue()).intValue();
    }

    private final InterpolatorC699100RNp getInterpolator() {
        return (InterpolatorC699100RNp) this.B.getValue();
    }

    public final void LIZIZ() {
        if (getParent() != null) {
            LIZJ(new ALambdaS875S0100000_44(this, 88), false);
        }
    }

    static {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 268, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f = 20;
        D = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        E = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        F = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        G = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 204, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        UtilsKt.LIZ(12.0f);
    }

    public final void setAweme(Aweme aweme) {
        this.g = aweme;
    }

    @Override // X.InterfaceC2205381BCz
    public void setEnterMethod(String str) {
        this.u = str;
    }

    @Override // X.InterfaceC2205381BCz
    public void setDislikeFunction(Function0<Unit> dislikeFunction) {
        Intrinsics.checkNotNullParameter(dislikeFunction, "dislikeFunction");
        this.f8464t = dislikeFunction;
    }

    public final void setFocus(boolean z) {
        if (this.v ^ z) {
            setFocusable(z);
            setFocusableInTouchMode(z);
            if (z) {
                requestFocus();
            } else {
                clearFocus();
            }
            this.v = z;
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.c2.C2DislikePanel", "com_ss_android_ugc_aweme_ad_c2_C2DislikePanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2DislikePanel(Context context) throws Throwable {
        DislikeReportVM dislikeReportVM;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        final ArrayList arrayList2 = new ArrayList();
        this.i = arrayList2;
        final ArrayList arrayList3 = new ArrayList();
        this.j = arrayList3;
        this.k = new Rect();
        this.l = new Point();
        this.q = G;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(144));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(145));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d01af, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0og_res_0x7f0aadac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wm9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0om_res_0x7f0aadb2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wnp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0p2_res_0x7f0aadea);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wps);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0vh_res_0x7f0aaed8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.x = (ActionAnchor) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b3__res_0x7f0a11b2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.y = (ActionAnchor) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_root);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cwb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.A = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        DuxTextView duxTextView = this.a;
        ImageView imageView = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleDislike");
            duxTextView = null;
        }
        duxTextView.getPaint().setFakeBoldText(true);
        DuxTextView duxTextView2 = this.c;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleFeedback");
            duxTextView2 = null;
        }
        duxTextView2.getPaint().setFakeBoldText(true);
        DuxTextView duxTextView3 = this.e;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleReport");
            duxTextView3 = null;
        }
        duxTextView3.getPaint().setFakeBoldText(true);
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvDislike");
            recyclerView = null;
        }
        final Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        recyclerView.setLayoutManager(new WrapGridLayoutManager(context2) { // from class: X.19Bv
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context2, 2);
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFeedback");
            recyclerView2 = null;
        }
        final Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        recyclerView2.setLayoutManager(new WrapGridLayoutManager(context3) { // from class: X.19Bv
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context3, 2);
                Intrinsics.checkNotNullParameter(context3, "context");
            }
        });
        RecyclerView recyclerView3 = this.f;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvReport");
            recyclerView3 = null;
        }
        final Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        recyclerView3.setLayoutManager(new WrapGridLayoutManager(context4) { // from class: X.19Bv
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context4, 2);
                Intrinsics.checkNotNullParameter(context4, "context");
            }
        });
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvDislike");
            recyclerView4 = null;
        }
        recyclerView4.setAdapter(new RecyclerView.Adapter<C21540519Bo>(this, arrayList) { // from class: X.19Bp
            public final List<C21540719Bq> a;
            public final /* synthetic */ C2DislikePanel b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(arrayList, "items");
                this.b = this;
                this.a = arrayList;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C21540519Bo holder = (C21540519Bo) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C21540719Bq item = this.a.get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                holder.b = item;
                holder.a.setText(item.LIZ);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                C2DislikePanel c2DislikePanel = this.b;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d01ae, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C21540519Bo(c2DislikePanel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        RecyclerView recyclerView5 = this.d;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFeedback");
            recyclerView5 = null;
        }
        recyclerView5.setAdapter(new RecyclerView.Adapter<C21540519Bo>(this, arrayList2) { // from class: X.19Bp
            public final List<C21540719Bq> a;
            public final /* synthetic */ C2DislikePanel b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(arrayList2, "items");
                this.b = this;
                this.a = arrayList2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C21540519Bo holder = (C21540519Bo) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C21540719Bq item = this.a.get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                holder.b = item;
                holder.a.setText(item.LIZ);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                C2DislikePanel c2DislikePanel = this.b;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d01ae, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C21540519Bo(c2DislikePanel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        RecyclerView recyclerView6 = this.f;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvReport");
            recyclerView6 = null;
        }
        recyclerView6.setAdapter(new RecyclerView.Adapter<C21540519Bo>(this, arrayList3) { // from class: X.19Bp
            public final List<C21540719Bq> a;
            public final /* synthetic */ C2DislikePanel b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(arrayList3, "items");
                this.b = this;
                this.a = arrayList3;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C21540519Bo holder = (C21540519Bo) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C21540719Bq item = this.a.get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                holder.b = item;
                holder.a.setText(item.LIZ);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                C2DislikePanel c2DislikePanel = this.b;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d01ae, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C21540519Bo(c2DislikePanel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        Context context5 = getContext();
        Intrinsics.checkNotNull(context5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ((FragmentActivity) context5, null, true);
        if (viewModelProviderLIZIZ != null) {
            dislikeReportVM = (DislikeReportVM) viewModelProviderLIZIZ.get(DislikeReportVM.class);
        } else {
            dislikeReportVM = null;
        }
        this.r = dislikeReportVM;
        ImageView imageView2 = this.A;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
        } else {
            imageView = imageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1359));
        setOnKeyListener(new View.OnKeyListener() { // from class: X.19Bu
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i != 4 || keyEvent == null || keyEvent.getAction() != 1) {
                    return false;
                }
                this.a.LIZIZ();
                return true;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 1360));
    }

    public final void LIZJ(final Function0 function0, boolean z) {
        boolean z2;
        float f;
        float f2;
        float f3;
        if (z) {
            if (this.o) {
                return;
            }
        } else if (this.p) {
            return;
        }
        this.o = z;
        if (!z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.p = z2;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, 1.0f - f);
        alphaAnimation.setDuration(200L);
        if (z) {
            f2 = 0.7f;
            f3 = 1.0f;
        } else {
            f2 = 1.0f;
            f3 = 0.7f;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f3, f2, f3, 1, this.f8463m, 1, this.n);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(200L);
        animationSet.setInterpolator(getInterpolator());
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.19Bt
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                C2DislikePanel c2DislikePanel = this.a;
                c2DislikePanel.o = false;
                c2DislikePanel.p = false;
                function0.invoke();
            }
        });
        View view = this.w;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
            view = null;
        }
        view.startAnimation(animationSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x023d  */
    @Override // X.InterfaceC2205381BCz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r14, android.graphics.Rect r15, android.graphics.Point r16) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.c2.C2DislikePanel.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, android.graphics.Rect, android.graphics.Point):void");
    }
}
