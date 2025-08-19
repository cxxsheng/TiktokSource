package com.bytedance.ies.xelement.overlay;

import X.C0O48;
import X.C0WS0;
import X.C1899030zPO;
import X.C2292991EiM;
import X.C827640WRz;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.overlay.LynxOverlayView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.TouchEventDispatcher;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.LynxAccessibilityNodeProvider;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIExposure;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.UIParent;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityDelegate;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.utils.ContextUtils;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxOverlayView extends UIGroup<AndroidView> {
    public static final C2292991EiM Companion = new Object() { // from class: X.1EiM
    };
    public LynxAccessibilityDelegate mA11yDelegate;
    public LynxAccessibilityNodeProvider mAccessibilityNodeProvider;
    public boolean mAlwaysShow;
    public final LynxOverlayDialog mDialog;
    public ViewTreeObserver.OnDrawListener mDrawListener;
    public boolean mEnableAccessibility;
    public TouchEventDispatcher mEventDispatcher;
    public boolean mEventsPassThrough;
    public ViewTreeObserver.OnGlobalLayoutListener mGlobalLayoutListener;
    public String mId;
    public ViewTreeObserver mObserver;
    public final int[] mOffsetDescendantRectToLynxView;
    public C0O48 mOverlayContainer;
    public ViewTreeObserver.OnScrollChangedListener mScrollChangedListener;
    public boolean mShouldOffsetBoundingRect;
    public boolean mStatusBarTranslucent;
    public String mStatusBarTranslucentStyle;
    public boolean mVisible;
    public final LynxOverlayViewProxy proxy;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public boolean isUserInteractionEnabled() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int[] getOffsetDescendantRectToLynxView() {
        return this.mOffsetDescendantRectToLynxView;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public TouchEventDispatcher getTouchEventDispatcher() {
        return this.mEventDispatcher;
    }

    public final boolean isViewVisible() {
        return this.mVisible;
    }

    private final void requestDialogClose() {
        sendEvent("onRequestClose");
    }

    public final int getTransLeft() {
        return getLeft();
    }

    public final int getTransTop() {
        return getTop();
    }

    public final boolean isStatusBarTranslucent() {
        if (this.mStatusBarTranslucent) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public boolean eventThrough() {
        if (this.mEventThrough == EventTarget.EnableStatus.Enable) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
        if (this.mShouldOffsetBoundingRect) {
            updateOffsetDescendantRectToLynxView();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        if (!this.mAlwaysShow) {
            hide();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getBoundingClientRect() {
        if (this.mShouldOffsetBoundingRect && this.mOffsetDescendantRectToLynxView[0] == Integer.MIN_VALUE) {
            updateOffsetDescendantRectToLynxView();
        }
        Rect boundingClientRect = super.getBoundingClientRect();
        Intrinsics.checkNotNullExpressionValue(boundingClientRect, "super.getBoundingClientRect()");
        return boundingClientRect;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.ui.UIParent
    public void requestLayout() {
        super.requestLayout();
        if (this.proxy.getTransitionAnimator() != null || this.proxy.enableLayoutAnimation()) {
            invalidate();
        }
    }

    private final void hide() {
        if (this.mDialog.isShowing()) {
            try {
                this.mDialog.dismiss();
                sendEvent("onDismissOverlay");
                C0WS0.LIZIZ(this.mId);
                ViewTreeObserver viewTreeObserver = this.mObserver;
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.mGlobalLayoutListener);
                }
                ViewTreeObserver viewTreeObserver2 = this.mObserver;
                if (viewTreeObserver2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver2, this.mScrollChangedListener);
                }
                ViewTreeObserver viewTreeObserver3 = this.mObserver;
                if (viewTreeObserver3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver3, this.mDrawListener);
                }
            } catch (WindowManager.BadTokenException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.ov.lyn14", "hi", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
                LLog.w("x-overlay", e.toString());
            } catch (RuntimeException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.xe.ov.lyn14", "hi", "java/lang/RuntimeException", ProfileManager.VERSION);
                LLog.w("x-overlay", e2.toString());
            }
        }
    }

    private final void updateOffsetDescendantRectToLynxView() {
        int[] iArr = {0, 0};
        int[] iArr2 = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(getLynxContext().getUIBody().getBodyView(), iArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.mView, iArr2);
        int[] iArr3 = this.mOffsetDescendantRectToLynxView;
        iArr3[0] = iArr2[0] - iArr[0];
        iArr3[1] = iArr2[1] - iArr[1];
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        if (this.mDialog.isShowing()) {
            try {
                this.mDialog.dismiss();
                C0WS0.LIZIZ(this.mId);
                ViewTreeObserver viewTreeObserver = this.mObserver;
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.mGlobalLayoutListener);
                }
                ViewTreeObserver viewTreeObserver2 = this.mObserver;
                if (viewTreeObserver2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver2, this.mScrollChangedListener);
                }
                ViewTreeObserver viewTreeObserver3 = this.mObserver;
                if (viewTreeObserver3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver3, this.mDrawListener);
                }
            } catch (WindowManager.BadTokenException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.ov.lyn14", "des", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
                LLog.w("x-overlay", e.toString());
            } catch (RuntimeException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.xe.ov.lyn14", "des", "java/lang/RuntimeException", ProfileManager.VERSION);
                LLog.w("x-overlay", e2.toString());
            }
        }
        super.destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (!this.mEnableAccessibility) {
            return;
        }
        if (getLynxContext().getUIBody().enableNewAccessibility()) {
            if (this.mA11yDelegate == null) {
                LynxAccessibilityDelegate lynxAccessibilityDelegate = new LynxAccessibilityDelegate(this);
                this.mA11yDelegate = lynxAccessibilityDelegate;
                ViewCompat.setAccessibilityDelegate(this.mView, lynxAccessibilityDelegate);
            }
        } else if (this.mAccessibilityNodeProvider == null) {
            final LynxAccessibilityNodeProvider lynxAccessibilityNodeProvider = new LynxAccessibilityNodeProvider(this);
            T t2 = this.mView;
            if (t2 != 0) {
                t2.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.1CWJ
                    @Override // android.view.View.AccessibilityDelegate
                    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
                        return lynxAccessibilityNodeProvider;
                    }
                });
            }
            this.mAccessibilityNodeProvider = lynxAccessibilityNodeProvider;
        }
        ViewCompat.setImportantForAccessibility(this.mOverlayContainer, 1);
    }

    private final void show() {
        Activity activity = ContextUtils.getActivity(getLynxContext());
        if (activity != null && !activity.isFinishing()) {
            String str = this.mId;
            ViewTreeObserver viewTreeObserver = null;
            if (str != null) {
                Iterator it = ((ArrayList) C0WS0.LIZ).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (Intrinsics.areEqual(((C827640WRz) next).LIZ, str)) {
                            if (next != null) {
                                return;
                            }
                        }
                    }
                }
            }
            try {
                this.mId = C0WS0.LIZ(this.mId, this.mDialog);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.mDialog);
                sendEvent("onShowOverlay");
                C0O48 c0o48 = this.mOverlayContainer;
                if (c0o48 != null) {
                    viewTreeObserver = c0o48.getViewTreeObserver();
                }
                this.mObserver = viewTreeObserver;
                this.mGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1EiE
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        LynxOverlayView.m516show$lambda4(this.a);
                    }
                };
                ViewTreeObserver viewTreeObserver2 = this.mObserver;
                if (viewTreeObserver2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver2, this.mGlobalLayoutListener);
                }
                this.mScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.1EiF
                    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                    public final void onScrollChanged() {
                        LynxOverlayView.m517show$lambda5(this.a);
                    }
                };
                ViewTreeObserver viewTreeObserver3 = this.mObserver;
                if (viewTreeObserver3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver3, this.mScrollChangedListener);
                }
                this.mDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: X.1EiG
                    @Override // android.view.ViewTreeObserver.OnDrawListener
                    public final void onDraw() {
                        LynxOverlayView.m518show$lambda6(this.a);
                    }
                };
                ViewTreeObserver viewTreeObserver4 = this.mObserver;
                if (viewTreeObserver4 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver4, this.mDrawListener);
            } catch (WindowManager.BadTokenException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.ov.lyn14", "s", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
                LLog.w("x-overlay", e.toString());
            } catch (RuntimeException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.xe.ov.lyn14", "s", "java/lang/RuntimeException", ProfileManager.VERSION);
                LLog.w("x-overlay", e2.toString());
            }
        }
    }

    private final void translucentStatusBar() {
        int iIntValue;
        int i;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window2;
        Window window3;
        Window window4;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Window window5;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3;
        Window window6;
        LynxOverlayDialog lynxOverlayDialog = this.mDialog;
        if (lynxOverlayDialog != null && (window6 = lynxOverlayDialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window6, 65792);
        }
        Integer numValueOf = null;
        if (Intrinsics.areEqual(this.mStatusBarTranslucentStyle, "lite")) {
            LynxOverlayDialog lynxOverlayDialog2 = this.mDialog;
            if (lynxOverlayDialog2 != null && (window5 = lynxOverlayDialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window5)) != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3));
            }
            Intrinsics.checkNotNull(numValueOf);
            iIntValue = numValueOf.intValue();
            i = 9472;
        } else {
            LynxOverlayDialog lynxOverlayDialog3 = this.mDialog;
            if (lynxOverlayDialog3 != null && (window = lynxOverlayDialog3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView));
            }
            Intrinsics.checkNotNull(numValueOf);
            iIntValue = numValueOf.intValue();
            i = OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        int i2 = iIntValue | i;
        LynxOverlayDialog lynxOverlayDialog4 = this.mDialog;
        if (lynxOverlayDialog4 != null && (window4 = lynxOverlayDialog4.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window4)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, i2);
        }
        LynxOverlayDialog lynxOverlayDialog5 = this.mDialog;
        if (lynxOverlayDialog5 != null && (window3 = lynxOverlayDialog5.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, Integer.MIN_VALUE);
        }
        LynxOverlayDialog lynxOverlayDialog6 = this.mDialog;
        if (lynxOverlayDialog6 != null && (window2 = lynxOverlayDialog6.getWindow()) != null) {
            window2.setStatusBarColor(0);
        }
    }

    @LynxProp(name = "always-show")
    public final void setAlwaysShow(boolean z) {
        this.mAlwaysShow = z;
    }

    @LynxProp(name = "overlay-id")
    public final void setOverlayId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.mId = id;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(final Context context) {
        return new AndroidView(context) { // from class: X.0zZ2
            @Override // android.view.ViewGroup, android.view.View
            public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
                boolean zEnableNewAccessibility = this.getLynxContext().getUIBody().enableNewAccessibility();
                LynxOverlayView lynxOverlayView = this;
                if (!lynxOverlayView.mEnableAccessibility) {
                    return super.dispatchHoverEvent(motionEvent);
                }
                if (!zEnableNewAccessibility) {
                    LynxAccessibilityNodeProvider lynxAccessibilityNodeProvider = lynxOverlayView.mAccessibilityNodeProvider;
                    if (lynxAccessibilityNodeProvider != null && lynxAccessibilityNodeProvider.onHover(this, motionEvent)) {
                        return true;
                    }
                } else {
                    LynxAccessibilityDelegate lynxAccessibilityDelegate = this.mA11yDelegate;
                    if (lynxAccessibilityDelegate != null && lynxAccessibilityDelegate.dispatchHoverEvent(motionEvent)) {
                        return true;
                    }
                }
                return onHoverEvent(motionEvent);
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.ov.LynxOverlayView$createView$1", "com_bytedance_ies_xelement_overlay_LynxOverlayView$createView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            {
                new LinkedHashMap();
            }

            @Override // android.view.ViewGroup, android.view.ViewParent
            public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.mEnableAccessibility && event.getEventType() == 2048) {
                    event.setSource(this);
                }
                return super.requestSendAccessibilityEvent(view, event);
            }
        };
    }

    @LynxProp(name = "android-enable-accessibility")
    public final void setEnableAccessibility(boolean z) {
        this.mEnableAccessibility = z;
        if (z) {
            this.mView.setFocusableInTouchMode(true);
        }
    }

    @LynxProp(name = "compat-bounding-rect")
    public final void setShouldOffsetBoundingRect(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.mShouldOffsetBoundingRect = zBooleanValue;
        if (zBooleanValue) {
            updateOffsetDescendantRectToLynxView();
        }
    }

    @LynxProp(name = "status-bar-translucent-style")
    public final void setStatusBarTranslucentStyle(String str) {
        if (str == null) {
            str = "dark";
        }
        this.mStatusBarTranslucentStyle = str;
        if (isStatusBarTranslucent()) {
            translucentStatusBar();
        }
    }

    /* renamed from: show$lambda-4, reason: not valid java name */
    public static final void m516show$lambda4(LynxOverlayView this$0) {
        UIExposure exposure;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LynxContext lynxContext = this$0.getLynxContext();
        if (lynxContext != null && (exposure = lynxContext.getExposure()) != null) {
            exposure.requestCheckUI();
        }
    }

    /* renamed from: show$lambda-5, reason: not valid java name */
    public static final void m517show$lambda5(LynxOverlayView this$0) {
        UIExposure exposure;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LynxContext lynxContext = this$0.getLynxContext();
        if (lynxContext != null && (exposure = lynxContext.getExposure()) != null) {
            exposure.requestCheckUI();
        }
    }

    /* renamed from: show$lambda-6, reason: not valid java name */
    public static final void m518show$lambda6(LynxOverlayView this$0) {
        UIExposure exposure;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LynxContext lynxContext = this$0.getLynxContext();
        if (lynxContext != null && (exposure = lynxContext.getExposure()) != null) {
            exposure.requestCheckUI();
        }
    }

    @LynxProp(name = "cut-out-mode")
    public final void setCutOutMode(boolean z) {
        LynxOverlayDialog lynxOverlayDialog;
        Window window;
        WindowManager.LayoutParams attributes;
        if (z && (lynxOverlayDialog = this.mDialog) != null && (window = lynxOverlayDialog.getWindow()) != null && (attributes = window.getAttributes()) != null && Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
    }

    @LynxProp(name = "android-native-event-pass")
    public final void setNativeEventPass(boolean z) {
        if (z) {
            Window window = this.mDialog.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 16);
                return;
            }
            return;
        }
        Window window2 = this.mDialog.getWindow();
        if (window2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 16);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setParent(UIParent uIParent) {
        super.setParent(uIParent);
        if (uIParent == null) {
            hide();
        } else {
            if (!this.mVisible) {
                return;
            }
            show();
        }
    }

    private final void sendEvent(String str) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("currentOverlayId", this.mId);
        JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
        Iterator it = ((ArrayList) C0WS0.LIZ).iterator();
        while (it.hasNext()) {
            javaOnlyArray2.pushString(((C827640WRz) it.next()).LIZ);
        }
        javaOnlyMap.put("overlays", javaOnlyArray2);
        javaOnlyArray.pushMap(javaOnlyMap);
        this.mContext.sendGlobalEvent(str, javaOnlyArray);
    }

    @LynxProp(name = "events-pass-through")
    public final void setEventsPassThrough(Dynamic eventsPassThrough) {
        Intrinsics.checkNotNullParameter(eventsPassThrough, "eventsPassThrough");
        ReadableType type = eventsPassThrough.getType();
        if (type != null) {
            int i = C1899030zPO.LIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.mEventsPassThrough = eventsPassThrough.asBoolean();
                }
            } else {
                String strAsString = eventsPassThrough.asString();
                Intrinsics.checkNotNull(strAsString);
                this.mEventsPassThrough = Boolean.parseBoolean(strAsString);
            }
        }
    }

    @LynxProp(name = "full-screen")
    public final void setFullScreen(boolean z) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        if (z) {
            LynxOverlayDialog lynxOverlayDialog = this.mDialog;
            Integer numValueOf = null;
            if (lynxOverlayDialog != null && (window2 = lynxOverlayDialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2));
            }
            Intrinsics.checkNotNull(numValueOf);
            int iIntValue = numValueOf.intValue() | 5894;
            LynxOverlayDialog lynxOverlayDialog2 = this.mDialog;
            if (lynxOverlayDialog2 != null && (window = lynxOverlayDialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iIntValue);
            }
        }
    }

    @LynxProp(name = "status-bar-translucent")
    public final void setStatusBarTranslucent(Dynamic statusBarTranslucent) {
        Intrinsics.checkNotNullParameter(statusBarTranslucent, "statusBarTranslucent");
        ReadableType type = statusBarTranslucent.getType();
        if (type != null) {
            int i = C1899030zPO.LIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.mStatusBarTranslucent = statusBarTranslucent.asBoolean();
                }
            } else {
                String strAsString = statusBarTranslucent.asString();
                Intrinsics.checkNotNull(strAsString);
                this.mStatusBarTranslucent = Boolean.parseBoolean(strAsString);
            }
        }
        if (isStatusBarTranslucent()) {
            translucentStatusBar();
        }
    }

    @LynxProp(name = "visible")
    public final void setVisible(Dynamic visible) {
        Intrinsics.checkNotNullParameter(visible, "visible");
        ReadableType type = visible.getType();
        if (type != null) {
            int i = C1899030zPO.LIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.mVisible = visible.asBoolean();
                }
            } else {
                String strAsString = visible.asString();
                Intrinsics.checkNotNull(strAsString);
                this.mVisible = Boolean.parseBoolean(strAsString);
            }
        }
        if (this.mVisible) {
            show();
        } else {
            hide();
        }
    }

    @LynxProp(name = "android-set-soft-input-mode")
    public final void setAndroidSetSoftInputMode(String value) {
        Window window;
        Intrinsics.checkNotNullParameter(value, "value");
        if ("unspecified".equals(value)) {
            Window window2 = this.mDialog.getWindow();
            if (window2 != null) {
                window2.setSoftInputMode(0);
                return;
            }
            return;
        }
        if ("nothing".equals(value)) {
            Window window3 = this.mDialog.getWindow();
            if (window3 == null) {
                return;
            }
            window3.setSoftInputMode(48);
            return;
        }
        if ("pan".equals(value)) {
            Window window4 = this.mDialog.getWindow();
            if (window4 == null) {
                return;
            }
            window4.setSoftInputMode(32);
            return;
        }
        if (!"resize".equals(value) || (window = this.mDialog.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(16);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void onInsertChild(LynxBaseUI lynxBaseUI, int i) {
        if (this.mShouldOffsetBoundingRect && this.mOffsetDescendantRectToLynxView[0] == Integer.MIN_VALUE) {
            updateOffsetDescendantRectToLynxView();
        }
        super.onInsertChild(lynxBaseUI, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0O48] */
    public LynxOverlayView(final LynxContext context, LynxOverlayViewProxy proxy) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.proxy = proxy;
        this.mEventsPassThrough = true;
        this.mStatusBarTranslucentStyle = "dark";
        LynxOverlayDialog lynxOverlayDialog = new LynxOverlayDialog(context, this);
        this.mDialog = lynxOverlayDialog;
        this.mOverlayContainer = new AndroidView(context) { // from class: X.0O48
            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.ov.LynxOverlayView$mOverlayContainer$1", "com_bytedance_ies_xelement_overlay_LynxOverlayView$mOverlayContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            {
                new LinkedHashMap();
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
            public final void onMeasure(int i, int i2) {
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                this.measureChildren();
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
            public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                this.layout();
            }
        };
        this.mOffsetDescendantRectToLynxView = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        Window window = lynxOverlayDialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
        Window window2 = lynxOverlayDialog.getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.0f);
        }
        addView(this.mView, -1, -1);
        lynxOverlayDialog.setContentView(this.mOverlayContainer, new ViewGroup.LayoutParams(-1, -1));
        lynxOverlayDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.1EiA
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return LynxOverlayView.m511_init_$lambda0(this.a, dialogInterface, i, keyEvent);
            }
        });
        setClickable(true);
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.mEventDispatcher = new TouchEventDispatcher(context.getLynxUIOwner());
    }

    public final boolean needHandleEvent(float f, float f2) {
        if (!this.mVisible) {
            return false;
        }
        if (!this.mEventsPassThrough && !eventThrough()) {
            return true;
        }
        List<LynxBaseUI> mChildren = this.mChildren;
        Intrinsics.checkNotNullExpressionValue(mChildren, "mChildren");
        for (LynxBaseUI lynxBaseUI : mChildren) {
            if (getTransLeft() + lynxBaseUI.getLeft() + lynxBaseUI.getTranslationX() < f && getTransLeft() + lynxBaseUI.getLeft() + lynxBaseUI.getTranslationX() + lynxBaseUI.getWidth() > f && getTransTop() + lynxBaseUI.getTop() + lynxBaseUI.getTranslationY() < f2 && getTransTop() + lynxBaseUI.getTop() + lynxBaseUI.getTranslationY() + lynxBaseUI.getHeight() > f2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: _init_$lambda-0, reason: not valid java name */
    public static final boolean m511_init_$lambda0(LynxOverlayView this$0, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i == 4 && keyEvent.getAction() == 0) {
            this$0.requestDialogClose();
            return true;
        }
        return false;
    }
}
