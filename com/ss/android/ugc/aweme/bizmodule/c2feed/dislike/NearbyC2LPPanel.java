package com.ss.android.ugc.aweme.bizmodule.c2feed.dislike;

import X.C0XNL;
import X.C1002310c54;
import X.C1010460cID;
import X.C972830bJW;
import X.C985020bdB;
import X.InterfaceC1006750cCE;
import X.InterpolatorC699100RNp;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.NearbyC2LPPanel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.api.NearbyC2DislikeVM;
import com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.ui.ActionAnchor;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2LPPanel extends FrameLayout {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int x;
    public static final int y;
    public static final int z;
    public final InterfaceC1006750cCE a;
    public final int b;
    public boolean c;
    public final boolean d;
    public int e;
    public final int f;
    public View g;
    public View h;
    public ActionAnchor i;
    public ActionAnchor j;
    public View k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f8710m;
    public Aweme n;
    public final Rect o;
    public final Point p;
    public final Lazy q;
    public final Lazy r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f8711t;
    public boolean u;
    public boolean v;
    public NearbyC2DislikeVM w;

    public final InterfaceC1006750cCE getFeedContext() {
        return this.a;
    }

    public final int getScreenWidth() {
        return this.b;
    }

    private final int getActionHeight() {
        return this.e + z;
    }

    private final int getAnchorMinX() {
        return ((Number) this.q.getValue()).intValue();
    }

    private final InterpolatorC699100RNp getInterpolator() {
        return (InterpolatorC699100RNp) this.r.getValue();
    }

    private final int getActionRootX() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final Map<String, String> LIZ() {
        Aweme aweme;
        Map<String, String> map;
        NearbyC2CardData data = this.a.getData();
        if (data != null) {
            aweme = data.getAweme();
        } else {
            aweme = null;
        }
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        Map<String, String> mapLIZJ = NearbyC2CardMobUtils.LIZJ(aweme, nearbyPageType, this.a.LIZJ());
        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(nearbyPageType);
        if (nearbyMobCommonManagerLIZ != null) {
            map = nearbyMobCommonManagerLIZ.LIZIZ(this.n);
        } else {
            map = new HashMap<>();
        }
        mapLIZJ.putAll(map);
        return mapLIZJ;
    }

    public final void LIZIZ() {
        if (getParent() != null && C1010460cID.LIZ) {
            C1010460cID.LIZ = false;
            Map<? extends String, ? extends String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
            Map<String, String> mapLIZ = LIZ();
            mapLIZ.putAll(mapEmptyMap);
            C1002310c54.LIZJ("fresh_feedback_close", mapLIZ);
            LIZLLL(new ALambdaS854S0100000_23(this, CameraPositionSearchWaitTime.DEFAULT), false);
        }
    }

    static {
        float f = 268;
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        x = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 20;
        y = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        z = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        A = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        B = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 204, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        UtilsKt.LIZ(12.0f);
        C = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void setFocus(boolean z2) {
        if (this.c ^ z2) {
            setFocusable(z2);
            setFocusableInTouchMode(z2);
            if (z2) {
                requestFocus();
            } else {
                clearFocus();
            }
            this.c = z2;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.dis1.nea32", "com_ss_android_ugc_aweme_bizmodule_c2feed_dislike_NearbyC2LPPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x040d A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0224 A[Catch: all -> 0x0237, TryCatch #2 {all -> 0x0237, blocks: (B:70:0x021c, B:72:0x0224, B:73:0x0228), top: B:171:0x021c }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x024b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1006740cCD r22) {
        /*
            Method dump skipped, instructions count: 1040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.NearbyC2LPPanel.LIZJ(X.0cCD):void");
    }

    public final void LIZLLL(final Function0 function0, boolean z2) {
        boolean z3;
        float f;
        float f2;
        float f3;
        if (z2) {
            if (this.u) {
                return;
            }
        } else if (this.v) {
            return;
        }
        this.u = z2;
        if (!z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.v = z3;
        if (z2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, 1.0f - f);
        alphaAnimation.setDuration(200L);
        if (z2) {
            f2 = 0.7f;
            f3 = 1.0f;
        } else {
            f2 = 1.0f;
            f3 = 0.7f;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f3, f2, f3, 1, this.s, 1, this.f8711t);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(200L);
        animationSet.setInterpolator(getInterpolator());
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0cI8
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                NearbyC2LPPanel nearbyC2LPPanel = this.a;
                nearbyC2LPPanel.u = false;
                nearbyC2LPPanel.v = false;
                function0.invoke();
            }
        });
        View view = this.g;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            view = null;
        }
        view.startAnimation(alphaAnimation);
        View view3 = this.h;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
        } else {
            view2 = view3;
        }
        view2.startAnimation(animationSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2LPPanel(InterfaceC1006750cCE feedContext, int i) throws Throwable {
        super(feedContext.getContext());
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a = feedContext;
        this.b = i;
        this.d = true;
        this.e = B;
        this.f = i - (C * 2);
        this.o = new Rect();
        this.p = new Point();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(230));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(231));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2680, this, true);
        setImportantForAccessibility(2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mask_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0vh_res_0x7f0aaed8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (ActionAnchor) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b3__res_0x7f0a11b2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = (ActionAnchor) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_root);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cwb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.l = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sni);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f8710m = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        ImageView imageView = this.l;
        View view = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 330));
        View view2 = this.g;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1485));
        C2ViewHelper c2ViewHelper = C2ViewHelper.LIZ;
        ImageView imageView2 = this.l;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            imageView2 = null;
        }
        c2ViewHelper.getClass();
        C2ViewHelper.LJI(imageView2, 2);
        setOnKeyListener(new View.OnKeyListener() { // from class: X.0cI9
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view3, int i2, KeyEvent keyEvent) {
                if (i2 != 4 || keyEvent == null || keyEvent.getAction() != 1) {
                    return false;
                }
                this.a.LIZIZ();
                return true;
            }
        });
        View view3 = this.k;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRoot");
        } else {
            view = view3;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0cI6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LPPanel nearbyC2LPPanel = this.a;
                View view4 = nearbyC2LPPanel.k;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentRoot");
                    view4 = null;
                }
                nearbyC2LPPanel.e = view4.getHeight();
            }
        });
        this.w = new NearbyC2DislikeVM();
    }
}
