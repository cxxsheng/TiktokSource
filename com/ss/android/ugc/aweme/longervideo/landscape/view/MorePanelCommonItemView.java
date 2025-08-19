package com.ss.android.ugc.aweme.longervideo.landscape.view;

import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.InterfaceC2180608Zl;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class MorePanelCommonItemView extends ConstraintLayout implements InterfaceC2180608Zl {
    public static final Lazy<Integer> n = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(154));
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public LottieAnimationView h;
    public int i;
    public boolean j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Boolean> f11113m;

    public final LottieAnimationView getLottieIconView() {
        return this.h;
    }

    public final boolean getShowBottomDivider() {
        return this.j;
    }

    public final int getSortedPriority() {
        return this.i;
    }

    @Override // X.InterfaceC2180608Zl
    public final int priority() {
        return this.i;
    }

    private final View[] getContentViews() {
        return (View[]) this.k.getValue();
    }

    public final View getArrowTailImageView() {
        return (View) this.c.getValue();
    }

    public final View getBottomDivider() {
        return (View) this.f.getValue();
    }

    public final FrameLayout getCustomTailContainer() {
        return (FrameLayout) this.e.getValue();
    }

    public final SmartCircleImageView getIconImageView() {
        return (SmartCircleImageView) this.b.getValue();
    }

    public final DuxSwitch getSwitchTail() {
        return (DuxSwitch) this.d.getValue();
    }

    public final ImageView getTitleHintView() {
        return (ImageView) this.g.getValue();
    }

    public final TextView getTitleTextView() {
        return (TextView) this.a.getValue();
    }

    public final void setLottieIconView(LottieAnimationView lottieAnimationView) {
        this.h = lottieAnimationView;
    }

    public final void setShowBottomDivider(boolean z) {
        this.j = z;
    }

    public final void setSortedPriority(int i) {
        this.i = i;
    }

    public final void setOnClickInterceptor(Function0<Boolean> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.f11113m = interceptor;
    }

    public final void I1(String t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        TextView titleTextView = getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setText(t2);
        }
    }

    public final void setDividerVisibility(int i) {
        View bottomDivider;
        View bottomDivider2 = getBottomDivider();
        if ((bottomDivider2 != null && bottomDivider2.getVisibility() == i) || (bottomDivider = getBottomDivider()) == null) {
            return;
        }
        bottomDivider.setVisibility(i);
    }

    public final void D1(Function1<? super FrameLayout, Unit> customTailBuilder) {
        Intrinsics.checkNotNullParameter(customTailBuilder, "customTailBuilder");
        View arrowTailImageView = getArrowTailImageView();
        if (arrowTailImageView != null) {
            arrowTailImageView.setVisibility(8);
        }
        DuxSwitch switchTail = getSwitchTail();
        if (switchTail != null) {
            switchTail.setVisibility(8);
        }
        FrameLayout customTailContainer = getCustomTailContainer();
        if (customTailContainer != null) {
            customTailContainer.setVisibility(0);
        }
        FrameLayout customTailContainer2 = getCustomTailContainer();
        if (customTailContainer2 != null) {
            customTailBuilder.invoke(customTailContainer2);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.MorePanelCommonItemView", "com_ss_android_ugc_aweme_longervideo_landscape_view_MorePanelCommonItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setGrayedMode(boolean z) {
        int i = 0;
        if (z) {
            View[] contentViews = getContentViews();
            int length = contentViews.length;
            while (i < length) {
                View view = contentViews[i];
                if (view != null) {
                    view.setAlpha(0.5f);
                }
                i++;
            }
            return;
        }
        View[] contentViews2 = getContentViews();
        int length2 = contentViews2.length;
        while (i < length2) {
            View view2 = contentViews2[i];
            if (view2 != null) {
                view2.setAlpha(1.0f);
            }
            i++;
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(this, onClickListener, 773);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            aCListenerS16S0200000_2 = new C0E4J(this, aCListenerS16S0200000_2);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            aCListenerS16S0200000_2 = new OnClickListenerDelegate(this, aCListenerS16S0200000_2);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(aCListenerS16S0200000_2);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    public static void E1(MorePanelCommonItemView morePanelCommonItemView, int i) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
        lightenImageRequestBuilderLoad.into(morePanelCommonItemView.getIconImageView());
        lightenImageRequestBuilderLoad.display();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        ViewGroup viewGroup;
        super.onMeasure(i, i2);
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            int childCount = viewGroup.getChildCount();
            if (childCount > 1 && !Intrinsics.areEqual(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount - 1))) {
                if (this.j) {
                    setDividerVisibility(0);
                    return;
                } else {
                    setDividerVisibility(8);
                    return;
                }
            }
            setDividerVisibility(8);
        }
    }

    public final void H1(boolean z, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        Intrinsics.checkNotNullParameter(onCheckedChangeListener, "onCheckedChangeListener");
        View arrowTailImageView = getArrowTailImageView();
        if (arrowTailImageView != null) {
            arrowTailImageView.setVisibility(8);
        }
        final DuxSwitch switchTail = getSwitchTail();
        if (switchTail != null) {
            switchTail.setVisibility(0);
            switchTail.setChecked(z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(switchTail, onCheckedChangeListener);
            switchTail.setClickable(true);
            if (ViewCompat.isLaidOut(switchTail) && !switchTail.isLayoutRequested()) {
                ViewExtensionsKt.LIZIZ(switchTail, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
            } else {
                switchTail.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.03dF
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        view.removeOnLayoutChangeListener(this);
                        ViewExtensionsKt.LIZIZ(switchTail, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
                    }
                });
            }
        }
        FrameLayout customTailContainer = getCustomTailContainer();
        if (customTailContainer != null) {
            customTailContainer.setVisibility(8);
        }
        this.l = false;
        setForeground(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MorePanelCommonItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 497));
        this.b = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 494));
        this.c = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 490));
        this.d = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 495));
        this.e = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 493));
        this.f = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 491));
        this.g = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 496));
        this.i = -1;
        this.k = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 492));
        this.l = true;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d231b, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ConstraintLayout.LayoutParams(-1, n.getValue().intValue()));
        if (getId() == -1) {
            setId(ViewGroup.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView.<init>()");
        }
        if (this.l) {
            setClickable(true);
            setForeground(new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823")), getBackground(), null));
        }
        SmartCircleImageView iconImageView = getIconImageView();
        if (iconImageView != null) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(0.0f);
            iconImageView.setCircleOptions(builderNewBuilder.build());
        }
        TextView titleTextView = getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setTypeface(Typeface.create("sans-serif", 0));
            titleTextView.setTextSize(1, 14.0f);
        }
        View arrowTailImageView = getArrowTailImageView();
        if (arrowTailImageView != null) {
            arrowTailImageView.setVisibility(0);
        }
        DuxSwitch switchTail = getSwitchTail();
        if (switchTail != null) {
            switchTail.setVisibility(8);
        }
        FrameLayout customTailContainer = getCustomTailContainer();
        if (customTailContainer != null) {
            customTailContainer.setVisibility(8);
        }
        LppAdaptLargeFontModeExp.LIZ.getClass();
        if (LppAdaptLargeFontModeExp.LIZIZ() > 1.0f) {
            LongPressPanelUtils.LJIJ(LongPressPanelUtils.LIZ, getArrowTailImageView(), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 12);
            TextView titleTextView2 = getTitleTextView();
            if (titleTextView2 != null) {
                titleTextView2.setTextSize(0, titleTextView2.getTextSize() * 1.15f);
            }
        } else {
            LongPressPanelUtils.LJIJ(LongPressPanelUtils.LIZ, getArrowTailImageView(), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 12);
        }
        SmartCircleImageView iconImageView2 = getIconImageView();
        if (iconImageView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(iconImageView2);
        }
        TextView titleTextView3 = getTitleTextView();
        if (titleTextView3 != null) {
            ViewGroup.LayoutParams layoutParams = titleTextView3.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginStart(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleTextView3, marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }
}
