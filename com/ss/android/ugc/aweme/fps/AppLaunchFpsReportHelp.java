package com.ss.android.ugc.aweme.fps;

import X.C1256170igW;
import X.C1256180igX;
import X.C1257840ijD;
import X.RunnableC1256160igV;
import X.ViewTreeObserverOnWindowFocusChangeListenerC1256150igU;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationViewOld;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment;
import com.ss.android.ugc.aweme.experiment.SlardarFpsSamplingMonitorOptAB;
import com.ss.android.ugc.aweme.optimize.FirstLaunchPostCommitExecutor;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public final class AppLaunchFpsReportHelp {
    public static final AppLaunchFpsReportHelp LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static final C1257840ijD LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final RunnableC1256160igV LJIIJ;

    public static abstract class LifecycleMonitor implements LifecycleAutoRegisterCallback {
        public int activeActivityCount;
        public int activityCount;
        public final Lazy application$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(912));
        public String firstActivityName = "";
        public boolean isFirstActivityPushOrDeepLink;
        public boolean isMainActivity;
        public boolean startFpsMonitor;
        public ViewTreeObserverOnWindowFocusChangeListenerC1256150igU windowFocusListener;

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ int getPriority() {
            return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public /* synthetic */ boolean isEnable() {
            return LifecycleAutoRegisterCallback.CC.$default$isEnable(this);
        }

        public abstract boolean isMainActivity(Activity activity);

        public abstract boolean isPushOrDeepLinkActivity(Activity activity);

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivityDestroyed(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onActivityDestroyed(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivityPaused(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onActivityPaused(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivityResumed(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onActivityResumed(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            LifecycleAutoRegisterCallback.CC.$default$onActivitySaveInstanceState(this, activity, bundle);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ void onAppEnterBackGround(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onAppEnterBackGround(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ void onAppEnterForeground(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onAppEnterForeground(this, activity);
        }

        private final Application getApplication() {
            Object value = this.application$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Application) value;
        }

        public final void release() {
            AppLaunchFpsReportHelp.LJIIIIZZ.setValue(AppLaunchFpsReportHelp.LIZ, AppLaunchFpsReportHelp.LIZIZ[1], null);
            getApplication().unregisterActivityLifecycleCallbacks(this);
            ViewTreeObserverOnWindowFocusChangeListenerC1256150igU viewTreeObserverOnWindowFocusChangeListenerC1256150igU = this.windowFocusListener;
            if (viewTreeObserverOnWindowFocusChangeListenerC1256150igU != null) {
                viewTreeObserverOnWindowFocusChangeListenerC1256150igU.LIZ();
            }
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int i = this.activeActivityCount - 1;
            this.activeActivityCount = i;
            if (i == 0) {
                AppLaunchFpsReportHelp.LIZLLL(3);
            }
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            String simpleName;
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.activeActivityCount++;
            if (this.startFpsMonitor && !AppLaunchFpsReportHelp.LIZLLL) {
                try {
                    this.startFpsMonitor = false;
                    String str = this.firstActivityName;
                    boolean z = this.isMainActivity;
                    if (this.activityCount > 1) {
                        simpleName = activity.getClass().getSimpleName();
                    } else {
                        simpleName = null;
                    }
                    startFpsMonitor(activity, str, z, simpleName);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fp.app85", "oacsta7", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(th);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int i = this.activityCount + 1;
            this.activityCount = i;
            if (1 == i) {
                if (System.currentTimeMillis() - AppLaunchFpsReportHelp.LIZ() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    AppLaunchFpsReportHelp.LJIIIIZZ.setValue(AppLaunchFpsReportHelp.LIZ, AppLaunchFpsReportHelp.LIZIZ[1], null);
                    getApplication().unregisterActivityLifecycleCallbacks(this);
                    return;
                }
                String simpleName = activity.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                this.firstActivityName = simpleName;
                boolean zIsMainActivity = isMainActivity(activity);
                this.isMainActivity = zIsMainActivity;
                if (!zIsMainActivity) {
                    this.isFirstActivityPushOrDeepLink = isPushOrDeepLinkActivity(activity);
                }
                this.startFpsMonitor = true;
                return;
            }
            if (2 == i) {
                if (this.isFirstActivityPushOrDeepLink) {
                    if (AppLaunchFpsReportHelp.LIZLLL) {
                        String simpleName2 = activity.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                        FpsMonitorFactory.Companion.getClass();
                        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("system_launch");
                        if (fpsMonitorLIZ != null) {
                            fpsMonitorLIZ.LIZ(simpleName2, "sec_activity_name");
                            return;
                        }
                        return;
                    }
                    FpsMonitorFactory.Companion.getClass();
                    FpsMonitor fpsMonitorLIZ2 = FpsMonitorFactory.Companion.LIZ("system_launch");
                    if (fpsMonitorLIZ2 != null) {
                        fpsMonitorLIZ2.LIZ(1, "sec_start_monitor");
                    }
                    if (System.currentTimeMillis() - AppLaunchFpsReportHelp.LIZ() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        AppLaunchFpsReportHelp.LIZLLL(4);
                        return;
                    } else {
                        this.startFpsMonitor = true;
                        return;
                    }
                }
                AppLaunchFpsReportHelp.LJI = true;
                return;
            }
            AppLaunchFpsReportHelp.LJI = true;
        }

        private final void startFpsMonitor(Activity activity, String str, boolean z, String str2) {
            ViewTreeObserver viewTreeObserver;
            View viewFindViewById = activity.findViewById(R.id.content);
            if (viewFindViewById != null && (viewTreeObserver = viewFindViewById.getViewTreeObserver()) != null) {
                ViewTreeObserverOnWindowFocusChangeListenerC1256150igU viewTreeObserverOnWindowFocusChangeListenerC1256150igU = new ViewTreeObserverOnWindowFocusChangeListenerC1256150igU(activity, str, str2, z);
                this.windowFocusListener = viewTreeObserverOnWindowFocusChangeListenerC1256150igU;
                viewTreeObserver.addOnWindowFocusChangeListener(viewTreeObserverOnWindowFocusChangeListenerC1256150igU);
            }
        }
    }

    public static final long LIZ() {
        return ((Number) LIZJ.getValue(LIZ, LIZIZ[0])).longValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if ((SlardarFpsSamplingMonitorOptAB.LIZ() & 1) <= 0 || ((Boolean) SlardarConfigHelper.LIZIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    static {
        AppLaunchFpsReportHelp appLaunchFpsReportHelp = LIZ;
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(appLaunchFpsReportHelp, AppLaunchFpsReportHelp.class, "start", "getStart()J", 0);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(appLaunchFpsReportHelp, AppLaunchFpsReportHelp.class, "lifecycleMonitor", "getLifecycleMonitor()Lcom/ss/android/ugc/aweme/fps/AppLaunchFpsReportHelp$LifecycleMonitor;", 0);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        LIZIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2};
        LIZ = new AppLaunchFpsReportHelp();
        LIZJ = new C1257840ijD(AFLambdaS325S0000000_27.get$arr$(914));
        LJIIIIZZ = new C1257840ijD(AFLambdaS325S0000000_27.get$arr$(913));
        LJIIJ = RunnableC1256160igV.a;
    }

    @JvmStatic
    public static final void LIZLLL(int i) {
        FpsMonitor fpsMonitorLIZ;
        if (!LJIIIZ) {
            FpsMonitorFactory.Companion.getClass();
            fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("system_launch");
        } else {
            fpsMonitorLIZ = null;
        }
        if (fpsMonitorLIZ != null) {
            LJIIIZ = true;
            ThreadUtils.LIZ(LJIIJ);
            if (LJ) {
                fpsMonitorLIZ.LIZ(1, "is_aweme_change");
            }
            if (LJFF) {
                fpsMonitorLIZ.LIZ(1, "is_fragment_change");
            }
            if (LJI) {
                fpsMonitorLIZ.LIZ(1, "is_activity_change");
            }
            fpsMonitorLIZ.LIZ(Integer.valueOf(i), "end_reason");
            fpsMonitorLIZ.stop();
        } else {
            FpsMonitorFactory.Companion.getClass();
            FpsMonitor fpsMonitorLIZ2 = FpsMonitorFactory.Companion.LIZ("system_launch_first_feed");
            if (fpsMonitorLIZ2 != null) {
                if (LJ) {
                    fpsMonitorLIZ2.LIZ(1, "is_aweme_change");
                }
                if (LJFF) {
                    fpsMonitorLIZ2.LIZ(1, "is_fragment_change");
                }
                if (LJI) {
                    fpsMonitorLIZ2.LIZ(1, "is_activity_change");
                }
                fpsMonitorLIZ2.stop();
            }
        }
        LifecycleMonitor lifecycleMonitor = (LifecycleMonitor) LJIIIIZZ.getValue(LIZ, LIZIZ[1]);
        if (lifecycleMonitor != null) {
            lifecycleMonitor.release();
        }
        C1256170igW.LIZ = false;
        DoubleColorBallAnimationViewOld.setIsOpenInvalidateDelayExp(C1256170igW.LIZ());
        C1256180igX.LIZ = false;
        FirstLaunchPostCommitExecutor.LIZIZ = false;
        Map<Object, Runnable> map = FYPAnimationDelayExperiment.LIZ;
        if (ABManager.getInstance().getIntValue(true, "animation_delay_start_ab", 31744, 0) == 1) {
            FYPAnimationDelayExperiment.LIZJ();
        }
    }

    @JvmStatic
    public static final void LIZJ(Activity activity, String str, boolean z) {
        FpsMonitor fpsMonitorLIZ;
        if (LIZLLL && !LJII && !LJI) {
            LJII = true;
            if (!LJIIIZ) {
                FpsMonitorFactory.Companion.getClass();
                fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("system_launch");
            } else {
                fpsMonitorLIZ = null;
            }
            if (fpsMonitorLIZ != null) {
                if (z) {
                    fpsMonitorLIZ.LIZ(1, "is_live");
                }
                if (str != null && str.length() != 0) {
                    fpsMonitorLIZ.LIZ(str, "event_type");
                }
                RunnableC1256160igV runnableC1256160igV = LJIIJ;
                ThreadUtils.LIZ(runnableC1256160igV);
                ThreadUtils.LIZJ(5000L, runnableC1256160igV);
                return;
            }
            if (System.currentTimeMillis() - LIZ() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return;
            }
            FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("system_launch_first_feed");
            if (z) {
                fpsMonitorCreate.LIZ(1, "is_live");
            }
            if (str != null && str.length() != 0) {
                fpsMonitorCreate.LIZ(str, "event_type");
            }
            if (activity != null) {
                fpsMonitorCreate.LIZ(activity.getClass().getSimpleName(), "activity_name");
            }
            fpsMonitorCreate.start();
            RunnableC1256160igV runnableC1256160igV2 = LJIIJ;
            ThreadUtils.LIZ(runnableC1256160igV2);
            ThreadUtils.LIZJ(5000L, runnableC1256160igV2);
        }
    }
}
