package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike;

import X.C0ME3;
import X.C0MEI;
import X.C0XIN;
import X.C0XNL;
import X.C1230000i0J;
import X.C1AIF;
import X.C1BBU;
import X.C1BBZ;
import X.C1BC5;
import X.C2204881BBb;
import X.C2204901BBd;
import X.C2204961BBj;
import X.InterfaceC1231300i2P;
import X.InterpolatorC699100RNp;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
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
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.core.view.KeyEventDispatcher;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2feed.exp.C2CardLargeFontExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecommendExp;
import com.ss.android.ugc.aweme.c2page.common.exp.C2UiOptExp;
import com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dislike.ActionAnchor;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike.C2ActionPanel;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes42.dex */
public final class C2ActionPanel extends FrameLayout {
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f8813J;
    public static final int K;
    public float A;
    public boolean B;
    public boolean C;
    public int D;
    public Job E;
    public final C1AIF F;
    public final C1BBU a;
    public final Boolean b;
    public final int c;
    public boolean d;
    public boolean e;
    public int f;
    public View g;
    public View h;
    public ActionAnchor i;
    public ActionAnchor j;
    public View k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f8814m;
    public ScrollView n;
    public final List<C1BBZ> o;
    public final List<C1BBZ> p;
    public final List<C1BBZ> q;
    public final List<C1BBZ> r;
    public Aweme s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f8815t;
    public final Rect u;
    public final Point v;
    public final Lazy w;
    public C2204881BBb x;
    public final Lazy y;
    public float z;

    public final C1BBU getFeedContext() {
        return this.a;
    }

    public final int getScreenWidth() {
        return this.c;
    }

    private final int getAnchorMinX() {
        return ((Number) this.w.getValue()).intValue();
    }

    private final InterpolatorC699100RNp getInterpolator() {
        return (InterpolatorC699100RNp) this.y.getValue();
    }

