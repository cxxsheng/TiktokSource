package com.lynx.tasm.behavior;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes46.dex */
public abstract class LynxObserverManager {
    public final String TAG;
    public boolean mDelayedInInner;
    public boolean mDelayedTaskPosted;
    public ViewTreeObserver.OnDrawListener mDrawListener;
    public boolean mEnableExposureWhenLayout;
    public ViewTreeObserver.OnGlobalLayoutListener mGlobalLayoutListener;
    public Handler mHandler;
    public Handler mHandlerForLynxView;
    public Runnable mIntervalRunnable;
    public Runnable mIntervalRunnableForLynxView;
    public long mLastCheckTime;
    public RectF mLynxViewOldRect;
    public WeakReference<UIBody> mRootBodyRef;
    public boolean mRootViewPainted;
    public ViewTreeObserver.OnScrollChangedListener mScrollChangedListener;
    public long mInterval = 50;
    public long mIntervalForLynxView = 50;
    public final int[] mLocationOnScreen = new int[2];
    public int[] mWindowSize = new int[2];
    public boolean mEnableDisexposureWhenLynxHidden = true;

    public void didObserveInner() {
        this.mDelayedInInner = false;
    }

    public void observerHandlerInner() {
    }

    private ViewTreeObserver getRootViewTreeObserver() {
        UIBody.UIBodyView rootView = getRootView();
        if (rootView == null) {
            LLog.e(this.TAG, "LynxObserver getViewTreeObserver failed since rootView is null");
            return null;
        }
        return rootView.getViewTreeObserver();
    }

    public UIBody.UIBodyView getRootView() {
        UIBody uIBody = this.mRootBodyRef.get();
        if (uIBody == null) {
            LLog.e(this.TAG, "LynxObserver getRootView failed since rootUI is null");
            return null;
        }
        return uIBody.getBodyView();
    }

