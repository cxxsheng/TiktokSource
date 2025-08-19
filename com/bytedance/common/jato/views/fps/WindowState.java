package com.bytedance.common.jato.views.fps;

import X.C0XNK;
import X.C1077710e2g;
import android.os.SystemClock;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.appcompat.view.WindowCallbackWrapper;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;

/* loaded from: classes41.dex */
public class WindowState implements ViewTreeObserver.OnPreDrawListener {
    public final int FRAME_ACCURACY_MILLIS;
    public final int FRAME_ACCURACY_NANOS;
    public SceneState curScene;
    public boolean isPreventByOtherWindow;
    public final FPSUtils mFpsUtils;
    public int mFrameCount;
    public int mFrameIndex;
    public long mLastFrameTime;
    public long mLastFrameTimeFPS;
    public int mOtherWinMinFrameInterval;
    public boolean mPreventBackgroundFrame;
    public long[] mSavedFrameBuffer;
    public int mSelfWinMinFrameInterval;
    public int mSkippedFrameCount;
    public WindowStateListener mStateListener;
    public Window mWindow;
    public String windowName;
    public int mTargetFPS = -1;
    public int mCurrentFrameInterval = -1;

    public static class WindowConfig {
        public boolean isEnableTouchMode;
        public int selfWinFrameInterval = -1;
        public int otherWinFrameInterval = -1;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        return com_bytedance_common_jato_views_fps_WindowState_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(this);
    }

    public int getCurrentFrameInterval() {
        return this.mCurrentFrameInterval;
    }

    public String getName() {
        return this.windowName;
    }

    public int getTargetFPS() {
        return this.mTargetFPS;
    }

    public void notifyUpdateWindows() {
        this.curScene.updateWindows();
    }

    public void destroy() {
        Window window = this.mWindow;
        if (window == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver(), this);
        this.mWindow = null;
        this.curScene = null;
    }

