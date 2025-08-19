package com.bytedance.ies.xelement.overlay.ng;

import X.C0O49;
import X.C14Q6;
import X.C14Q7;
import X.C1899040zPP;
import X.C2293011EiO;
import X.InterfaceC2292981EiL;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.overlay.ng.LynxOverlayViewNG;
import com.bytedance.ies.xelement.viewpager.LynxFoldView;
import com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView;
import com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.TouchEventDispatcher;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIExposure;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.UIParent;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.scroll.AndroidScrollView;
import com.lynx.tasm.behavior.ui.scroll.UIScrollView;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.utils.ContextUtils;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import defpackage.v2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxOverlayViewNG extends UIGroup<AndroidView> {
    public static final C2293011EiO Companion = new Object() { // from class: X.1EiO
    };
    public boolean mAlwaysShow;
    public boolean mCanNestedScroll;
    public final LynxOverlayDialogNG mDialog;
    public ViewTreeObserver.OnDrawListener mDrawListener;
    public boolean mEnableOverlayMoved;
    public boolean mEnableOverlayTouch;
    public TouchEventDispatcher mEventDispatcher;
    public int mEventState;
    public boolean mEventsPassThrough;
    public boolean mEventsPassThroughHasBeenSet;
    public ViewTreeObserver.OnGlobalLayoutListener mGlobalLayoutListener;
    public String mId;
    public Boolean mIntercept;
    public boolean mIsCutOutMode;
    public float mLastX;
    public float mLastY;
    public boolean mLazyInitContext;
    public String mNestScrollId;
    public LynxBaseUI mNestedScrollView;
    public ViewTreeObserver mObserver;
    public final int[] mOffsetDescendantRectToLynxView;
    public C0O49 mOverlayContainer;
    public ViewTreeObserver.OnScrollChangedListener mScrollChangedListener;
    public boolean mShouldOffsetBoundingRect;
    public boolean mStatusBarTranslucent;
    public String mStatusBarTranslucentStyle;
    public VelocityTracker mVelocityTracker;
    public boolean mVisible;
    public final LynxOverlayViewProxyNG proxy;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isOverlay() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public boolean isUserInteractionEnabled() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int[] getOffsetDescendantRectToLynxView() {
        return this.mOffsetDescendantRectToLynxView;
    }

    public final LynxOverlayViewProxyNG getProxy() {
        return this.proxy;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public TouchEventDispatcher getTouchEventDispatcher() {
        return this.mEventDispatcher;
    }

    public final boolean isCutOutMode() {
        return this.mIsCutOutMode;
    }

    public final boolean isViewVisible() {
        return this.mVisible;
    }

    private final void requestDialogClose() {
        sendEventWithoutParam("requestclose");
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

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Window getWindow() {
        LynxOverlayDialogNG lynxOverlayDialogNG = this.mDialog;
        if (lynxOverlayDialogNG != null) {
            return lynxOverlayDialogNG.getWindow();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
        if (this.mShouldOffsetBoundingRect) {
            updateOffsetDescendantRectToLynxView();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAttach() {
        super.onAttach();
        if (this.mEnableOverlayMoved) {
            this.mVelocityTracker = VelocityTracker.obtain();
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

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        if (this.mEnableOverlayMoved) {
            try {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.xe.ov.ng.lyn7", "odet4", "java/lang/Throwable", ProfileManager.VERSION);
                LLog.e("x-overlay-ng", th.toString());
            }
            this.mVelocityTracker = null;
        }
        if (!this.mAlwaysShow) {
            hide();
        }
    }

    private final void hide() {
        if (this.mDialog.isShowing()) {
            try {
                this.mDialog.dismiss();
                sendEventWithoutParam("dismissoverlay");
                List<C14Q7> list = C14Q6.LIZ;
                C14Q6.LIZJ(this.mId);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.ov.ng.lyn7", "hi", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
                LLog.w("x-overlay-ng", e.toString());
            } catch (RuntimeException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.xe.ov.ng.lyn7", "hi", "java/lang/RuntimeException", ProfileManager.VERSION);
                LLog.w("x-overlay-ng", e2.toString());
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
                List<C14Q7> list = C14Q6.LIZ;
                C14Q6.LIZJ(this.mId);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.ov.ng.lyn7", "des", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
                LLog.w("x-overlay-ng", e.toString());
            } catch (RuntimeException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.xe.ov.ng.lyn7", "des", "java/lang/RuntimeException", ProfileManager.VERSION);
                LLog.w("x-overlay-ng", e2.toString());
            }
        }
        super.destroy();
    }

    private final void show() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Activity activity = ContextUtils.getActivity(getLynxContext());
        if (this.mLazyInitContext) {
            changeCurrentContextToDialog(this.mDialog, activity);
        }
        Context baseContext = null;
        ViewTreeObserver viewTreeObserver = null;
        if (activity != null) {
            if (!activity.isFinishing()) {
                List<C14Q7> list = C14Q6.LIZ;
                String str = this.mId;
                if (str != null) {
                    Iterator it = ((ArrayList) C14Q6.LIZ).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (Intrinsics.areEqual(((C14Q7) next).LIZ, str)) {
                                if (next != null) {
                                    return;
                                }
                            }
                        }
                    }
                }
                try {
                    List<C14Q7> list2 = C14Q6.LIZ;
                    this.mId = C14Q6.LIZ(this.mDialog);
                    int iCheckContextErrorCode = this.mDialog.checkContextErrorCode(activity);
                    if (iCheckContextErrorCode >= 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.mDialog);
                    }
                    sendShowOverlayEvent(iCheckContextErrorCode, activity);
                    C0O49 c0o49 = this.mOverlayContainer;
                    if (c0o49 != null) {
                        viewTreeObserver = c0o49.getViewTreeObserver();
                    }
                    this.mObserver = viewTreeObserver;
                    this.mGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1EiH
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            LynxOverlayViewNG.m524show$lambda4(this.a);
                        }
                    };
                    ViewTreeObserver viewTreeObserver2 = this.mObserver;
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver2, this.mGlobalLayoutListener);
                    }
                    this.mScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.1EiI
                        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                        public final void onScrollChanged() {
                            LynxOverlayViewNG.m525show$lambda5(this.a);
                        }
                    };
                    ViewTreeObserver viewTreeObserver3 = this.mObserver;
                    if (viewTreeObserver3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver3, this.mScrollChangedListener);
                    }
                    this.mDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: X.1EiJ
                        @Override // android.view.ViewTreeObserver.OnDrawListener
                        public final void onDraw() {
                            LynxOverlayViewNG.m526show$lambda6(this.a);
                        }
                    };
                    ViewTreeObserver viewTreeObserver4 = this.mObserver;
                    if (viewTreeObserver4 == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver4, this.mDrawListener);
                    return;
                } catch (WindowManager.BadTokenException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.ov.ng.lyn7", "s", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
                    LLog.w("x-overlay-ng", e.toString());
                    return;
                } catch (RuntimeException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.xe.ov.ng.lyn7", "s", "java/lang/RuntimeException", ProfileManager.VERSION);
                    LLog.w("x-overlay-ng", e2.toString());
                    return;
                }
            }
            return;
        }
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null) {
            baseContext = lynxContext.getBaseContext();
        }
        sendShowOverlayEvent(1, baseContext);
    }

    @LynxProp(name = "always-show")
    public final void setAlwaysShow(boolean z) {
        this.mAlwaysShow = z;
    }

    @LynxProp(name = "android-lazy-init-context")
    public final void setLazyInitContext(boolean z) {
        this.mLazyInitContext = z;
    }

    private final void setDialogType(int i) {
        Window window = this.mDialog.getWindow();
        if (window != null) {
            window.setType(i);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        return new AndroidView(context);
    }

    @LynxProp(name = "android-container-popup-tag")
    public final void setContainerPopupTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.mDialog.setContainerPopupTag(tag);
    }

    @LynxProp(name = "nest-scroll")
    public final void setNestScroll(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.mNestScrollId = id;
        this.mNestedScrollView = null;
    }

    @LynxProp(name = "status-bar-translucent-style")
    public final void setStatusBarTranslucentStyle(String str) {
        if (str == null) {
            str = "dark";
        }
        this.mStatusBarTranslucentStyle = str;
        translucentStatusBar(isStatusBarTranslucent());
    }

    private final void sendEventWithoutParam(String str) {
        getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(getSign(), str));
    }

    /* renamed from: show$lambda-4, reason: not valid java name */
    public static final void m524show$lambda4(LynxOverlayViewNG this$0) {
        UIExposure exposure;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LynxContext lynxContext = this$0.getLynxContext();
        if (lynxContext != null && (exposure = lynxContext.getExposure()) != null) {
            exposure.requestCheckUI();
        }
    }

    /* renamed from: show$lambda-5, reason: not valid java name */
    public static final void m525show$lambda5(LynxOverlayViewNG this$0) {
        UIExposure exposure;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LynxContext lynxContext = this$0.getLynxContext();
        if (lynxContext != null && (exposure = lynxContext.getExposure()) != null) {
            exposure.requestCheckUI();
        }
    }

    /* renamed from: show$lambda-6, reason: not valid java name */
    public static final void m526show$lambda6(LynxOverlayViewNG this$0) {
        UIExposure exposure;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LynxContext lynxContext = this$0.getLynxContext();
        if (lynxContext != null && (exposure = lynxContext.getExposure()) != null) {
            exposure.requestCheckUI();
        }
    }

    public final float px2dip(float f) {
        return (f / this.mContext.getResources().getDisplayMetrics().density) + 0.5f;
    }

    @LynxProp(name = "cut-out-mode")
    public final void setCutOutMode(boolean z) {
        Window window;
        WindowManager.LayoutParams attributes;
        int i;
        this.mIsCutOutMode = z;
        LynxOverlayDialogNG lynxOverlayDialogNG = this.mDialog;
        if (lynxOverlayDialogNG != null && (window = lynxOverlayDialogNG.getWindow()) != null && (attributes = window.getAttributes()) != null && Build.VERSION.SDK_INT >= 28) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            attributes.layoutInDisplayCutoutMode = i;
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
    public void setParent(UIParent uIParent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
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

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map == null) {
            return;
        }
        this.mEnableOverlayMoved = map.containsKey("overlaymoved");
        boolean zContainsKey = map.containsKey("overlaytouch");
        this.mEnableOverlayTouch = zContainsKey;
        if (this.mEnableOverlayMoved || zContainsKey) {
            this.mVelocityTracker = VelocityTracker.obtain();
            LynxOverlayDialogNG lynxOverlayDialogNG = this.mDialog;
            if (lynxOverlayDialogNG != null) {
                lynxOverlayDialogNG.setTouchListener(new InterfaceC2292981EiL() { // from class: X.1Ehy
                    @Override // X.InterfaceC2292981EiL
                    public final boolean dispatchTouchEvent(MotionEvent ev) {
                        float xVelocity;
                        float xVelocity2;
                        float yVelocity;
                        Boolean boolValueOf;
                        Intrinsics.checkNotNullParameter(ev, "ev");
                        VelocityTracker velocityTracker = this.LIZ.mVelocityTracker;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(ev);
                        }
                        int action = ev.getAction();
                        float yVelocity2 = 0.0f;
                        if (action != 0) {
                            boolean z = true;
                            if (action != 1) {
                                if (action == 2) {
                                    LynxOverlayViewNG lynxOverlayViewNG = this.LIZ;
                                    lynxOverlayViewNG.mEventState = 1;
                                    if (lynxOverlayViewNG.mEnableOverlayMoved && lynxOverlayViewNG.mIntercept == null && (Math.abs(ev.getY() - this.LIZ.mLastY) > 0.0f || Math.abs(ev.getX() - this.LIZ.mLastX) > 0.0f)) {
                                        LynxOverlayViewNG lynxOverlayViewNG2 = this.LIZ;
                                        if (lynxOverlayViewNG2.mNestedScrollView != null) {
                                            if (lynxOverlayViewNG2.mCanNestedScroll || ev.getY() - this.LIZ.mLastY <= 0.0f) {
                                                z = false;
                                            }
                                            boolValueOf = Boolean.valueOf(z);
                                        } else {
                                            if (lynxOverlayViewNG2.mCanNestedScroll || Math.abs(ev.getY() - this.LIZ.mLastY) <= Math.abs(ev.getX() - this.LIZ.mLastX)) {
                                                z = false;
                                            }
                                            boolValueOf = Boolean.valueOf(z);
                                        }
                                        lynxOverlayViewNG2.mIntercept = boolValueOf;
                                        this.LIZ.mLastY = ev.getY();
                                    }
                                }
                            } else {
                                this.LIZ.mEventState = 2;
                            }
                        } else {
                            LynxOverlayViewNG lynxOverlayViewNG3 = this.LIZ;
                            lynxOverlayViewNG3.mEventState = 0;
                            if (lynxOverlayViewNG3.mEnableOverlayMoved) {
                                lynxOverlayViewNG3.mNestedScrollView = null;
                                lynxOverlayViewNG3.mCanNestedScroll = lynxOverlayViewNG3.canNestedScroll(lynxOverlayViewNG3.hitTest(ev.getX(), ev.getY()));
                                LynxOverlayViewNG lynxOverlayViewNG4 = this.LIZ;
                                lynxOverlayViewNG4.mIntercept = null;
                                lynxOverlayViewNG4.mLastX = ev.getX();
                                this.LIZ.mLastY = ev.getY();
                            }
                        }
                        VelocityTracker velocityTracker2 = this.LIZ.mVelocityTracker;
                        if (velocityTracker2 != null) {
                            velocityTracker2.computeCurrentVelocity(1000);
                        }
                        LynxOverlayViewNG lynxOverlayViewNG5 = this.LIZ;
                        if (lynxOverlayViewNG5.mEnableOverlayMoved && !Intrinsics.areEqual(lynxOverlayViewNG5.mIntercept, Boolean.FALSE)) {
                            LynxOverlayViewNG lynxOverlayViewNG6 = this.LIZ;
                            float fPx2dip = lynxOverlayViewNG6.px2dip(ev.getX());
                            float fPx2dip2 = this.LIZ.px2dip(ev.getY());
                            VelocityTracker velocityTracker3 = this.LIZ.mVelocityTracker;
                            if (velocityTracker3 != null) {
                                xVelocity2 = velocityTracker3.getXVelocity();
                            } else {
                                xVelocity2 = 0.0f;
                            }
                            VelocityTracker velocityTracker4 = this.LIZ.mVelocityTracker;
                            if (velocityTracker4 != null) {
                                yVelocity = velocityTracker4.getYVelocity();
                            } else {
                                yVelocity = 0.0f;
                            }
                            lynxOverlayViewNG6.sendOverlayMovedEvent("overlaymoved", fPx2dip, fPx2dip2, xVelocity2, yVelocity, this.LIZ.mEventState);
                        }
                        LynxOverlayViewNG lynxOverlayViewNG7 = this.LIZ;
                        if (lynxOverlayViewNG7.mEnableOverlayTouch) {
                            float fPx2dip3 = lynxOverlayViewNG7.px2dip(ev.getRawX());
                            float fPx2dip4 = this.LIZ.px2dip(ev.getRawY());
                            VelocityTracker velocityTracker5 = this.LIZ.mVelocityTracker;
                            if (velocityTracker5 != null) {
                                xVelocity = velocityTracker5.getXVelocity();
                            } else {
                                xVelocity = 0.0f;
                            }
                            VelocityTracker velocityTracker6 = this.LIZ.mVelocityTracker;
                            if (velocityTracker6 != null) {
                                yVelocity2 = velocityTracker6.getYVelocity();
                            }
                            lynxOverlayViewNG7.sendOverlayMovedEvent("overlaytouch", fPx2dip3, fPx2dip4, xVelocity, yVelocity2, this.LIZ.mEventState);
                        }
                        Boolean bool = this.LIZ.mIntercept;
                        if (bool == null) {
                            return false;
                        }
                        return bool.booleanValue();
                    }
                });
            }
        }
    }

    @LynxProp(name = "events-pass-through")
    public final void setEventsPassThrough(Dynamic eventsPassThrough) {
        Intrinsics.checkNotNullParameter(eventsPassThrough, "eventsPassThrough");
        this.mEventsPassThroughHasBeenSet = true;
        ReadableType type = eventsPassThrough.getType();
        if (type != null) {
            int i = C1899040zPP.LIZ[type.ordinal()];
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

    @LynxProp(name = "android-full-screen")
    public final void setFullScreen(boolean z) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        if (z) {
            LynxOverlayDialogNG lynxOverlayDialogNG = this.mDialog;
            Integer numValueOf = null;
            if (lynxOverlayDialogNG != null && (window2 = lynxOverlayDialogNG.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2));
            }
            Intrinsics.checkNotNull(numValueOf);
            int iIntValue = numValueOf.intValue() | 5894;
            LynxOverlayDialogNG lynxOverlayDialogNG2 = this.mDialog;
            if (lynxOverlayDialogNG2 != null && (window = lynxOverlayDialogNG2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iIntValue);
            }
        }
    }

    @LynxProp(defaultInt = 1, name = "level")
    public final void setLevel(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        setDialogType(2);
                        return;
                    } else {
                        setDialogType(1000);
                        return;
                    }
                }
                setDialogType(1002);
                return;
            }
            setDialogType(1);
            return;
        }
        setDialogType(2);
    }

    @LynxProp(name = "status-bar-translucent")
    public final void setStatusBarTranslucent(Dynamic statusBarTranslucent) {
        Intrinsics.checkNotNullParameter(statusBarTranslucent, "statusBarTranslucent");
        ReadableType type = statusBarTranslucent.getType();
        if (type != null) {
            int i = C1899040zPP.LIZ[type.ordinal()];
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
        translucentStatusBar(isStatusBarTranslucent());
    }

    @LynxProp(name = "visible")
    public final void setVisible(Dynamic visible) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(visible, "visible");
        ReadableType type = visible.getType();
        if (type != null) {
            int i = C1899040zPP.LIZ[type.ordinal()];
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

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean canScrollContainerNestedScroll(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI instanceof UIScrollView) {
            LynxUI lynxUI = (LynxUI) lynxBaseUI;
            if (!((AndroidScrollView) lynxUI.getView()).isHorizontal()) {
                if (((AndroidScrollView) lynxUI.getView()).getRealScrollY() > 0) {
                    return true;
                }
                return false;
            }
        }
        if (lynxBaseUI instanceof UIList) {
            UIList uIList = (UIList) lynxBaseUI;
            if (uIList.isVertical()) {
                if (((RecyclerView) uIList.getView()).computeVerticalScrollOffset() > 0) {
                    return true;
                }
                return false;
            }
        }
        if (lynxBaseUI instanceof LynxFoldView) {
            if (((BaseLynxFoldView) lynxBaseUI).getYOffset() > 0) {
                return true;
            }
            return false;
        }
        if ((lynxBaseUI instanceof LynxFoldViewNG) && ((BaseLynxFoldView) lynxBaseUI).getYOffset() > 0) {
            return true;
        }
        return false;
    }

    public final boolean canNestedScroll(EventTarget eventTarget) {
        String str;
        if (eventTarget == null || !(eventTarget instanceof LynxBaseUI) || (eventTarget instanceof LynxOverlayViewNG) || (str = this.mNestScrollId) == null || str.length() == 0) {
            return false;
        }
        LynxBaseUI lynxBaseUI = this.mNestedScrollView;
        if (lynxBaseUI != null) {
            return canScrollContainerNestedScroll(lynxBaseUI);
        }
        if (!(eventTarget instanceof UIGroup)) {
            canNestedScroll(((LynxBaseUI) eventTarget).parent());
        }
        LynxBaseUI lynxBaseUI2 = (LynxBaseUI) eventTarget;
        if (Intrinsics.areEqual(this.mNestScrollId, lynxBaseUI2.getIdSelector())) {
            this.mNestedScrollView = lynxBaseUI2;
            return canScrollContainerNestedScroll(lynxBaseUI2);
        }
        return canNestedScroll(lynxBaseUI2.parent());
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

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "ignore-focus")
    public void setIgnoreFocus(Dynamic dynamic) {
        boolean z;
        super.setIgnoreFocus(dynamic);
        if (this.mIgnoreFocus == EventTarget.EnableStatus.Enable) {
            z = true;
        } else {
            z = false;
        }
        setFocusable(!z);
        setFocusableInTouchMode(!z);
        if (z) {
            Window window = this.mDialog.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 131072);
            }
            Window window2 = this.mDialog.getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 8, 8);
                return;
            }
            return;
        }
        Window window3 = this.mDialog.getWindow();
        if (window3 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window3, 8);
    }

    private final void translucentStatusBar(boolean z) {
        int iIntValue;
        int i;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView4;
        if (z) {
            Window window3 = this.mDialog.getWindow();
            if (window3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 65792);
            }
            Window window4 = this.mDialog.getWindow();
            if (window4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, Integer.MIN_VALUE);
            }
            Window window5 = this.mDialog.getWindow();
            if (window5 != null) {
                window5.setStatusBarColor(0);
            }
        } else {
            Window window6 = this.mDialog.getWindow();
            if (window6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window6, 256);
            }
            Window window7 = this.mDialog.getWindow();
            if (window7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window7, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            }
            Window window8 = this.mDialog.getWindow();
            if (window8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window8, Integer.MIN_VALUE);
            }
        }
        Integer numValueOf = null;
        if (Intrinsics.areEqual(this.mStatusBarTranslucentStyle, "lite")) {
            LynxOverlayDialogNG lynxOverlayDialogNG = this.mDialog;
            if (lynxOverlayDialogNG != null && (window2 = lynxOverlayDialogNG.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView4));
            }
            Intrinsics.checkNotNull(numValueOf);
            iIntValue = numValueOf.intValue();
            i = 9472;
        } else {
            LynxOverlayDialogNG lynxOverlayDialogNG2 = this.mDialog;
            if (lynxOverlayDialogNG2 != null && (window = lynxOverlayDialogNG2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView));
            }
            Intrinsics.checkNotNull(numValueOf);
            iIntValue = numValueOf.intValue();
            i = OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        int i2 = iIntValue | i;
        if (z) {
            Window window9 = this.mDialog.getWindow();
            if (window9 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window9)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3, i2);
                return;
            }
            return;
        }
        Window window10 = this.mDialog.getWindow();
        if (window10 == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window10)) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, 0);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void onInsertChild(LynxBaseUI lynxBaseUI, int i) {
        if (this.mShouldOffsetBoundingRect && this.mOffsetDescendantRectToLynxView[0] == Integer.MIN_VALUE) {
            updateOffsetDescendantRectToLynxView();
        }
        super.onInsertChild(lynxBaseUI, i);
    }

    private final void changeCurrentContextToDialog(LynxOverlayDialogNG lynxOverlayDialogNG, Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = Dialog.class.getDeclaredField("mContext");
            declaredField.setAccessible(true);
            declaredField.set(lynxOverlayDialogNG, activity);
            declaredField.setAccessible(false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.ov.ng.lyn7", "chacucon5tdi", "java/lang/Exception", ProfileManager.VERSION);
            LLog.e("x-overlay-ng", e.toString());
        }
    }

    private final void sendOverlayErrorEvent(int i, String str) {
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "showoverlay");
        lynxDetailEvent.addDetail("errorCode", Integer.valueOf(i));
        lynxDetailEvent.addDetail("errorMsg", str);
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }

    private final void sendShowOverlayEvent(int i, Context context) {
        String strRelease;
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1) {
                        strRelease = "";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("context is not activity, context is ");
                        sb.append(context);
                        strRelease = StringBuilderCache.release(sb);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("show success, context is ");
                    sb2.append(context);
                    strRelease = StringBuilderCache.release(sb2);
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("context is finishing, context is ");
                sb3.append(context);
                strRelease = StringBuilderCache.release(sb3);
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("context is destroyed, context is ");
            sb4.append(context);
            strRelease = StringBuilderCache.release(sb4);
        }
        sendOverlayErrorEvent(i, strRelease);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0O49] */
    public LynxOverlayViewNG(final LynxContext context, LynxOverlayViewProxyNG proxy) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.proxy = proxy;
        this.mStatusBarTranslucent = true;
        this.mIsCutOutMode = true;
        this.mEventsPassThrough = true;
        this.mStatusBarTranslucentStyle = "dark";
        this.mAlwaysShow = true;
        this.mShouldOffsetBoundingRect = true;
        LynxOverlayDialogNG lynxOverlayDialogNG = new LynxOverlayDialogNG(context, this);
        this.mDialog = lynxOverlayDialogNG;
        this.mOverlayContainer = new AndroidView(context) { // from class: X.0O49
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.ov.ng.LynxOverlayViewNG$mOverlayContainer$1", "com_bytedance_ies_xelement_overlay_ng_LynxOverlayViewNG$mOverlayContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        Window window = lynxOverlayDialogNG.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
        Window window2 = lynxOverlayDialogNG.getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.0f);
        }
        addView(this.mView, -1, -1);
        lynxOverlayDialogNG.setContentView(this.mOverlayContainer, new ViewGroup.LayoutParams(-1, -1));
        lynxOverlayDialogNG.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.1EiB
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return LynxOverlayViewNG.m519_init_$lambda0(this.a, dialogInterface, i, keyEvent);
            }
        });
        setClickable(true);
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.mEventDispatcher = new TouchEventDispatcher(context.getLynxUIOwner());
        translucentStatusBar(isStatusBarTranslucent());
    }

    public final boolean needHandleEvent(float f, float f2) {
        if (!this.mVisible) {
            return false;
        }
        if (!this.mEventsPassThroughHasBeenSet) {
            if (!eventThrough()) {
                return true;
            }
        } else if (!this.mEventsPassThrough && !eventThrough()) {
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
    public static final boolean m519_init_$lambda0(LynxOverlayViewNG this$0, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i == 4 && keyEvent.getAction() == 0) {
            this$0.requestDialogClose();
            return true;
        }
        return false;
    }

    public final void sendOverlayMovedEvent(String str, float f, float f2, float f3, float f4, int i) {
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), str);
        lynxDetailEvent.addDetail("x", Float.valueOf(f));
        lynxDetailEvent.addDetail("y", Float.valueOf(f2));
        lynxDetailEvent.addDetail("vx", Float.valueOf(f3));
        lynxDetailEvent.addDetail("vy", Float.valueOf(f4));
        lynxDetailEvent.addDetail("state", Integer.valueOf(this.mEventState));
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }
}
