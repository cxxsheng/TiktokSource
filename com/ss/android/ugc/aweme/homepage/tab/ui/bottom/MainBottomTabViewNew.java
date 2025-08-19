package com.ss.android.ugc.aweme.homepage.tab.ui.bottom;

import O.O;
import X.AbstractC837770Wmy;
import X.C0X7J;
import X.C0XNL;
import X.C14FI;
import X.C14HE;
import X.C1681980tlJ;
import X.C1BWJ;
import X.C2207811BMi;
import X.C2369609Ad;
import X.C2369709Ae;
import X.C853480XTj;
import X.C920003bv;
import X.C951803h3;
import X.InterfaceC2209571BTc;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.jato.views.LayoutHookHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.AniType;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.experiment.FixSizeMeasureOpt;
import com.ss.android.ugc.aweme.experiment.HpTabBarDisableManualReleaseBitmapExp;
import com.ss.android.ugc.aweme.experiment.HpTabBarSupportsTransparentSkinExp;
import com.ss.android.ugc.aweme.homepage.skin.HomepageBottomSkinManager;
import com.ss.android.ugc.aweme.main.experiment.BottomBackgroundColorSettings;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.main.experiment.SimulateColorChangeExperiment;
import com.ss.android.ugc.aweme.power.ab.BottomBarColorResumeAB;
import com.ss.android.ugc.aweme.utils.NavigationBarColorCaller;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MainBottomTabViewNew extends FrameLayout implements LayoutHookHelper.ViewInterface, InterfaceC2209571BTc {
    public static final /* synthetic */ int x = 0;
    public final String a;
    public final DuxImageView b;
    public final View c;
    public View d;
    public C951803h3 e;
    public final int f;
    public Map<String, Integer> g;
    public final AnimatorSet h;
    public final AnimatorSet i;
    public boolean j;
    public final C1681980tlJ k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f10390m;
    public Drawable n;
    public final HashMap<Integer, Pair<Drawable, Drawable>> o;
    public HashMap<String, Bitmap> p;
    public HashMap<String, Bitmap> q;
    public boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public int f10391t;
    public final Lazy u;
    public LayoutHookHelper v;
    public final long w;

    @Override // com.bytedance.common.jato.views.LayoutHookHelper.ViewInterface
    public final void requestLayoutDelegate() {
        super.requestLayout();
    }

    public final void LJIIIZ() {
        this.b.setBackground(null);
    }

    private final AbstractC837770Wmy getAntiBurnManager() {
        return (AbstractC837770Wmy) this.s.getValue();
    }

    private final C14FI getBgLoadListener() {
        return (C14FI) this.u.getValue();
    }

    public final float getMaskAlpha() {
        LIZJ();
        View view = this.d;
        if (view != null) {
            return view.getAlpha();
        }
        return 0.0f;
    }

    public static boolean LJI() {
        if (((Boolean) HpTabBarSupportsTransparentSkinExp.LIZ.getValue()).booleanValue() && HomepageBottomSkinManager.LIZ.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2207811BMi.LIZIZ.LIZLLL(this.a, "onAttachedToWindow");
        LJIIJ();
        AbstractC837770Wmy antiBurnManager = getAntiBurnManager();
        if (antiBurnManager != null) {
            antiBurnManager.LIZJ(new WeakReference<>(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2207811BMi.LIZIZ.LIZLLL(this.a, "onDetachedFromWindow");
        LJIIIIZZ();
        HomepageBottomSkinManager.LIZ.LJII();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        LayoutHookHelper layoutHookHelper;
        if (FixSizeMeasureOpt.LIZ() && (layoutHookHelper = this.v) != null) {
            layoutHookHelper.proxyRequestLayout(true);
        } else {
            super.requestLayout();
        }
    }

    private final Map<String, Integer> getBgColorConfig() {
        Map<String, Integer> map = this.g;
        if (map.isEmpty()) {
            Map<String, Integer> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("night", Integer.valueOf(LIZIZ(true, false))), TuplesKt.to("light", Integer.valueOf(LIZIZ(false, false))));
            this.g = mapMapOf;
            return mapMapOf;
        }
        return map;
    }

    private final int getBgColorNight() {
        if (ScreenInBurnStrategyV6Experiment.LIZ()) {
            int iIntValue = ((Number) BottomBackgroundColorSettings.LIZ.getValue()).intValue();
            if (iIntValue != 22) {
                if (iIntValue != 30) {
                    if (iIntValue == 32) {
                        return R.color.__res_0x7f060142;
                    }
                    return R.color.ConstBGInverse;
                }
                return R.color.__res_0x7f060141;
            }
            return R.color.__res_0x7f06011b;
        }
        return R.color.ConstBGInverse;
    }

    public final void LIZJ() {
        if (this.d == null) {
            View view = new View(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
            view.setBackgroundColor(ResourcesCompat.getColor(view.getContext().getResources(), R.color.__res_0x7f0603d9, view.getContext().getTheme()));
            view.setVisibility(8);
            this.d = view;
            addView(view);
        }
    }

    public final void LJIIJ() {
        if (this.f10390m != null && this.n != null && this.p != null && this.q != null) {
            return;
        }
        ConfigMode configMode = ConfigMode.NORMAL;
        HomepageBottomSkinManager homepageBottomSkinManager = HomepageBottomSkinManager.LIZ;
        homepageBottomSkinManager.getClass();
        if (!HomepageBottomSkinManager.LJIIJJI(configMode)) {
            return;
        }
        homepageBottomSkinManager.LJIIIZ(configMode);
        homepageBottomSkinManager.LJ(getBgLoadListener());
    }

    public final void LIZLLL() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "translationY", 0.0f, getMeasuredHeight());
        setPivotY(getMeasuredHeight());
        this.i.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(this.i, new Animator.AnimatorListener() { // from class: X.1BVy
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(8);
                this.a.setTranslationY(r1.getMeasuredHeight());
                this.a.setAlpha(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(8);
                this.a.setTranslationY(r1.getMeasuredHeight());
                this.a.setAlpha(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(0);
                this.a.setTranslationY(0.0f);
                this.a.setAlpha(1.0f);
            }
        });
        this.i.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public final void LJ() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "translationY", getMeasuredHeight(), 0.0f);
        setPivotY(getMeasuredHeight());
        this.h.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(this.h, new Animator.AnimatorListener() { // from class: X.1BVz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(0);
                this.a.setTranslationY(0.0f);
                this.a.setAlpha(1.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(0);
                this.a.setTranslationY(0.0f);
                this.a.setAlpha(1.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(0);
                this.a.setTranslationY(r1.getMeasuredHeight());
                this.a.setAlpha(0.0f);
            }
        });
        this.h.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public final void LJIIIIZZ() {
        Collection<Bitmap> collectionValues;
        Collection<Bitmap> collectionValues2;
        if (!((Boolean) HpTabBarDisableManualReleaseBitmapExp.LIZ.getValue()).booleanValue()) {
            try {
                HashMap<String, Bitmap> map = this.p;
                if (map != null && (collectionValues2 = map.values()) != null) {
                    for (Bitmap bitmap : collectionValues2) {
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                    }
                }
                HashMap<String, Bitmap> map2 = this.q;
                if (map2 != null && (collectionValues = map2.values()) != null) {
                    for (Bitmap bitmap2 : collectionValues) {
                        if (!bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.ui.bot.mai18", "releaseBackgroundRes", "java/lang/Throwable", ProfileManager.VERSION);
                C2207811BMi.LIZIZ.LIZ(this.a, O.C("releaseBackgroundRes ", th.getMessage()));
            }
        }
        HashMap<String, Bitmap> map3 = this.p;
        if (map3 != null) {
            map3.clear();
        }
        HashMap<String, Bitmap> map4 = this.q;
        if (map4 != null) {
            map4.clear();
        }
        this.o.clear();
        this.f10390m = null;
        this.n = null;
        HomepageBottomSkinManager.LIZ.LJII();
    }

    public final void LJIIL(int i) {
        setHasFixSize(false);
        super.setVisibility(i);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        LJIIJJI(i, Integer.MIN_VALUE, false);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (!C0X7J.LJI().s) {
            super.setAlpha(f);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        if (i == 0 && !LJI()) {
            LJIIIZ();
        }
    }

    public final void setMaskAlpha(float f) {
        LIZJ();
        View view = this.d;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void setMaskVisibility(int i) {
        LIZJ();
        View view = this.d;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    @Override // X.InterfaceC2209571BTc
    public void setHasFixSize(boolean z) {
        if (FixSizeMeasureOpt.LIZ() && FixSizeMeasureOpt.LIZIZ) {
            if (this.v == null) {
                this.v = new LayoutHookHelper("MainBottomTabViewNew", this);
            }
            LayoutHookHelper layoutHookHelper = this.v;
            if (layoutHookHelper != null) {
                layoutHookHelper.setSkipMeasure(z);
            }
        }
    }

    public final void setMaskBackground(int i) {
        LIZJ();
        View view = this.d;
        if (view != null) {
            view.setBackgroundColor(ResourcesCompat.getColor(getContext().getResources(), i, getContext().getTheme()));
        }
    }

    public static Drawable LJII(Drawable drawable) {
        if (drawable != null && (drawable instanceof ColorDrawable)) {
            int color = ((ColorDrawable) drawable).getColor();
            BottomBarColorResumeAB.LIZ.getClass();
            if (BottomBarColorResumeAB.LIZ() && color == ((Number) BottomBarColorResumeAB.LIZLLL.getValue()).intValue()) {
                return new ColorDrawable(((Number) BottomBarColorResumeAB.LJ.getValue()).intValue());
            }
            return drawable;
        }
        return drawable;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.bot.mai18", "com_ss_android_ugc_aweme_homepage_tab_ui_bottom_MainBottomTabViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILIIL(C951803h3 c951803h3) {
        final View view;
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBottomTabCoverView mCoverViewConfig: ");
        sb.append(this.e);
        sb.append(", config: ");
        sb.append(c951803h3);
        c2207811BMi.LIZLLL(str, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.e, c951803h3)) {
            return;
        }
        C951803h3 c951803h32 = this.e;
        AniType aniType = null;
        if (c951803h32 != null) {
            view = c951803h32.LIZJ;
        } else {
            view = null;
        }
        if (c951803h3 != null) {
            aniType = c951803h3.LIZLLL;
        }
        final ALambdaS526S0200000_1 aLambdaS526S0200000_1 = new ALambdaS526S0200000_1(this, c951803h3, 38);
        if (view == null) {
            aLambdaS526S0200000_1.invoke();
        } else if (aniType == AniType.ALPHA) {
            view.setAlpha(1.0f);
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = view.animate().alpha(0.0f).setDuration(this.w).withEndAction(new Runnable() { // from class: X.03ox
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.LJIIIZ(view);
                    Function0<Unit> function0 = aLambdaS526S0200000_1;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorWithEndAction, "withEndAction(...)");
            viewPropertyAnimatorWithEndAction.start();
        } else {
            ViewExtensionsKt.LJIIIZ(view);
            aLambdaS526S0200000_1.invoke();
        }
        this.e = c951803h3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (((C1BWJ.LIZ().getFixTouchArea() && this.c.getTranslationX() > 0.0f) || this.c.getTranslationY() > 0.0f) && ev.getX() >= this.c.getLeft() && ev.getX() <= this.c.getRight() && ev.getY() >= this.c.getTop() && ev.getY() <= this.c.getBottom()) {
            ev.offsetLocation(this.c.getTranslationX(), this.c.getTranslationY());
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        int color;
        Integer numValueOf;
        ColorDrawable colorDrawable;
        ColorDrawable colorDrawable2;
        super.setBackground(LJII(drawable));
        boolean z = drawable instanceof ColorDrawable;
        String strCurrentShowTab = null;
        if (z && (colorDrawable2 = (ColorDrawable) drawable) != null) {
            color = colorDrawable2.getColor();
        } else {
            color = 0;
        }
        String string = new Throwable().getStackTrace()[1].toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (C2369609Ad.LIZ(color, string, getBgColorConfig())) {
            Integer numValueOf2 = Integer.valueOf(color);
            if (z && (colorDrawable = (ColorDrawable) drawable) != null) {
                numValueOf = Integer.valueOf(colorDrawable.getColor());
            } else {
                numValueOf = null;
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            }
            C2369609Ad.LIZIZ(new C2369709Ae(numValueOf2, "set_background", numValueOf, string, strCurrentShowTab));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        int color;
        Integer numValueOf;
        ColorDrawable colorDrawable;
        ColorDrawable colorDrawable2;
        Drawable drawableLJII = LJII(drawable);
        super.setBackgroundDrawable(drawableLJII);
        if (drawableLJII == null && !LJI()) {
            LJIIIZ();
        }
        boolean z = drawable instanceof ColorDrawable;
        String strCurrentShowTab = null;
        if (z && (colorDrawable2 = (ColorDrawable) drawable) != null) {
            color = colorDrawable2.getColor();
        } else {
            color = 0;
        }
        String string = new Throwable().getStackTrace()[1].toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (C2369609Ad.LIZ(color, string, getBgColorConfig())) {
            Integer numValueOf2 = Integer.valueOf(color);
            if (z && (colorDrawable = (ColorDrawable) drawable) != null) {
                numValueOf = Integer.valueOf(colorDrawable.getColor());
            } else {
                numValueOf = null;
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            }
            C2369609Ad.LIZIZ(new C2369709Ae(numValueOf2, "set_background_drawable", numValueOf, string, strCurrentShowTab));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainBottomTabViewNew(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "MainBottomTabViewNew";
        this.f = R.color.BGReverse;
        this.g = MapsKt__MapsKt.emptyMap();
        this.h = new AnimatorSet();
        this.i = new AnimatorSet();
        this.l = true;
        this.o = new HashMap<>();
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(353));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 806));
        this.w = 200L;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1551, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a_x_res_0x7f0a0c61);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bxd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        setClipChildren(false);
        this.k = new C1681980tlJ(this, getVisibility());
        LJIIJ();
    }

    public final void LJFF(boolean z) {
        Pair<Drawable, Drawable> pair;
        HomepageBottomSkinManager homepageBottomSkinManager = HomepageBottomSkinManager.LIZ;
        if (homepageBottomSkinManager.LJI()) {
            ALog.i(this.a, "do reset, because current not in target tab");
            LJIIIZ();
            return;
        }
        int measuredWidth = getMeasuredWidth();
        if (measuredWidth == 0) {
            pair = TuplesKt.to(this.n, this.f10390m);
        } else if (this.o.containsKey(Integer.valueOf(measuredWidth))) {
            pair = this.o.get(Integer.valueOf(measuredWidth));
            if (pair == null) {
                pair = TuplesKt.to(this.n, this.f10390m);
            }
        } else {
            Drawable drawableLJFF = homepageBottomSkinManager.LJFF(measuredWidth, this.q);
            if (drawableLJFF == null) {
                drawableLJFF = this.n;
            }
            Drawable drawableLJFF2 = homepageBottomSkinManager.LJFF(measuredWidth, this.p);
            if (drawableLJFF2 == null) {
                drawableLJFF2 = this.f10390m;
            }
            this.o.put(Integer.valueOf(measuredWidth), TuplesKt.to(drawableLJFF, drawableLJFF2));
            pair = TuplesKt.to(drawableLJFF, drawableLJFF2);
        }
        Drawable first = pair.getFirst();
        if (first == null) {
            first = this.n;
        }
        Drawable second = pair.getSecond();
        if ((second != null || (second = this.f10390m) != null) && first != null) {
            if (!LJI()) {
                if (getBackground() == null) {
                    LJIIIZ();
                    return;
                } else if (getBackground().getAlpha() == 0) {
                    LJIIIZ();
                    return;
                }
            }
            if (z) {
                this.b.setBackground(first);
            } else {
                this.b.setBackground(second);
            }
            homepageBottomSkinManager.LIZLLL(z);
            BottomBarColorResumeAB.LIZ.getClass();
            if (!((Boolean) BottomBarColorResumeAB.LIZJ.getValue()).booleanValue()) {
                return;
            }
            LJIIIZ();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        int color;
        ColorDrawable colorDrawable;
        BottomBarColorResumeAB.LIZ.getClass();
        if (BottomBarColorResumeAB.LIZ() && i == ((Number) BottomBarColorResumeAB.LIZLLL.getValue()).intValue()) {
            color = ((Number) BottomBarColorResumeAB.LJ.getValue()).intValue();
        } else {
            color = i;
        }
        super.setBackgroundColor(color);
        Activity activity = ViewUtils.getActivity(getContext());
        if (color == 0) {
            if (!LJI()) {
                LJIIIZ();
            }
            C853480XTj.LIZ(activity, ViewCompat.MEASURED_STATE_MASK, NavigationBarColorCaller.BOTTOM_TAB_SET_BACKGROUND, true, null);
            return;
        }
        if (!this.r) {
            String string = new Throwable().getStackTrace()[1].toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (C2369609Ad.LIZ(i, string, getBgColorConfig())) {
                Integer numValueOf = Integer.valueOf(i);
                Drawable background = getBackground();
                String strCurrentShowTab = null;
                if ((background instanceof ColorDrawable) && (colorDrawable = (ColorDrawable) background) != null) {
                    color = colorDrawable.getColor();
                }
                Integer numValueOf2 = Integer.valueOf(color);
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    strCurrentShowTab = bottomTabAbility.currentShowTab();
                }
                C2369609Ad.LIZIZ(new C2369709Ae(numValueOf, "set_background_color", numValueOf2, string, strCurrentShowTab));
            }
        }
        C853480XTj.LIZ(activity, i, NavigationBarColorCaller.BOTTOM_TAB_SET_BACKGROUND, true, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setHasFixSize(true);
    }

    public final int LIZIZ(boolean z, boolean z2) {
        int bgColorNight;
        Integer numLIZ;
        if (z) {
            if (z2) {
                int i = C14HE.LJIIL;
                if (C920003bv.LIZ.LJJ()) {
                    bgColorNight = getBgColorNight();
                } else {
                    bgColorNight = R.color.SDQuaternary;
                }
            } else {
                bgColorNight = getBgColorNight();
            }
        } else {
            bgColorNight = this.f;
        }
        if (SimulateColorChangeExperiment.LIZ() && bgColorNight == getBgColorNight() && (numLIZ = BottomBackgroundColorSettings.LIZ()) != null) {
            int iIntValue = numLIZ.intValue();
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBottomColor() = ");
            sb.append(iIntValue);
            sb.append(", argb = ");
            sb.append(Integer.toHexString(iIntValue));
            sb.append(", from screenInBurnStrategyV6");
            ALog.i(str, StringBuilderCache.release(sb));
            return iIntValue;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), bgColorNight);
    }

    public final Boolean LJIIJJI(int i, int i2, boolean z) {
        if (i2 == Integer.MIN_VALUE) {
            i2 = -2147483647;
        }
        return Boolean.valueOf(this.k.LIZIZ(i, i2, z, new ALambdaS930S0100000_46(this, 489)));
    }

    public final void LIZ(boolean z, boolean z2, Integer num) {
        boolean z3;
        if (num != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.r = z3;
        this.l = z;
        int iLIZIZ = LIZIZ(z, z2);
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.a);
        sb.append("]changeColor: color ");
        sb.append(num);
        sb.append(", endColor ");
        sb.append(iLIZIZ);
        c2207811BMi.LIZLLL("HsBottomTabVisibility", StringBuilderCache.release(sb));
        if (num != null) {
            iLIZIZ = num.intValue();
        }
        setBackgroundColor(iLIZIZ);
        this.r = false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f10391t != getMeasuredWidth()) {
            this.f10391t = getMeasuredWidth();
            LJFF(this.l);
        }
    }
}