    public boolean com_bytedance_common_jato_views_fps_WindowState__onPreDraw$___twin___() {
        FPSUtils fPSUtils;
        this.mFrameCount++;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean zNeedDrawForTargetFPS = needDrawForTargetFPS(this.mFrameCount, jElapsedRealtimeNanos) & needDrawForFPSControl(jElapsedRealtimeNanos);
        WindowStateListener windowStateListener = this.mStateListener;
        if (windowStateListener != null) {
            windowStateListener.onWindowPreDrawFrame(this);
        }
        if (zNeedDrawForTargetFPS && (fPSUtils = this.mFpsUtils) != null) {
            fPSUtils.addFrame(jElapsedRealtimeNanos / 1000000);
            this.mFpsUtils.getIndex();
        }
        return zNeedDrawForTargetFPS;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowState{windowName='");
        sb.append(this.windowName);
        sb.append('\'');
        sb.append(", curScene=");
        sb.append(this.curScene);
        sb.append(", mLastFrameTime=");
        sb.append(this.mLastFrameTime);
        sb.append(", mSkippedFrameCount=");
        sb.append(this.mSkippedFrameCount);
        sb.append(", mSelfWinMinFrameInterval=");
        sb.append(this.mSelfWinMinFrameInterval);
        sb.append(", mOtherWinMinFrameInterval=");
        sb.append(this.mOtherWinMinFrameInterval);
        sb.append(", mPreventBackgroundFrame=");
        sb.append(this.mPreventBackgroundFrame);
        sb.append(", mCurrentFrameInterval=");
        sb.append(this.mCurrentFrameInterval);
        sb.append(", isPreventByOtherWindow=");
        sb.append(this.isPreventByOtherWindow);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setStateListener(WindowStateListener windowStateListener) {
        this.mStateListener = windowStateListener;
    }

    public void myDispatchTouchEvent(MotionEvent motionEvent) {
        WindowStateListener windowStateListener = this.mStateListener;
        if (windowStateListener != null) {
            windowStateListener.onMotionEventToWindow(this, motionEvent);
        }
    }

    public void setStopBackgroundFrame(boolean z) {
        this.mPreventBackgroundFrame = z;
        notifyUpdateWindows();
    }

    public void setOtherBgMinInterval(int i) {
        if (this.mOtherWinMinFrameInterval != i) {
            this.mOtherWinMinFrameInterval = i;
            notifyUpdateWindows();
        }
    }

    public void setSelfBgMinInterval(int i) {
        if (this.mSelfWinMinFrameInterval != i) {
            this.mSelfWinMinFrameInterval = i;
            notifyUpdateWindows();
        }
    }

    public void setTargetFPSSelfWindow(int i) {
        if (this.mTargetFPS != i) {
            this.mTargetFPS = i;
            notifyUpdateWindows();
        }
    }

    private boolean needDrawForFPSControl(long j) {
        long j2 = j / 1000000;
        if (!this.isPreventByOtherWindow) {
            long j3 = this.mLastFrameTime;
            if (j3 == 0 || Math.abs(j2 - j3) >= this.mCurrentFrameInterval) {
                this.mLastFrameTime = j2;
                this.mSkippedFrameCount = 0;
                return true;
            }
        }
        if (WindowFPSManager.IS_DEBUG) {
            this.mSkippedFrameCount++;
            Trace.beginSection("WindowFPSManager SkipFrame");
            Trace.endSection();
            return false;
        }
        return false;
    }

    public static boolean com_bytedance_common_jato_views_fps_WindowState_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(WindowState windowState) {
        boolean zCom_bytedance_common_jato_views_fps_WindowState__onPreDraw$___twin___ = windowState.com_bytedance_common_jato_views_fps_WindowState__onPreDraw$___twin___();
        if (!zCom_bytedance_common_jato_views_fps_WindowState__onPreDraw$___twin___) {
            String strCheckClassName = OnPreDrawLancet.checkClassName(windowState.getClass().getName());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("predraw false ");
            sb.append(strCheckClassName);
            Trace.beginSection(StringBuilderCache.release(sb));
            OnPreDrawLancet.cancelCount++;
            C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("predraw false ");
            sb2.append(strCheckClassName);
            ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
            if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                OnPreDrawLancet.cancelCount = 0;
                int i = OnPreDrawLancet.reportCount;
                OnPreDrawLancet.reportCount = i + 1;
                if (i % ReportExperiment.MASK_REPORT == 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("OnPreDrawLancet ");
                    sb3.append(strCheckClassName);
                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                    FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                }
            }
            Trace.endSection();
            return zCom_bytedance_common_jato_views_fps_WindowState__onPreDraw$___twin___;
        }
        OnPreDrawLancet.cancelCount = 0;
        return zCom_bytedance_common_jato_views_fps_WindowState__onPreDraw$___twin___;
    }

    private boolean needDrawForTargetFPS(int i, long j) {
        if (this.mTargetFPS <= 0) {
            return true;
        }
        int i2 = this.mFrameIndex;
        int i3 = ((i2 + 5) - 1) % 5;
        long j2 = j / ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        long j3 = this.mLastFrameTimeFPS;
        long j4 = j2 - j3;
        if (j3 > 0 && j4 > 0) {
            long[] jArr = this.mSavedFrameBuffer;
            if (((j4 * 2) + (jArr[i3] - jArr[i2])) / 5 < 100000 / r3) {
                return false;
            }
        }
        this.mSavedFrameBuffer[i2] = j2;
        this.mFrameIndex = (i2 + 1) % 5;
        this.mLastFrameTimeFPS = j2;
        return true;
    }

    public void onWindowsUpdate(WindowState windowState, int i, boolean z) {
        int i2 = this.mCurrentFrameInterval;
        if (windowState == this) {
            this.mCurrentFrameInterval = -1;
            this.isPreventByOtherWindow = false;
        } else {
            int i3 = this.mSelfWinMinFrameInterval;
            if (i3 >= 0) {
                this.mCurrentFrameInterval = i3;
            } else {
                this.mCurrentFrameInterval = Math.max(i, WindowFPSManager.DEFAULT_MIN_FRAME_INTERVAL);
            }
            this.isPreventByOtherWindow = z;
        }
        WindowStateListener windowStateListener = this.mStateListener;
        if (windowStateListener != null) {
            if (i2 <= 0) {
                int i4 = this.mCurrentFrameInterval;
                if (i4 > 0) {
                    windowStateListener.onWindowLimitChanged(this, true, i4);
                    return;
                }
                return;
            }
            int i5 = this.mCurrentFrameInterval;
            if (i5 > 0) {
                return;
            }
            windowStateListener.onWindowLimitChanged(this, false, i5);
        }
    }

    public WindowState(String str, Window window, SceneState sceneState, WindowConfig windowConfig) {
        FPSUtils fPSUtils;
        this.mSelfWinMinFrameInterval = -1;
        this.mOtherWinMinFrameInterval = -1;
        if (WindowFPSManager.IS_DEBUG) {
            fPSUtils = new FPSUtils(60);
        } else {
            fPSUtils = null;
        }
        this.mFpsUtils = fPSUtils;
        this.FRAME_ACCURACY_NANOS = 10000;
        this.FRAME_ACCURACY_MILLIS = 100;
        this.mSavedFrameBuffer = new long[5];
        this.mLastFrameTimeFPS = -1L;
        this.windowName = str;
        this.curScene = sceneState;
        this.mWindow = window;
        if (windowConfig != null) {
            this.mSelfWinMinFrameInterval = windowConfig.selfWinFrameInterval;
            this.mOtherWinMinFrameInterval = windowConfig.otherWinFrameInterval;
            if (windowConfig.isEnableTouchMode) {
                Window.Callback callback = window.getCallback();
                if (callback != null) {
                    this.mWindow.setCallback(new WindowCallbackWrapper(callback) { // from class: com.bytedance.common.jato.views.fps.WindowState.1
                        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
                        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                            WindowState.this.myDispatchTouchEvent(motionEvent);
                            return super.dispatchTouchEvent(motionEvent);
                        }
                    });
                } else {
                    Window window2 = this.mWindow;
                    window2.setCallback(new MyWindowCallbackWrapper(window2) { // from class: com.bytedance.common.jato.views.fps.WindowState.2
                        @Override // com.bytedance.common.jato.views.fps.MyWindowCallbackWrapper, android.view.Window.Callback
                        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                            WindowState.this.myDispatchTouchEvent(motionEvent);
                            return super.dispatchTouchEvent(motionEvent);
                        }
                    });
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mWindow).getViewTreeObserver(), this);
    }
}
