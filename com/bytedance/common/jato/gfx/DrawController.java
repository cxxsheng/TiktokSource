package com.bytedance.common.jato.gfx;

import X.C0XNK;
import X.C1077710e2g;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.view.WindowCallbackWrapper;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;

/* loaded from: classes41.dex */
public class DrawController {
    public static ActivityFilter activityFilter = null;
    public static int index = 1;
    public static InputCallBack inputCallBack = null;
    public static int inputThreshold = 3000;
    public static InterceptDrawListener interceptDrawListener = null;
    public static boolean isInited = false;
    public static long lastInputTime = 0;
    public static int refreshInterval = -1;
    public static int sDrawLevel;
    public static int sDrawMode;
    public static boolean shouldSkip;

    public interface ActivityFilter {
        boolean onActive(Activity activity);
    }

    public interface InputCallBack {
        void onInput();
    }

    public interface InterceptDrawListener {
        boolean onDraw();

        boolean onInterceptDraw();
    }

    public static InputCallBack getInputCallBack() {
        return inputCallBack;
    }

    public static InterceptDrawListener getInterceptDrawListener() {
        return interceptDrawListener;
    }

    public static class MyPreDrawListener implements ViewTreeObserver.OnPreDrawListener {
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            return com_bytedance_common_jato_gfx_DrawController$MyPreDrawListener_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(this);
        }

        public boolean com_bytedance_common_jato_gfx_DrawController$MyPreDrawListener__onPreDraw$___twin___() {
            if (DrawController.refreshInterval != -1) {
                if (DrawController.shouldSkip) {
                    DrawController.shouldSkip = false;
                    return false;
                }
                long vsyncTime = DoFrameController.getVsyncTime();
                if (vsyncTime != 0 && System.nanoTime() - vsyncTime > DrawController.refreshInterval) {
                    DrawController.shouldSkip = true;
                }
            }
            InterceptDrawListener interceptDrawListener = DrawController.interceptDrawListener;
            if (interceptDrawListener != null && interceptDrawListener.onInterceptDraw()) {
                return DrawController.interceptDrawListener.onDraw();
            }
            int i = DrawController.sDrawMode;
            if (i == 1) {
                return false;
            }
            if (i != 2) {
                return true;
            }
            int i2 = DrawController.index + 1;
            DrawController.index = i2;
            int i3 = DrawController.sDrawLevel;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2 && i2 % 3 == 0) {
                        return false;
                    }
                    return true;
                }
                if (i2 % 4 == 0) {
                    return false;
                }
                return true;
            }
            if (i2 % 5 == 0) {
                return false;
            }
            return true;
        }

        public static boolean com_bytedance_common_jato_gfx_DrawController$MyPreDrawListener_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(MyPreDrawListener myPreDrawListener) {
            boolean zCom_bytedance_common_jato_gfx_DrawController$MyPreDrawListener__onPreDraw$___twin___ = myPreDrawListener.com_bytedance_common_jato_gfx_DrawController$MyPreDrawListener__onPreDraw$___twin___();
            if (!zCom_bytedance_common_jato_gfx_DrawController$MyPreDrawListener__onPreDraw$___twin___) {
                String strCheckClassName = OnPreDrawLancet.checkClassName(myPreDrawListener.getClass().getName());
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
                return zCom_bytedance_common_jato_gfx_DrawController$MyPreDrawListener__onPreDraw$___twin___;
            }
            OnPreDrawLancet.cancelCount = 0;
            return zCom_bytedance_common_jato_gfx_DrawController$MyPreDrawListener__onPreDraw$___twin___;
        }
    }

    public static class CallbackWapper extends WindowCallbackWrapper {
        public CallbackWapper(Window.Callback callback) {
            super(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            InputCallBack inputCallBack;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - DrawController.lastInputTime > DrawController.inputThreshold) {
                DrawController.lastInputTime = jCurrentTimeMillis;
                if (motionEvent.getAction() == 0 && (inputCallBack = DrawController.inputCallBack) != null) {
                    inputCallBack.onInput();
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    public static void setActivityFilter(ActivityFilter activityFilter2) {
        activityFilter = activityFilter2;
    }

    public static void setInputCallBack(InputCallBack inputCallBack2) {
        inputCallBack = inputCallBack2;
    }

    public static void setInputThreshold(int i) {
        inputThreshold = i;
    }

    public static void setInterceptDrawListener(InterceptDrawListener interceptDrawListener2) {
        interceptDrawListener = interceptDrawListener2;
    }

    public static synchronized void init(Context context) {
        if (isInited) {
            return;
        }
        ((Application) context).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.common.jato.gfx.DrawController.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                ActivityFilter activityFilter2 = DrawController.activityFilter;
                if (activityFilter2 != null && activityFilter2.onActive(activity)) {
                    Window.Callback callback = activity.getWindow().getCallback();
                    if (callback != null) {
                        activity.getWindow().setCallback(new CallbackWapper(callback));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getViewTreeObserver(), new MyPreDrawListener());
                }
            }
        });
        isInited = true;
    }

    public static void setDrawMode(int i, int i2) {
        sDrawMode = i;
        sDrawLevel = i2;
        index = 1;
    }

    public static void updateRate(Context context, float f) {
        float refreshRate = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRefreshRate();
        if (refreshRate == 0.0f) {
            refreshRate = 60.0f;
        }
        int i = (int) (1.0E9f / refreshRate);
        refreshInterval = i;
        if (i > 16666666) {
            refreshInterval = 16666666;
        }
        if (refreshInterval < 8333333) {
            refreshInterval = 8333333;
        }
        int i2 = (int) (refreshInterval * f);
        refreshInterval = i2;
        if (i2 < 4000000) {
            refreshInterval = 4000000;
        }
    }
}
