package com.ss.android.ugc.aweme.c2page.impl.dislike;

import X.C0XNL;
import X.C1BBT;
import X.C1BBZ;
import X.C1BC5;
import X.C2204871BBa;
import X.C2204931BBg;
import X.C2204961BBj;
import X.InterfaceC2205051BBs;
import X.InterpolatorC699100RNp;
import Y.ACListenerS16S0200000_2;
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
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecommendExp;
import com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dislike.ActionAnchor;
import com.ss.android.ugc.aweme.c2page.impl.dislike.ActionPanel;
import com.ss.android.ugc.aweme.c2page.impl.ui.RoundStateButton;
import com.ss.android.ugc.aweme.c2page.impl.viewmodel.DislikeVM;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class ActionPanel extends FrameLayout {

    /* renamed from: J, reason: collision with root package name */
    public static final int f8798J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;

    /* renamed from: O, reason: collision with root package name */
    public static final int f8799O;
    public static final int P;
    public final Lazy A;
    public C2204871BBa B;
    public final Lazy C;
    public float D;
    public float E;
    public boolean F;
    public boolean G;
    public final Lazy H;
    public int I;
    public final InterfaceC2205051BBs a;
    public final Boolean b;
    public final int c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public View h;
    public View i;
    public ActionAnchor j;
    public ActionAnchor k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f8800m;
    public RecyclerView n;
    public DuxTextView o;
    public RecyclerView p;
    public ImageView q;
    public final List<C1BBZ> r;
    public final List<C1BBZ> s;

    /* renamed from: t, reason: collision with root package name */
    public final List<C1BBZ> f8801t;
    public final List<C1BBZ> u;
    public final Lazy v;
    public Aweme w;
    public Integer x;
    public final Rect y;
    public final Point z;

    public final InterfaceC2205051BBs getFeedContext() {
        return this.a;
    }

    public final int getScreenWidth() {
        return this.c;
    }

    private final int getActionHeight() {
        return this.f + L;
    }

    private final int getAnchorMinX() {
        return ((Number) this.A.getValue()).intValue();
    }

    private final C2204931BBg getC2CardConfiguration() {
        return (C2204931BBg) this.H.getValue();
    }

    private final InterpolatorC699100RNp getInterpolator() {
        return (InterpolatorC699100RNp) this.C.getValue();
    }

    public final DislikeVM getDislikeVM() {
        return (DislikeVM) this.v.getValue();
    }

    public final void LIZ() {
        Function1<Boolean, Unit> function1;
        if (getParent() != null) {
            C2204931BBg c2CardConfiguration = getC2CardConfiguration();
            if (c2CardConfiguration != null && (function1 = c2CardConfiguration.LJIJJ) != null) {
                function1.invoke(Boolean.FALSE);
            }
            LIZJ(new ALambdaS877S0100000_46(this, 175), false);
        }
    }

    static {
        float f = 268;
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        f8798J = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 20;
        K = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        L = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        M = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        N = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 233, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        UtilsKt.LIZ(12.0f);
        f8799O = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        P = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void setFocus(boolean z) {
        if (this.d ^ z) {
            setFocusable(z);
            setFocusableInTouchMode(z);
            if (z) {
                requestFocus();
            } else {
                clearFocus();
            }
            this.d = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.dis1.ActionPanel", "com_ss_android_ugc_aweme_c2page_impl_dislike_ActionPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(final Function0 function0, boolean z) {
        boolean z2;
        float f;
        float f2;
        float f3;
        if (z) {
            if (this.F) {
                return;
            }
        } else if (this.G) {
            return;
        }
        this.F = z;
        if (!z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.G = z2;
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
        ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f3, f2, f3, 1, this.D, 1, this.E);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(200L);
        animationSet.setInterpolator(getInterpolator());
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.1BC2
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                ActionPanel actionPanel = this.a;
                actionPanel.F = false;
                actionPanel.G = false;
                function0.invoke();
            }
        });
        View view = this.h;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            view = null;
        }
        view.startAnimation(alphaAnimation);
        View view3 = this.i;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
        } else {
            view2 = view3;
        }
        view2.startAnimation(animationSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C2204991BBm r18, X.C2204871BBa r19) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.dislike.ActionPanel.LIZIZ(X.1BBm, X.1BBa):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionPanel(InterfaceC2205051BBs feedContext, Boolean bool, int i) throws Throwable {
        int i2;
        C2204961BBj c2204961BBjLIZ;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZJ;
        String strLJIIJJI;
        String strLJIIIZ;
        String strLJIIJ;
        String strLIZ;
        char c;
        Integer numValueOf;
        String strLIZLLL;
        String strLJI;
        String strLJII;
        String strLJFF;
        String strLJIIJJI2;
        String strLJIIIZ2;
        String strLJIIJ2;
        String strLIZ2;
        String strLJIIIIZZ;
        String strLJ;
        String strLJIIIIZZ2;
        String strLIZJ2;
        super(feedContext.getFragment().requireContext());
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a = feedContext;
        this.b = bool;
        this.c = i;
        boolean z = !feedContext.LIZLLL();
        this.e = z;
        this.f = N;
        if (z) {
            i2 = i - (f8799O * 2);
        } else {
            i2 = P;
        }
        this.g = i2;
        C1BC5 c1bc5LIZJ = C2RecommendExp.LIZ().LIZJ();
        if (c1bc5LIZJ != null) {
            c2204961BBjLIZ = c1bc5LIZJ.LIZ();
            if (c2204961BBjLIZ != null) {
                c2204961BBjLIZ.LIZJ();
            }
        } else {
            c2204961BBjLIZ = null;
        }
        ArrayList arrayList = new ArrayList();
        FeedDislikeParam.DislikeType dislikeType = FeedDislikeParam.DislikeType.DISLIKE_ITEM;
        String str = "该内容";
        arrayList.add(new C1BBZ(dislikeType, (c2204961BBjLIZ == null || (strLIZJ2 = c2204961BBjLIZ.LIZJ()) == null) ? "该内容" : strLIZJ2));
        Boolean bool2 = Boolean.TRUE;
        String str2 = "该主播";
        String str3 = "该作者";
        if (Intrinsics.areEqual(bool, bool2)) {
            arrayList.add(new C1BBZ(FeedDislikeParam.DislikeType.DISLIKE_AUTHOR, (c2204961BBjLIZ == null || (strLJIIIIZZ2 = c2204961BBjLIZ.LJIIIIZZ()) == null) ? "该主播" : strLJIIIIZZ2));
        } else {
            arrayList.add(new C1BBZ(FeedDislikeParam.DislikeType.DISLIKE_AUTHOR, (c2204961BBjLIZ == null || (strLIZIZ = c2204961BBjLIZ.LIZIZ()) == null) ? "该作者" : strLIZIZ));
        }
        this.r = arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (Intrinsics.areEqual(bool, bool2)) {
            arrayList2.add(new C1BBZ(dislikeType, (c2204961BBjLIZ == null || (strLJ = c2204961BBjLIZ.LJ()) == null) ? "该直播" : strLJ));
            FeedDislikeParam.DislikeType dislikeType2 = FeedDislikeParam.DislikeType.DISLIKE_AUTHOR;
            if (c2204961BBjLIZ != null && (strLJIIIIZZ = c2204961BBjLIZ.LJIIIIZZ()) != null) {
                str2 = strLJIIIIZZ;
            }
            arrayList2.add(new C1BBZ(dislikeType2, str2));
        } else {
            if (c2204961BBjLIZ != null && (strLIZJ = c2204961BBjLIZ.LIZJ()) != null) {
                str = strLIZJ;
            }
            arrayList2.add(new C1BBZ(dislikeType, str));
            FeedDislikeParam.DislikeType dislikeType3 = FeedDislikeParam.DislikeType.DISLIKE_AUTHOR;
            if (c2204961BBjLIZ != null && (strLIZIZ2 = c2204961BBjLIZ.LIZIZ()) != null) {
                str3 = strLIZIZ2;
            }
            arrayList2.add(new C1BBZ(dislikeType3, str3));
        }
        this.s = arrayList2;
        C1BBZ[] c1bbzArr = new C1BBZ[4];
        FeedDislikeParam.FeedbackType feedbackType = FeedDislikeParam.FeedbackType.AD;
        String str4 = "疑似广告";
        c1bbzArr[0] = new C1BBZ(feedbackType, (c2204961BBjLIZ == null || (strLIZ2 = c2204961BBjLIZ.LIZ()) == null) ? "疑似广告" : strLIZ2);
        FeedDislikeParam.FeedbackType feedbackType2 = FeedDislikeParam.FeedbackType.SIMILAR;
        String str5 = "相似过多";
        c1bbzArr[1] = new C1BBZ(feedbackType2, (c2204961BBjLIZ == null || (strLJIIJ2 = c2204961BBjLIZ.LJIIJ()) == null) ? "相似过多" : strLJIIJ2);
        FeedDislikeParam.FeedbackType feedbackType3 = FeedDislikeParam.FeedbackType.SEX;
        c1bbzArr[2] = new C1BBZ(feedbackType3, (c2204961BBjLIZ == null || (strLJIIIZ2 = c2204961BBjLIZ.LJIIIZ()) == null) ? "色情低俗" : strLJIIIZ2);
        FeedDislikeParam.FeedbackType feedbackType4 = FeedDislikeParam.FeedbackType.UNCOMFORTABLE;
        c1bbzArr[3] = new C1BBZ(feedbackType4, (c2204961BBjLIZ == null || (strLJIIJJI2 = c2204961BBjLIZ.LJIIJJI()) == null) ? "内容不适" : strLJIIJJI2);
        this.f8801t = CollectionsKt__CollectionsKt.mutableListOf(c1bbzArr);
        ArrayList arrayList3 = new ArrayList();
        if (Intrinsics.areEqual(bool, bool2)) {
            arrayList3.add(new C1BBZ(feedbackType, (c2204961BBjLIZ == null || (strLJFF = c2204961BBjLIZ.LJFF()) == null) ? "封面令人不适" : strLJFF));
            arrayList3.add(new C1BBZ(feedbackType2, (c2204961BBjLIZ == null || (strLJII = c2204961BBjLIZ.LJII()) == null) ? "标题令人不适" : strLJII));
            arrayList3.add(new C1BBZ(feedbackType3, (c2204961BBjLIZ == null || (strLJI = c2204961BBjLIZ.LJI()) == null) ? "封面非本人" : strLJI));
            arrayList3.add(new C1BBZ(feedbackType4, (c2204961BBjLIZ == null || (strLIZLLL = c2204961BBjLIZ.LIZLLL()) == null) ? "内容质量差" : strLIZLLL));
        } else {
            if (c2204961BBjLIZ != null && (strLIZ = c2204961BBjLIZ.LIZ()) != null) {
                str4 = strLIZ;
            }
            arrayList3.add(new C1BBZ(feedbackType, str4));
            if (c2204961BBjLIZ != null && (strLJIIJ = c2204961BBjLIZ.LJIIJ()) != null) {
                str5 = strLJIIJ;
            }
            arrayList3.add(new C1BBZ(feedbackType2, str5));
            arrayList3.add(new C1BBZ(feedbackType3, (c2204961BBjLIZ == null || (strLJIIIZ = c2204961BBjLIZ.LJIIIZ()) == null) ? "色情低俗" : strLJIIIZ));
            arrayList3.add(new C1BBZ(feedbackType4, (c2204961BBjLIZ == null || (strLJIIJJI = c2204961BBjLIZ.LJIIJJI()) == null) ? "内容不适" : strLJIIJJI));
        }
        this.u = arrayList3;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 174));
        this.y = new Rect();
        this.z = new Point();
        this.A = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(111));
        this.B = new C2204871BBa("");
        this.C = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(112));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 173));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d110a, this, true);
        setImportantForAccessibility(2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mask_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0vh_res_0x7f0aaed8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (ActionAnchor) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b3__res_0x7f0a11b2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = (ActionAnchor) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_root);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0og_res_0x7f0aadac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f8800m = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wm9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.n = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0om_res_0x7f0aadb2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.o = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wnp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.p = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cwb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.q = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        if (feedContext.LIZLLL()) {
            if (i >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 600, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) && i <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1023, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                View view = this.i;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
                    view = null;
                }
                float f = 472;
                IndicatorExternalsKt.LIZ(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                this.g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                this.I = 1;
            } else if (i >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1024, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                View view2 = this.i;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
                    view2 = null;
                }
                float f2 = 615;
                IndicatorExternalsKt.LIZ(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                this.g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                this.I = 2;
            } else {
                View view3 = this.i;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
                    view3 = null;
                }
                IndicatorExternalsKt.LIZ(view3, -1);
                this.e = true;
            }
        }
        ImageView imageView = this.q;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 333));
        DuxTextView duxTextView = this.f8800m;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleDislike");
            duxTextView = null;
        }
        duxTextView.getPaint().setFakeBoldText(true);
        DuxTextView duxTextView2 = this.o;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleFeedback");
            duxTextView2 = null;
        }
        duxTextView2.getPaint().setFakeBoldText(true);
        View view4 = this.h;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            view4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 1518));
        View[] viewArr = new View[3];
        DuxTextView duxTextView3 = this.f8800m;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleDislike");
            c = 0;
            duxTextView3 = null;
        } else {
            c = 0;
        }
        viewArr[c] = duxTextView3;
        ImageView imageView2 = this.q;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            imageView2 = null;
        }
        viewArr[1] = imageView2;
        DuxTextView duxTextView4 = this.o;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleFeedback");
            duxTextView4 = null;
        }
        viewArr[2] = duxTextView4;
        for (View view5 : CollectionsKt__CollectionsKt.listOf((Object[]) viewArr)) {
            C2ViewHelper c2ViewHelper = C2ViewHelper.LIZ;
            C2204931BBg c2CardConfiguration = getC2CardConfiguration();
            if (c2CardConfiguration != null) {
                numValueOf = Integer.valueOf(c2CardConfiguration.LJIJJLI);
            } else {
                numValueOf = null;
            }
            c2ViewHelper.getClass();
            C2ViewHelper.LJI(view5, numValueOf);
        }
        setOnKeyListener(new View.OnKeyListener() { // from class: X.1BC3
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view6, int i3, KeyEvent keyEvent) {
                if (i3 != 4 || keyEvent == null || keyEvent.getAction() != 1) {
                    return false;
                }
                this.a.LIZ();
                return true;
            }
        });
        View view6 = this.l;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRoot");
            view6 = null;
        }
        TimonTransmit.android_view_View_post(view6, new Runnable() { // from class: X.1BBv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ActionPanel actionPanel = this.a;
                View view7 = actionPanel.l;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentRoot");
                    view7 = null;
                }
                actionPanel.f = view7.getHeight();
            }
        });
        RecyclerView recyclerView = this.n;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvDislike");
            recyclerView = null;
        }
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setLayoutManager(new WrapGridLayoutManager(context) { // from class: X.1BCZ
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, 2);
                Intrinsics.checkNotNullParameter(context, "context");
            }
        });
        RecyclerView recyclerView2 = this.p;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFeedback");
            recyclerView2 = null;
        }
        final Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        recyclerView2.setLayoutManager(new WrapGridLayoutManager(context2) { // from class: X.1BCZ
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
        C2204931BBg c2CardConfiguration2 = getC2CardConfiguration();
        if (c2CardConfiguration2 != null && c2CardConfiguration2.LJIIIIZZ) {
            RecyclerView recyclerView3 = this.n;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvDislike");
                recyclerView3 = null;
            }
            final List<C1BBZ> list = this.s;
            recyclerView3.setAdapter(new RecyclerView.Adapter<C1BBT>(this, list) { // from class: X.1BBe
                public final List<C1BBZ> a;
                public final /* synthetic */ ActionPanel b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(list, "items");
                    this.b = this;
                    this.a = list;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
                    Integer numValueOf2;
                    C1BBT holder = (C1BBT) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C1BBZ item = this.a.get(i3);
                    holder.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.b = item;
                    holder.a.setText(item.LIZ());
                    holder.a.setContentDescription(holder.d.getContext().getString(R.string.__res_0x7f110f36, item.LIZ()));
                    C2ViewHelper c2ViewHelper2 = C2ViewHelper.LIZ;
                    C2204931BBg c2204931BBg = (C2204931BBg) holder.c.getValue();
                    if (c2204931BBg != null) {
                        numValueOf2 = Integer.valueOf(c2204931BBg.LJIJJLI);
                    } else {
                        numValueOf2 = null;
                    }
                    RoundStateButton roundStateButton = holder.a;
                    c2ViewHelper2.getClass();
                    C2ViewHelper.LJI(roundStateButton, numValueOf2);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    ActionPanel actionPanel = this.b;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1109, parent, false);
                    int i4 = this.b.I;
                    if (i4 == 1) {
                        C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else if (i4 == 2) {
                        C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else if (LargeFontModeService.LIZ().isLargeFontMode()) {
                        C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
                    return new C1BBT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, actionPanel);
                }
            });
            RecyclerView recyclerView4 = this.p;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvFeedback");
                recyclerView4 = null;
            }
            final List<C1BBZ> list2 = this.u;
            recyclerView4.setAdapter(new RecyclerView.Adapter<C1BBT>(this, list2) { // from class: X.1BBe
                public final List<C1BBZ> a;
                public final /* synthetic */ ActionPanel b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(list2, "items");
                    this.b = this;
                    this.a = list2;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
                    Integer numValueOf2;
                    C1BBT holder = (C1BBT) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C1BBZ item = this.a.get(i3);
                    holder.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.b = item;
                    holder.a.setText(item.LIZ());
                    holder.a.setContentDescription(holder.d.getContext().getString(R.string.__res_0x7f110f36, item.LIZ()));
                    C2ViewHelper c2ViewHelper2 = C2ViewHelper.LIZ;
                    C2204931BBg c2204931BBg = (C2204931BBg) holder.c.getValue();
                    if (c2204931BBg != null) {
                        numValueOf2 = Integer.valueOf(c2204931BBg.LJIJJLI);
                    } else {
                        numValueOf2 = null;
                    }
                    RoundStateButton roundStateButton = holder.a;
                    c2ViewHelper2.getClass();
                    C2ViewHelper.LJI(roundStateButton, numValueOf2);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    ActionPanel actionPanel = this.b;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1109, parent, false);
                    int i4 = this.b.I;
                    if (i4 == 1) {
                        C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else if (i4 == 2) {
                        C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else if (LargeFontModeService.LIZ().isLargeFontMode()) {
                        C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
                    return new C1BBT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, actionPanel);
                }
            });
            return;
        }
        RecyclerView recyclerView5 = this.n;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvDislike");
            recyclerView5 = null;
        }
        final List<C1BBZ> list3 = this.r;
        recyclerView5.setAdapter(new RecyclerView.Adapter<C1BBT>(this, list3) { // from class: X.1BBe
            public final List<C1BBZ> a;
            public final /* synthetic */ ActionPanel b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(list3, "items");
                this.b = this;
                this.a = list3;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
                Integer numValueOf2;
                C1BBT holder = (C1BBT) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1BBZ item = this.a.get(i3);
                holder.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                holder.b = item;
                holder.a.setText(item.LIZ());
                holder.a.setContentDescription(holder.d.getContext().getString(R.string.__res_0x7f110f36, item.LIZ()));
                C2ViewHelper c2ViewHelper2 = C2ViewHelper.LIZ;
                C2204931BBg c2204931BBg = (C2204931BBg) holder.c.getValue();
                if (c2204931BBg != null) {
                    numValueOf2 = Integer.valueOf(c2204931BBg.LJIJJLI);
                } else {
                    numValueOf2 = null;
                }
                RoundStateButton roundStateButton = holder.a;
                c2ViewHelper2.getClass();
                C2ViewHelper.LJI(roundStateButton, numValueOf2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                ActionPanel actionPanel = this.b;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1109, parent, false);
                int i4 = this.b.I;
                if (i4 == 1) {
                    C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else if (i4 == 2) {
                    C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else if (LargeFontModeService.LIZ().isLargeFontMode()) {
                    C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
                return new C1BBT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, actionPanel);
            }
        });
        RecyclerView recyclerView6 = this.p;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFeedback");
            recyclerView6 = null;
        }
        final List<C1BBZ> list4 = this.f8801t;
        recyclerView6.setAdapter(new RecyclerView.Adapter<C1BBT>(this, list4) { // from class: X.1BBe
            public final List<C1BBZ> a;
            public final /* synthetic */ ActionPanel b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(list4, "items");
                this.b = this;
                this.a = list4;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
                Integer numValueOf2;
                C1BBT holder = (C1BBT) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1BBZ item = this.a.get(i3);
                holder.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                holder.b = item;
                holder.a.setText(item.LIZ());
                holder.a.setContentDescription(holder.d.getContext().getString(R.string.__res_0x7f110f36, item.LIZ()));
                C2ViewHelper c2ViewHelper2 = C2ViewHelper.LIZ;
                C2204931BBg c2204931BBg = (C2204931BBg) holder.c.getValue();
                if (c2204931BBg != null) {
                    numValueOf2 = Integer.valueOf(c2204931BBg.LJIJJLI);
                } else {
                    numValueOf2 = null;
                }
                RoundStateButton roundStateButton = holder.a;
                c2ViewHelper2.getClass();
                C2ViewHelper.LJI(roundStateButton, numValueOf2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                ActionPanel actionPanel = this.b;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1109, parent, false);
                int i4 = this.b.I;
                if (i4 == 1) {
                    C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else if (i4 == 2) {
                    C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else if (LargeFontModeService.LIZ().isLargeFontMode()) {
                    C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
                return new C1BBT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, actionPanel);
            }
        });
    }
}
