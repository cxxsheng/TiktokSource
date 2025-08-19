package com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework;

import X.C0E4J;
import X.C0XNL;
import X.C1090930eO0;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C829940WaL;
import X.InterfaceC1279604sp;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import androidx.core.widget.ImageViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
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
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelRemoveRightArrowExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExpV2;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.sequences.Sequence;

/* loaded from: classes18.dex */
public class LongPressPanelCommonItemView extends ConstraintLayout {
    public static final Lazy<Integer> q = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(118));
    public final LongPressPanelParams.Companion.StyleMode a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9908m;
    public final Lazy n;
    public boolean o;
    public InterfaceC1279604sp p;

    private final View[] getContentViews() {
        return (View[]) this.n.getValue();
    }

    private final View getDarkBottomDivider() {
        return (View) this.f9908m.getValue();
    }

    public final View getArrowTailImageView() {
        return (View) this.d.getValue();
    }

    public final View getBottomDivider() {
        return (View) this.g.getValue();
    }

    public final FrameLayout getCustomTailContainer() {
        return (FrameLayout) this.f.getValue();
    }

    public final FrameLayout getDarkCustomTailContainer() {
        return (FrameLayout) this.l.getValue();
    }

    public final SmartCircleImageView getDarkIconImageView() {
        return (SmartCircleImageView) this.j.getValue();
    }

    public final DuxSwitch getDarkSwitchTail() {
        return (DuxSwitch) this.k.getValue();
    }

    public final TextView getDarkTitleTextView() {
        return (TextView) this.i.getValue();
    }

    public final SmartCircleImageView getIconImageView() {
        return (SmartCircleImageView) this.c.getValue();
    }

    public final DuxSwitch getSwitchTail() {
        return (DuxSwitch) this.e.getValue();
    }

    public final ImageView getTitleHintView() {
        return (ImageView) this.h.getValue();
    }

    public final TextView getTitleTextView() {
        return (TextView) this.b.getValue();
    }

    public final FrameLayout Q1() {
        if (this.a.LIZIZ()) {
            return getDarkCustomTailContainer();
        }
        return getCustomTailContainer();
    }

    public final void f2() {
        if (this.a.LIZIZ()) {
            return;
        }
        View arrowTailImageView = getArrowTailImageView();
        if (arrowTailImageView != null) {
            arrowTailImageView.setVisibility(8);
        }
        DuxSwitch switchTail = getSwitchTail();
        if (switchTail != null) {
            switchTail.setVisibility(8);
        }
    }

    public final void H1() {
        int i;
        if (this.a.LIZIZ()) {
            return;
        }
        View arrowTailImageView = getArrowTailImageView();
        if (arrowTailImageView != null) {
            if (LongPressPanelRemoveRightArrowExp.LIZ()) {
                i = 8;
            } else {
                i = 0;
            }
            arrowTailImageView.setVisibility(i);
        }
        DuxSwitch switchTail = getSwitchTail();
        if (switchTail != null) {
            switchTail.setVisibility(8);
        }
        FrameLayout customTailContainer = getCustomTailContainer();
        if (customTailContainer != null) {
            customTailContainer.setVisibility(8);
        }
    }

    public final void Z1() {
        if (!this.o) {
            return;
        }
        setClickable(true);
        setForeground(new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823")), getBackground(), null));
    }

    @Override // android.view.View
    public void setTouchDelegate(TouchDelegate touchDelegate) {
        super.setTouchDelegate(touchDelegate);
    }

    public final void setOnClickInterceptor(InterfaceC1279604sp interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.p = interceptor;
    }

    public final void X1(Function1<? super SmartCircleImageView, Unit> attrs) {
        SmartCircleImageView iconImageView;
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        if (this.a.LIZIZ()) {
            iconImageView = getDarkIconImageView();
        } else {
            iconImageView = getIconImageView();
        }
        if (iconImageView != null) {
            attrs.invoke(iconImageView);
        }
    }

    public final void d2(int i) {
        TextView titleTextView;
        if (this.a.LIZIZ()) {
            titleTextView = getDarkTitleTextView();
        } else {
            titleTextView = getTitleTextView();
        }
        if (titleTextView != null) {
            titleTextView.setText(ResUtilKt.getString(i));
        }
    }

    public final void e2(String t2) {
        TextView titleTextView;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (this.a.LIZIZ()) {
            titleTextView = getDarkTitleTextView();
        } else {
            titleTextView = getTitleTextView();
        }
        if (titleTextView != null) {
            titleTextView.setText(t2);
        }
    }

    public final void setDividerVisibility(int i) {
        View bottomDivider;
        if (this.a.LIZIZ()) {
            bottomDivider = getDarkBottomDivider();
        } else {
            bottomDivider = getBottomDivider();
        }
        if (bottomDivider != null && bottomDivider.getVisibility() != i) {
            bottomDivider.setVisibility(i);
        }
    }

    public final void I1(int i) {
        TextView titleTextView;
        SmartCircleImageView iconImageView;
        if (this.a.LIZIZ()) {
            titleTextView = getDarkTitleTextView();
        } else {
            titleTextView = getTitleTextView();
        }
        if (this.a.LIZIZ()) {
            iconImageView = getDarkIconImageView();
        } else {
            iconImageView = getIconImageView();
        }
        if (titleTextView != null) {
            titleTextView.setTextColor(i);
        }
        if (iconImageView != null) {
            iconImageView.setColorFilter(i);
        }
    }

    public final void L1(int i) throws Resources.NotFoundException {
        TextView titleTextView;
        SmartCircleImageView iconImageView;
        if (this.a.LIZIZ()) {
            titleTextView = getDarkTitleTextView();
        } else {
            titleTextView = getTitleTextView();
        }
        if (this.a.LIZIZ()) {
            iconImageView = getDarkIconImageView();
        } else {
            iconImageView = getIconImageView();
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        if (titleTextView != null) {
            titleTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        if (iconImageView != null) {
            iconImageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelCommonItemView", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_framework_LongPressPanelCommonItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    public final void D1(ImageView imageView) {
        if (imageView != null && this.a.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
            Drawable drawable = imageView.getDrawable();
            if (Build.VERSION.SDK_INT >= 29) {
                if (drawable != null) {
                    AhaUtil.Companion.getClass();
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    drawable.setColorFilter(new BlendModeColorFilter(C829940WaL.LIZ(context, R.color.__res_0x7f0608d3), BlendMode.SRC_IN));
                }
            } else if (drawable != null) {
                AhaUtil.Companion.getClass();
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                drawable.setColorFilter(C829940WaL.LIZ(context2, R.color.__res_0x7f0608d3), PorterDuff.Mode.SRC_IN);
            }
            imageView.setImageDrawable(drawable);
        }
    }

    public final void E1(TextView textView) {
        int iLJIIIIZZ;
        int iLJIIIIZZ2;
        if (this.a.LIZIZ()) {
            Typeface typeface = null;
            if (textView == null) {
                textView = null;
            }
            TextView darkTitleTextView = getDarkTitleTextView();
            if (darkTitleTextView != null) {
                typeface = darkTitleTextView.getTypeface();
            }
            if (textView != null && typeface != null) {
                textView.setTypeface(typeface);
                textView.setTextSize(1, 13.0f);
                if (this.a.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iLJIIIIZZ2 = C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d3, context);
                } else {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    iLJIIIIZZ2 = C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d7, context2);
                }
                textView.setTextColor(iLJIIIIZZ2);
                return;
            }
            return;
        }
        if (textView == null) {
            return;
        }
        if (this.a.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iLJIIIIZZ = C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d3, context3);
        } else {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            iLJIIIIZZ = C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d7, context4);
        }
        textView.setTextColor(iLJIIIIZZ);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(this, onClickListener, 531);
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

    public final void P1(Function1 customTailBuilder) {
        Sequence<View> children;
        Sequence<View> children2;
        Intrinsics.checkNotNullParameter(customTailBuilder, "customTailBuilder");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, getSwitchTail());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, getDarkSwitchTail());
        if (this.a.LIZIZ()) {
            DuxSwitch darkSwitchTail = getDarkSwitchTail();
            if (darkSwitchTail != null) {
                darkSwitchTail.setVisibility(8);
            }
            FrameLayout darkCustomTailContainer = getDarkCustomTailContainer();
            if (darkCustomTailContainer != null) {
                darkCustomTailContainer.setVisibility(0);
            }
            FrameLayout darkCustomTailContainer2 = getDarkCustomTailContainer();
            if (darkCustomTailContainer2 != null) {
                customTailBuilder.invoke(darkCustomTailContainer2);
            }
            FrameLayout darkCustomTailContainer3 = getDarkCustomTailContainer();
            if (darkCustomTailContainer3 != null && (children2 = ViewGroupKt.getChildren(darkCustomTailContainer3)) != null) {
                for (View view : children2) {
                    if (view instanceof TextView) {
                        E1((TextView) view);
                    }
                    if (view instanceof ImageView) {
                        D1((ImageView) view);
                    }
                }
                return;
            }
            return;
        }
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
        FrameLayout customTailContainer3 = getCustomTailContainer();
        if (customTailContainer3 != null && (children = ViewGroupKt.getChildren(customTailContainer3)) != null) {
            for (View view2 : children) {
                if (view2 instanceof TextView) {
                    E1((TextView) view2);
                }
                if (view2 instanceof ImageView) {
                    D1((ImageView) view2);
                }
            }
        }
    }

    public final void T1(int i, boolean z) {
        SmartCircleImageView iconImageView;
        if (this.a.LIZIZ()) {
            iconImageView = getDarkIconImageView();
        } else {
            iconImageView = getIconImageView();
        }
        if (z && iconImageView != null) {
            iconImageView.clearColorFilter();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
        lightenImageRequestBuilderLoad.into(iconImageView);
        lightenImageRequestBuilderLoad.display();
    }

    public final void V1(Drawable drawable, boolean z) {
        SmartCircleImageView iconImageView;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (this.a.LIZIZ()) {
            iconImageView = getDarkIconImageView();
        } else {
            iconImageView = getIconImageView();
        }
        if (z) {
            if (iconImageView != null) {
                iconImageView.clearColorFilter();
                if (iconImageView != null) {
                    ImageViewCompat.setImageTintList(iconImageView, null);
                    iconImageView.setBackgroundTintList(null);
                } else {
                    return;
                }
            } else {
                return;
            }
        } else if (iconImageView == null) {
            return;
        }
        iconImageView.setImageDrawable(drawable);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        ViewGroup viewGroup;
        super.onMeasure(i, i2);
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            int childCount = viewGroup.getChildCount();
            if (childCount > 1 && !Intrinsics.areEqual(this, ViewGroupKt.get(viewGroup, childCount - 1))) {
                setDividerVisibility(0);
            } else {
                setDividerVisibility(8);
            }
        }
    }

    public final void a2(boolean z, final CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        DuxSwitch.DuxSwitchStyleMode duxSwitchStyleMode;
        DuxSwitch.DuxSwitchStyleMode duxSwitchStyleMode2;
        Intrinsics.checkNotNullParameter(onCheckedChangeListener, "onCheckedChangeListener");
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = new CompoundButton.OnCheckedChangeListener() { // from class: X.0eNi
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                LongPressPanelCommonItemView longPressPanelCommonItemView = this.a;
                Boolean boolValueOf = Boolean.valueOf(z2);
                InterfaceC1279604sp interfaceC1279604sp = longPressPanelCommonItemView.p;
                if (interfaceC1279604sp != null) {
                    interfaceC1279604sp.onClick(boolValueOf);
                }
                onCheckedChangeListener.onCheckedChanged(compoundButton, z2);
            }
        };
        if (this.a.LIZIZ()) {
            DuxSwitch darkSwitchTail = getDarkSwitchTail();
            if (darkSwitchTail != null) {
                if (this.a.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
                    duxSwitchStyleMode2 = DuxSwitch.DuxSwitchStyleMode.DARK;
                } else {
                    duxSwitchStyleMode2 = DuxSwitch.DuxSwitchStyleMode.LIGHT;
                }
                darkSwitchTail.setDrawableStyle(duxSwitchStyleMode2);
                darkSwitchTail.setVisibility(0);
                darkSwitchTail.setChecked(z);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(darkSwitchTail, onCheckedChangeListener2);
                darkSwitchTail.setClickable(true);
            }
            FrameLayout darkCustomTailContainer = getDarkCustomTailContainer();
            if (darkCustomTailContainer != null) {
                darkCustomTailContainer.setVisibility(8);
            }
            this.o = false;
            setForeground(null);
            return;
        }
        View arrowTailImageView = getArrowTailImageView();
        if (arrowTailImageView != null) {
            arrowTailImageView.setVisibility(8);
        }
        DuxSwitch switchTail = getSwitchTail();
        if (switchTail != null) {
            switchTail.setVisibility(0);
            switchTail.setChecked(z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(switchTail, onCheckedChangeListener2);
            if (this.a.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
                duxSwitchStyleMode = DuxSwitch.DuxSwitchStyleMode.DARK;
            } else {
                duxSwitchStyleMode = DuxSwitch.DuxSwitchStyleMode.LIGHT;
            }
            switchTail.setDrawableStyle(duxSwitchStyleMode);
            switchTail.setClickable(true);
        }
        FrameLayout customTailContainer = getCustomTailContainer();
        if (customTailContainer != null) {
            customTailContainer.setVisibility(8);
        }
        this.o = false;
        setForeground(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelCommonItemView(Context context, AttributeSet attributeSet, boolean z, LongPressPanelParams.Companion.StyleMode styleMode) {
        Float f;
        float textSize;
        float textSize2;
        int iRoundToInt;
        String str;
        int i;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(styleMode, "styleMode");
        this.a = styleMode;
        this.b = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, BuildConfig.VERSION_CODE));
        this.c = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 502));
        this.d = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 494));
        this.e = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 395));
        this.f = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 497));
        this.g = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 495));
        this.h = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 503));
        this.i = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 501));
        this.j = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, LivePhotoEditExperiments.DEFAULT));
        this.k = FeedDescExternalKt.LIZLLL(new ALambdaS851S0100000_20(this, 394));
        this.l = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 499));
        this.f9908m = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 498));
        this.n = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 496));
        this.o = true;
        if (styleMode.LIZIZ()) {
            ViewGroup.inflate(getContext(), R.layout.__res_0x7f0d0931, this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ConstraintLayout.LayoutParams(-1, q.getValue().intValue()));
            if (getId() == -1) {
                setId(ViewGroup.generateViewId());
                SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView.initProps()");
            }
            Z1();
            SmartCircleImageView darkIconImageView = getDarkIconImageView();
            if (darkIconImageView != null) {
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(0.0f);
                darkIconImageView.setCircleOptions(builderNewBuilder.build());
            }
            TextView darkTitleTextView = getDarkTitleTextView();
            if (darkTitleTextView != null) {
                if (styleMode.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
                    str = "PingFangSC-Medium";
                    i = LivePhotoEditExperiments.DEFAULT;
                } else {
                    str = "PingFangSC-Regular";
                    i = 400;
                }
                Typeface typefaceCreate = Typeface.create(str, 0);
                darkTitleTextView.setTypeface(Build.VERSION.SDK_INT >= 28 ? Typeface.create(typefaceCreate, i, false) : typefaceCreate);
                darkTitleTextView.setTextSize(1, 13.0f);
            }
            if (styleMode.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                I1(C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d4, context2));
                View darkBottomDivider = getDarkBottomDivider();
                if (darkBottomDivider != null) {
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    darkBottomDivider.setBackground(new ColorDrawable(C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d2, context3)));
                }
                DuxSwitch darkSwitchTail = getDarkSwitchTail();
                if (darkSwitchTail != null) {
                    darkSwitchTail.setDrawableStyle(DuxSwitch.DuxSwitchStyleMode.DARK);
                    return;
                }
                return;
            }
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            I1(C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d8, context4));
            View darkBottomDivider2 = getDarkBottomDivider();
            if (darkBottomDivider2 != null) {
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                darkBottomDivider2.setBackground(new ColorDrawable(C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d6, context5)));
            }
            DuxSwitch darkSwitchTail2 = getDarkSwitchTail();
            if (darkSwitchTail2 == null) {
                return;
            }
            darkSwitchTail2.setDrawableStyle(DuxSwitch.DuxSwitchStyleMode.LIGHT);
            return;
        }
        ViewGroup.inflate(getContext(), R.layout.__res_0x7f0d0930, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ConstraintLayout.LayoutParams(-1, q.getValue().intValue()));
        if (getId() == -1) {
            setId(ViewGroup.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView.initProps()");
        }
        Z1();
        SmartCircleImageView iconImageView = getIconImageView();
        if (iconImageView != null) {
            CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
            builderNewBuilder2.cornersRadius(0.0f);
            iconImageView.setCircleOptions(builderNewBuilder2.build());
        }
        TextView titleTextView = getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setTypeface(Typeface.create("sans-serif", 0));
            titleTextView.setTextSize(1, 16.0f);
        }
        if (z) {
            LppAdaptLargeFontModeExp.LIZ.getClass();
            if (LppAdaptLargeFontModeExp.LIZLLL()) {
                LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                SmartCircleImageView iconImageView2 = getIconImageView();
                longPressPanelUtils.getClass();
                f = null;
                LongPressPanelUtils.LJIJ(longPressPanelUtils, iconImageView2, Integer.valueOf(LongPressPanelUtils.LJFF()), null, null, 12);
                LongPressPanelUtils.LJIJ(longPressPanelUtils, getTitleHintView(), Integer.valueOf(LongPressPanelUtils.LIZLLL()), null, null, 12);
                LongPressPanelUtils.LJIJ(longPressPanelUtils, getArrowTailImageView(), Integer.valueOf(LongPressPanelUtils.LIZLLL()), null, null, 12);
                LongPressPanelUtils.LJIJ(longPressPanelUtils, this, null, null, Integer.valueOf(((Number) LongPressPanelUtils.LJJIII.getValue()).intValue()), 6);
            } else {
                LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
                SmartCircleImageView iconImageView3 = getIconImageView();
                longPressPanelUtils2.getClass();
                f = null;
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, iconImageView3, Integer.valueOf(LongPressPanelUtils.LJ()), null, null, 12);
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, getTitleHintView(), Integer.valueOf(LongPressPanelUtils.LIZJ()), null, null, 12);
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, getArrowTailImageView(), Integer.valueOf(LongPressPanelUtils.LIZJ()), null, null, 12);
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, this, null, null, Integer.valueOf(((Number) LongPressPanelUtils.LJJI.getValue()).intValue()), 6);
            }
            LongPressPanelUtils longPressPanelUtils3 = LongPressPanelUtils.LIZ;
            TextView titleTextView2 = getTitleTextView();
            longPressPanelUtils3.getClass();
            if (titleTextView2 != null) {
                if (((Boolean) LppAdaptLargeFontModeExpV2.LIZ.getValue()).booleanValue()) {
                    float fLIZIZ = LppAdaptLargeFontModeExp.LIZIZ();
                    if (fLIZIZ == 1.3f) {
                        if (((Boolean) FeedLargeScreenAdaption.LJFF.getValue()).booleanValue()) {
                            textSize2 = titleTextView2.getTextSize() * fLIZIZ;
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            textSize2 = titleTextView2.getTextSize() * fLIZIZ;
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        textSize = textSize2 - iRoundToInt;
                    } else {
                        textSize = titleTextView2.getTextSize() * fLIZIZ;
                    }
                    titleTextView2.setTextSize(0, textSize);
                } else {
                    LongPressPanelUtils.LJIILLIIL(titleTextView2, f);
                }
            }
        }
        if (!LongPressPanelRemoveRightArrowExp.LIZ()) {
            H1();
        }
        if (styleMode.LIZIZ != LongPressPanelParams.Companion.StyleMode.DarkMode.DARK) {
            return;
        }
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        I1(C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d4, context6));
        View bottomDivider = getBottomDivider();
        if (bottomDivider != null) {
            Context context7 = getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            bottomDivider.setBackground(new ColorDrawable(C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d2, context7)));
        }
        DuxSwitch switchTail = getSwitchTail();
        if (switchTail == null) {
            return;
        }
        switchTail.setDrawableStyle(DuxSwitch.DuxSwitchStyleMode.DARK);
    }
}