    public final int LIZ() {
        int i = this.D;
        if (i == 1) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (i == 2) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void LIZLLL() {
        C0XIN c0xin;
        if (getParent() != null) {
            this.a.LIZJ().M70(new C0MEI(false), IDispatcher.EventType.NONE);
            LJFF(new ALambdaS877S0100000_46(this, 247), false);
            if (this.a.LJIIIZ().LJIIJ) {
                KeyEventDispatcher.Component activity = this.a.getFragment().getActivity();
                if (activity != null && (activity instanceof C0XIN) && (c0xin = (C0XIN) activity) != null) {
                    c0xin.unRegisterActivityOnKeyDownListener(this.F);
                } else {
                    setOnKeyListener(null);
                }
            }
        }
    }

    static {
        float f = 268;
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        G = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 20;
        H = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        UtilsKt.LIZ(12.0f);
        f8813J = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        K = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.dis1.C2ActionPanel", "com_ss_android_ugc_aweme_c2page_impl_newarchitecture_dislike_C2ActionPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(final Function0 function0, boolean z) {
        boolean z2;
        float f;
        float f2;
        float f3;
        if (z) {
            if (this.B) {
                return;
            }
        } else if (this.C) {
            return;
        }
        this.B = z;
        if (!z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.C = z2;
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
        ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f3, f2, f3, 1, this.z, 1, this.A);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(200L);
        animationSet.setInterpolator(getInterpolator());
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.1BBw
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                C2ActionPanel c2ActionPanel = this.a;
                c2ActionPanel.B = false;
                c2ActionPanel.C = false;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0590 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05dd A[LOOP:5: B:251:0x05d7->B:253:0x05dd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05f9  */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C2205001BBn r18, X.C2204881BBb r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike.C2ActionPanel.LJ(X.1BBn, X.1BBb):void");
    }

    public static final void LIZJ(C2ActionPanel c2ActionPanel, String str, List<? extends C1BBZ> list) {
        LinearLayout linearLayout = c2ActionPanel.f8814m;
        ViewGroup viewGroup = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optList");
            linearLayout = null;
        }
        Context context = c2ActionPanel.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setGravity(16);
        duxTextView.setTextSize(1, 15.0f);
        duxTextView.setText(str);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextPrimary));
        duxTextView.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.getPaint().setFakeBoldText(true);
        if (str.length() == 0) {
            duxTextView.setVisibility(8);
        }
        if (C2CardLargeFontExp.LIZ()) {
            C2CardLargeFontExp.LIZJ(duxTextView, 15.0f, 16.0f, 17.0f);
        } else {
            C2ViewHelper.LIZ.getClass();
            C2ViewHelper.LJI(duxTextView, 2);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        linearLayout.addView(duxTextView, layoutParams);
        LinearLayout linearLayout2 = c2ActionPanel.f8814m;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optList");
        } else {
            viewGroup = linearLayout2;
        }
        GridLayout gridLayout = new GridLayout(c2ActionPanel.getContext());
        gridLayout.setColumnCount(2);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            new C2204901BBd(c2ActionPanel, gridLayout, (C1BBZ) it.next());
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        viewGroup.addView(gridLayout, layoutParams2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2ActionPanel(C1BBU feedContext, Boolean bool, int i) throws Throwable {
        int i2;
        C2204961BBj c2204961BBjLIZ;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZJ;
        String strLJIIJJI;
        String strLJIIIZ;
        String strLJIIJ;
        String strLIZ;
        Job jobWE0;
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
        super(feedContext.getContext());
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a = feedContext;
        this.b = bool;
        this.c = i;
        boolean z = !feedContext.LIZLLL();
        this.e = z;
        if (z) {
            i2 = i - (f8813J * 2);
        } else {
            i2 = K;
        }
        this.f = i2;
        C1BC5 c1bc5LIZJ = C2RecommendExp.LIZ().LIZJ();
        if (c1bc5LIZJ != null) {
            c2204961BBjLIZ = c1bc5LIZJ.LIZ();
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
        this.o = arrayList;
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
        this.p = arrayList2;
        C1BBZ[] c1bbzArr = new C1BBZ[4];
        FeedDislikeParam.FeedbackType feedbackType = FeedDislikeParam.FeedbackType.AD;
        String str4 = "疑似广告";
        c1bbzArr[0] = new C1BBZ(feedbackType, (c2204961BBjLIZ == null || (strLIZ2 = c2204961BBjLIZ.LIZ()) == null) ? "疑似广告" : strLIZ2);
        FeedDislikeParam.FeedbackType feedbackType2 = FeedDislikeParam.FeedbackType.SIMILAR;
        String str5 = "相似过多";
        c1bbzArr[1] = new C1BBZ(feedbackType2, (c2204961BBjLIZ == null || (strLJIIJ2 = c2204961BBjLIZ.LJIIJ()) == null) ? "相似过多" : strLJIIJ2);
        FeedDislikeParam.FeedbackType feedbackType3 = FeedDislikeParam.FeedbackType.SEX;
        String str6 = "色情低俗";
        c1bbzArr[2] = new C1BBZ(feedbackType3, (c2204961BBjLIZ == null || (strLJIIIZ2 = c2204961BBjLIZ.LJIIIZ()) == null) ? "色情低俗" : strLJIIIZ2);
        FeedDislikeParam.FeedbackType feedbackType4 = FeedDislikeParam.FeedbackType.UNCOMFORTABLE;
        c1bbzArr[3] = new C1BBZ(feedbackType4, (c2204961BBjLIZ == null || (strLJIIJJI2 = c2204961BBjLIZ.LJIIJJI()) == null) ? "内容不适" : strLJIIJJI2);
        this.q = CollectionsKt__CollectionsKt.mutableListOf(c1bbzArr);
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
            if (c2204961BBjLIZ != null && (strLJIIIZ = c2204961BBjLIZ.LJIIIZ()) != null) {
                str6 = strLJIIIZ;
            }
            arrayList3.add(new C1BBZ(feedbackType3, str6));
            arrayList3.add(new C1BBZ(feedbackType4, (c2204961BBjLIZ == null || (strLJIIJJI = c2204961BBjLIZ.LJIIJJI()) == null) ? "内容不适" : strLJIIJJI));
        }
        this.r = arrayList3;
        this.u = new Rect();
        this.v = new Point();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(136));
        this.x = new C2204881BBb("");
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(137));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d10fa, this, true);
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
        this.f8814m = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.snj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.n = (ScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        if (TiktokSkinHelper.isNightMode() && ((Boolean) C2UiOptExp.LIZ.getValue()).booleanValue()) {
            View view = this.k;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentRoot");
                view = null;
            }
            view.setBackgroundResource(R.drawable.__res_0x7f081eba);
            ActionAnchor actionAnchor = this.i;
            if (actionAnchor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topAnchor");
                actionAnchor = null;
            }
            actionAnchor.setTriangleSrcCompat(R.drawable.__res_0x7f081ebd);
        }
        if (feedContext.LIZLLL()) {
            if (i >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 600, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) && i <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1023, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                View view2 = this.h;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
                    view2 = null;
                }
                float f = 472;
                IndicatorExternalsKt.LIZ(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                this.f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                this.D = 1;
            } else if (i >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1024, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                View view3 = this.h;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
                    view3 = null;
                }
                float f2 = 615;
                IndicatorExternalsKt.LIZ(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                this.f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                this.D = 2;
            } else {
                View view4 = this.h;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionRoot");
                    view4 = null;
                }
                IndicatorExternalsKt.LIZ(view4, -1);
                this.e = true;
            }
        }
        ImageView imageView = this.l;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 334));
        View view5 = this.g;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            view5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS40S0100000_2(this, 1525));
        C2ViewHelper c2ViewHelper = C2ViewHelper.LIZ;
        ImageView imageView2 = this.l;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            imageView2 = null;
        }
        c2ViewHelper.getClass();
        C2ViewHelper.LJI(imageView2, 2);
        if (!feedContext.LJIIIZ().LJIIJ) {
            setOnKeyListener(new View.OnKeyListener() { // from class: X.1ANG
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view6, int i3, KeyEvent keyEvent) {
                    if (i3 != 4 || keyEvent == null || keyEvent.getAction() != 1) {
                        return false;
                    }
                    this.a.LIZLLL();
                    return true;
                }
            });
        }
        C0ME3 c0me3LIZJ = feedContext.LIZJ();
        if ((c0me3LIZJ instanceof InterfaceC1231300i2P) && c0me3LIZJ != null) {
            jobWE0 = c0me3LIZJ.WE0(Reflection.getOrCreateKotlinClass(C1230000i0J.class), c0me3LIZJ.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 120));
        } else {
            jobWE0 = null;
        }
        this.E = jobWE0;
        this.F = new C1AIF(this);
    }

    public static final void LIZIZ(C2ActionPanel c2ActionPanel, int i, String str, List<? extends C1BBZ> list) {
        LinearLayout linearLayout = c2ActionPanel.f8814m;
        ViewGroup viewGroup = null;
        ViewGroup viewGroup2 = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optList");
            viewGroup2 = null;
        }
        LinearLayout linearLayout2 = new LinearLayout(c2ActionPanel.getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        Context context = linearLayout2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxImageView duxImageView = new DuxImageView(context, false ? 1 : 0, 6, 0);
        float f = 20;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        duxImageView.setImageResource(i);
        linearLayout2.addView(duxImageView);
        Context context2 = linearLayout2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        DuxTextView duxTextView = new DuxTextView(context2, null, 0);
        duxTextView.setGravity(16);
        duxTextView.setTextSize(1, 15.0f);
        duxTextView.setText(str);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextPrimary));
        duxTextView.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.getPaint().setFakeBoldText(true);
        if (str.length() == 0) {
            duxTextView.setVisibility(8);
        }
        if (C2CardLargeFontExp.LIZ()) {
            C2CardLargeFontExp.LIZJ(duxTextView, 15.0f, 16.0f, 17.0f);
        } else {
            C2ViewHelper.LIZ.getClass();
            C2ViewHelper.LJI(duxTextView, 2);
        }
        linearLayout2.addView(duxTextView);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        viewGroup2.addView(linearLayout2, layoutParams2);
        LinearLayout linearLayout3 = c2ActionPanel.f8814m;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optList");
        } else {
            viewGroup = linearLayout3;
        }
        GridLayout gridLayout = new GridLayout(c2ActionPanel.getContext());
        gridLayout.setColumnCount(2);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            new C2204901BBd(c2ActionPanel, gridLayout, (C1BBZ) it.next());
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        viewGroup.addView(gridLayout, layoutParams3);
    }
}