    public void destroy() {
        LLog.i(this.TAG, "destroy");
        Handler handler = this.mHandler;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
            this.mHandler = null;
        }
        Handler handler2 = this.mHandlerForLynxView;
        if (handler2 != null) {
            QmiHandler.removeCallbacksAndMessages2(handler2, null);
            this.mHandlerForLynxView = null;
        }
        ViewTreeObserver rootViewTreeObserver = getRootViewTreeObserver();
        if (rootViewTreeObserver == null) {
            LLog.e(this.TAG, "LynxObserverManager remove listeners failed since observer is null");
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(rootViewTreeObserver, this.mGlobalLayoutListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(rootViewTreeObserver, this.mScrollChangedListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(rootViewTreeObserver, this.mDrawListener);
        this.mGlobalLayoutListener = null;
        this.mScrollChangedListener = null;
        this.mDrawListener = null;
    }

    public void isLynxViewChanged() {
        Handler handler;
        Runnable runnable;
        Handler handler2;
        Runnable runnable2;
        RectF boundsOnScreenOfLynxBaseUI = getBoundsOnScreenOfLynxBaseUI(this.mRootBodyRef.get());
        if (!boundsOnScreenOfLynxBaseUI.equals(this.mLynxViewOldRect) && (handler2 = this.mHandler) != null && (runnable2 = this.mIntervalRunnable) != null) {
            handler2.post(runnable2);
        }
        long j = this.mIntervalForLynxView;
        if (j != 0 && (handler = this.mHandlerForLynxView) != null && (runnable = this.mIntervalRunnableForLynxView) != null) {
            handler.postDelayed(runnable, j);
        }
        this.mLynxViewOldRect = boundsOnScreenOfLynxBaseUI;
    }

    public void observerHandler() {
        if (!this.mRootViewPainted) {
            LLog.e(this.TAG, "Lynx observerHandler failed since rootView not draw");
        } else if (this.mDelayedInInner) {
            LLog.w(this.TAG, "Lynx observerHandler failed since inner function is delayed");
        } else {
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.behavior.LynxObserverManager.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    TraceEvent.beginSection("ObserverManager.ObserverHandler");
                    try {
                        LynxObserverManager.this.observerHandlerInner();
                    } catch (Throwable th) {
                        String str = LynxObserverManager.this.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("observerManager.intersectionObserverHandler failed: ");
                        sb.append(th.toString());
                        LLog.e(str, StringBuilderCache.release(sb));
                    }
                    TraceEvent.endSection("ObserverManager.ObserverHandler");
                }
            });
        }
    }

    public void onAttachedToWindow() {
        ViewTreeObserver rootViewTreeObserver = getRootViewTreeObserver();
        if (rootViewTreeObserver == null) {
            LLog.e(this.TAG, "LynxObserverManager add listeners failed since observer is null");
            return;
        }
        if (this.mGlobalLayoutListener == null) {
            this.mGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.lynx.tasm.behavior.LynxObserverManager.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    LynxObserverManager.this.requestCheckUI();
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(rootViewTreeObserver, this.mGlobalLayoutListener);
        }
        if (this.mScrollChangedListener == null) {
            this.mScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.lynx.tasm.behavior.LynxObserverManager.3
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    LynxObserverManager.this.requestCheckUI();
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(rootViewTreeObserver, this.mScrollChangedListener);
        }
        if (this.mDrawListener == null) {
            this.mDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: com.lynx.tasm.behavior.LynxObserverManager.4
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public void onDraw() {
                    LynxObserverManager.this.requestCheckUI();
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(rootViewTreeObserver, this.mDrawListener);
        }
    }

    public void requestCheckUI() {
        if (this.mHandler == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mLastCheckTime;
        long j = this.mInterval;
        if (jCurrentTimeMillis > j) {
            this.mLastCheckTime = System.currentTimeMillis();
            this.mHandler.post(this.mIntervalRunnable);
            this.mDelayedTaskPosted = false;
        } else {
            if (this.mDelayedTaskPosted) {
                return;
            }
            this.mHandler.postDelayed(this.mIntervalRunnable, j);
            this.mDelayedTaskPosted = true;
        }
    }

    public void addToObserverTree() {
        LynxContext lynxContext;
        LLog.i(this.TAG, "addToObserverTree");
        UIBody uIBody = this.mRootBodyRef.get();
        if (uIBody != null && (lynxContext = uIBody.getLynxContext()) != null) {
            if (lynxContext.getObserverFrameRate() > 0) {
                this.mInterval = Math.max(16, 1000 / r0);
            }
            this.mEnableDisexposureWhenLynxHidden = lynxContext.getEnableDisexposureWhenLynxHidden();
            this.mEnableExposureWhenLayout = lynxContext.getEnableExposureWhenLayout();
        }
        onAttachedToWindow();
        if (this.mHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LynxObserverManager_addToObserverTree_mHandler");
            this.mHandler = transmitHandler;
        }
        if (this.mIntervalRunnable == null) {
            this.mIntervalRunnable = new Runnable() { // from class: com.lynx.tasm.behavior.LynxObserverManager.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxObserverManager.this.observerHandler();
                }
            };
        }
        this.mHandler.post(this.mIntervalRunnable);
        if (this.mHandlerForLynxView == null) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "LynxObserverManager_addToObserverTree_mHandlerForLynxView");
            this.mHandlerForLynxView = transmitHandler2;
        }
        if (this.mIntervalRunnableForLynxView == null) {
            this.mIntervalRunnableForLynxView = new Runnable() { // from class: com.lynx.tasm.behavior.LynxObserverManager.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxObserverManager.this.isLynxViewChanged();
                }
            };
        }
        this.mHandlerForLynxView.postDelayed(this.mIntervalRunnableForLynxView, this.mIntervalForLynxView);
    }

    public void onRootViewDraw(Canvas canvas) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.behavior.LynxObserverManager.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxObserverManager lynxObserverManager = LynxObserverManager.this;
                if (!lynxObserverManager.mRootViewPainted) {
                    lynxObserverManager.mRootViewPainted = true;
                    Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.lynx.tasm.behavior.LynxObserverManager.7.1
                        @Override // android.view.Choreographer.FrameCallback
                        public void doFrame(long j) {
                            LLog.i(LynxObserverManager.this.TAG, "onRootViewDraw ObserverHandler");
                            LynxObserverManager.this.observerHandler();
                        }
                    });
                }
            }
        });
    }

    public void postHandlerCallBackDelay(Choreographer.FrameCallback frameCallback) {
        this.mDelayedInInner = true;
        Choreographer.getInstance().postFrameCallbackDelayed(frameCallback, this.mInterval);
    }

    public LynxObserverManager(String str) {
        this.TAG = str;
    }

    public void updateWindowSize(LynxContext lynxContext) {
        DisplayMetrics realScreenDisplayMetrics = DisplayMetricsHolder.getRealScreenDisplayMetrics(lynxContext);
        int[] iArr = this.mWindowSize;
        iArr[0] = realScreenDisplayMetrics.widthPixels;
        iArr[1] = realScreenDisplayMetrics.heightPixels;
    }

    public RectF getWindowRect(LynxContext lynxContext) {
        Window window;
        if (lynxContext != null) {
            Activity activity = lynxContext.getActivity();
            int[] iArr = new int[2];
            if (activity != null && (window = activity.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), iArr);
            }
            int i = iArr[0];
            int i2 = iArr[1];
            int[] iArr2 = this.mWindowSize;
            return new RectF(i, i2, i + iArr2[0], i2 + iArr2[1]);
        }
        LLog.e(this.TAG, "getWindowRect func failed since context is null");
        return new RectF();
    }

    public void setObserverFrameRate(ReadableMap readableMap) {
        long jMax;
        Handler handler;
        Runnable runnable;
        if (readableMap == null) {
            return;
        }
        if (getFrameRate(readableMap, "forExposureCheck") > 0) {
            this.mInterval = Math.max(16, 1000 / r0);
        }
        int frameRate = getFrameRate(readableMap, "forPageRect");
        if (frameRate >= 0) {
            if (frameRate != 0) {
                jMax = Math.max(16, 1000 / frameRate);
            } else {
                jMax = 0;
            }
            this.mIntervalForLynxView = jMax;
            if (jMax != 0 && (handler = this.mHandlerForLynxView) != null && (runnable = this.mIntervalRunnableForLynxView) != null) {
                handler.postDelayed(runnable, jMax);
            }
        }
    }

    public RectF getBoundsOnScreenOfLynxBaseUI(LynxBaseUI lynxBaseUI) {
        RectF rectF = new RectF();
        if (lynxBaseUI == null) {
            LLog.e(this.TAG, "LynxObserverManager getBoundsOnScreenOfLynxBaseUI failed since ui is null");
            return rectF;
        }
        if (LynxEnv.inst().enableTransformForPositionCalculation()) {
            RectF rectFConvertRectFromUIToScreen = LynxUIHelper.convertRectFromUIToScreen(lynxBaseUI, new RectF(0.0f, 0.0f, lynxBaseUI.getWidth(), lynxBaseUI.getHeight()));
            rectF.set(rectFConvertRectFromUIToScreen.left, rectFConvertRectFromUIToScreen.top, rectFConvertRectFromUIToScreen.right, rectFConvertRectFromUIToScreen.bottom);
            return rectF;
        }
        if (lynxBaseUI instanceof LynxUI) {
            getLeftAndTopOfBoundsInScreen(((LynxUI) lynxBaseUI).getView(), rectF);
            float f = rectF.left;
            rectF.set(f, rectF.top, lynxBaseUI.getWidth() + f, rectF.top + lynxBaseUI.getHeight());
        } else if (lynxBaseUI instanceof LynxFlattenUI) {
            for (LynxBaseUI parentBaseUI = lynxBaseUI.getParentBaseUI(); parentBaseUI != null; parentBaseUI = parentBaseUI.getParentBaseUI()) {
                if (parentBaseUI instanceof LynxUI) {
                    getLeftAndTopOfBoundsInScreen(((LynxUI) parentBaseUI).getView(), rectF);
                    rectF.offset(-r2.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r2));
                    rectF.offset(lynxBaseUI.getLeft(), lynxBaseUI.getTop());
                    float f2 = rectF.left;
                    rectF.set(f2, rectF.top, lynxBaseUI.getWidth() + f2, rectF.top + lynxBaseUI.getHeight());
                    return rectF;
                }
            }
        }
        return rectF;
    }

    private int getFrameRate(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return readableMap.getInt(str);
        }
        return -1;
    }

    private void getLeftAndTopOfBoundsInScreen(View view, RectF rectF) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.mLocationOnScreen);
        int[] iArr = this.mLocationOnScreen;
        rectF.offset(iArr[0], iArr[1]);
    }
}
