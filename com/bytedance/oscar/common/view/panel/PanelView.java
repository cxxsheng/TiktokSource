package com.bytedance.oscar.common.view.panel;

import X.C0G0J;
import X.C0XNL;
import X.C823970WDw;
import X.C828140WTx;
import X.C856950Xco;
import Y.AUListenerS205S0100000_20;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.keva.Keva;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.common.screen.ScreenUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class PanelView extends FrameLayout {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final C828140WTx Companion;
    public static final int screenHeight;
    public static final int screenWidth;
    public static final ScreenUtils su;
    public final Lazy MAX_X$delegate;
    public final Lazy MAX_Y$delegate;
    public final int MIN_X;
    public final int MIN_Y;
    public HashMap _$_findViewCache;
    public boolean addedToWindow;
    public float mLastX;
    public float mLastY;
    public float mStartX;
    public float mStartY;
    public final int touchSlop;
    public final WindowManager.LayoutParams windowLayoutParams;
    public WindowManager windowManager;

    public static void com_bytedance_oscar_common_view_panel_PanelView_482196744_android_view_WindowManager_addView(WindowManager windowManager, View view, ViewGroup.LayoutParams layoutParams) {
        WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
        windowManager.addView(view, layoutParams);
    }

    private final int getMAX_X() {
        Lazy lazy = this.MAX_X$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return ((Number) lazy.getValue()).intValue();
    }

    private final int getMAX_Y() {
        Lazy lazy = this.MAX_Y$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return ((Number) lazy.getValue()).intValue();
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_oscar_common_view_panel_PanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_oscar_common_view_panel_PanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final boolean isAddedToWindow() {
        return this.addedToWindow;
    }

    public final void removeFromWindow() {
        if (this.addedToWindow) {
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.removeViewImmediate(this);
                this.addedToWindow = false;
            }
            this.windowManager = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0WTx] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PanelView.class), "MAX_X", "getMAX_X()I");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PanelView.class), "MAX_Y", "getMAX_Y()I");
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0WTx
        };
        su = new ScreenUtils(0);
        screenWidth = ScreenUtils.LJ();
        screenHeight = ScreenUtils.LIZIZ();
    }

    public final void addToWindow() {
        C823970WDw c823970WDw;
        if (!this.addedToWindow) {
            AppLifeCircleMgr.g.getClass();
            Activity topActivity = AppLifeCircleMgr.getTopActivity();
            if (topActivity != null) {
                this.windowManager = topActivity.getWindowManager();
                WindowManager.LayoutParams layoutParams = this.windowLayoutParams;
                layoutParams.token = null;
                layoutParams.setTitle("Oscar");
                WindowManager windowManager = this.windowManager;
                if (windowManager != null && getParent() == null && (c823970WDw = (C823970WDw) ((LinkedHashMap) AppLifeCircleMgr.e).get(topActivity)) != null && c823970WDw.LIZIZ) {
                    com_bytedance_oscar_common_view_panel_PanelView_482196744_android_view_WindowManager_addView(windowManager, this, this.windowLayoutParams);
                    this.addedToWindow = true;
                }
            }
        }
    }

    private final void toSideAnimation() {
        int max_x;
        int max_y;
        float f = this.windowLayoutParams.x;
        if (this.mLastX > screenWidth / 2) {
            max_x = this.MIN_X;
        } else {
            max_x = getMAX_X();
        }
        ValueAnimator viewAnimatorX = ValueAnimator.ofInt((int) f, max_x);
        Intrinsics.checkExpressionValueIsNotNull(viewAnimatorX, "viewAnimatorX");
        viewAnimatorX.setDuration(300L);
        viewAnimatorX.addUpdateListener(new AUListenerS205S0100000_20(this, 22));
        viewAnimatorX.setInterpolator(new AccelerateDecelerateInterpolator());
        float f2 = this.windowLayoutParams.y;
        if (f2 <= this.MIN_Y || f2 > getMAX_Y()) {
            if (this.mLastY < screenHeight / 2) {
                max_y = this.MIN_Y;
            } else {
                max_y = getMAX_Y();
            }
            ValueAnimator viewAnimatorY = ValueAnimator.ofInt((int) f2, max_y);
            Intrinsics.checkExpressionValueIsNotNull(viewAnimatorY, "viewAnimatorY");
            viewAnimatorY.setDuration(300L);
            viewAnimatorY.addUpdateListener(new AUListenerS205S0100000_20(this, 23));
            viewAnimatorY.setInterpolator(new AccelerateDecelerateInterpolator());
            viewAnimatorY.start();
        }
        viewAnimatorX.start();
    }

    public boolean com_bytedance_oscar_common_view_panel_PanelView__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                return false;
            }
            if (motionEvent.getRawX() - this.mStartX <= this.touchSlop && motionEvent.getRawY() - this.mStartY <= this.touchSlop) {
                return false;
            }
            return true;
        }
        this.mStartX = motionEvent.getRawX();
        this.mStartY = motionEvent.getRawY();
        return false;
    }

    public boolean com_bytedance_oscar_common_view_panel_PanelView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                updatePosition(motionEvent.getRawX(), motionEvent.getRawY());
                this.mLastX = motionEvent.getRawX();
                this.mLastY = motionEvent.getRawY();
            }
            return true;
        }
        toSideAnimation();
        this.mLastX = -1.0f;
        this.mLastY = -1.0f;
        return true;
    }

    public PanelView(Context context) {
        super(context);
        this.MIN_X = 100;
        this.MAX_X$delegate = C0G0J.LIZ(new ALambdaS851S0100000_20(this, 212));
        this.MIN_Y = 100;
        this.MAX_Y$delegate = C0G0J.LIZ(new ALambdaS851S0100000_20(this, 213));
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Intrinsics.checkExpressionValueIsNotNull(viewConfiguration, "ViewConfiguration.get(context)");
        this.touchSlop = viewConfiguration.getScaledTouchSlop();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        Keva keva = C856950Xco.LIZ;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mKeva");
        }
        layoutParams.x = keva.getInt("position_x", 100);
        Keva keva2 = C856950Xco.LIZ;
        if (keva2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mKeva");
        }
        layoutParams.y = keva2.getInt("position_y", LivePhotoEditExperiments.DEFAULT);
        this.windowLayoutParams = layoutParams;
        this.mStartX = -1.0f;
        this.mStartY = -1.0f;
        this.mLastX = -1.0f;
        this.mLastY = -1.0f;
        layoutParams.type = 2;
        layoutParams.flags = 552;
        layoutParams.format = 1;
        layoutParams.gravity = 53;
        layoutParams.width = -2;
        layoutParams.height = -2;
    }

    public static boolean com_bytedance_oscar_common_view_panel_PanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(PanelView panelView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(panelView.com_bytedance_oscar_common_view_panel_PanelView__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, panelView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.os.com.v.pa.pan44", "com_bytedance_oscar_common_view_panel_PanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_bytedance_oscar_common_view_panel_PanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PanelView panelView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(panelView.com_bytedance_oscar_common_view_panel_PanelView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, panelView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.os.com.v.pa.pan44", "com_bytedance_oscar_common_view_panel_PanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void updatePosition(float f, float f2) {
        int i;
        WindowManager.LayoutParams layoutParams = this.windowLayoutParams;
        int i2 = layoutParams.x;
        float f3 = this.mLastX;
        int i3 = 0;
        float f4 = 0;
        if (f3 < f4) {
            i = 0;
        } else {
            i = (int) (f3 - f);
        }
        layoutParams.x = i2 + i;
        int i4 = layoutParams.y;
        float f5 = this.mLastY;
        if (f5 >= f4) {
            i3 = (int) (f2 - f5);
        }
        int i5 = i4 + i3;
        layoutParams.y = i5;
        Keva keva = C856950Xco.LIZ;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mKeva");
        }
        keva.storeInt("position_y", i5);
        WindowManager windowManager = this.windowManager;
        if (windowManager != null) {
            windowManager.updateViewLayout(this, this.windowLayoutParams);
        }
    }
}
