package com.bytedance.ies.ugc.appcontext;

import X.C1A38;
import X.C21684319mw;
import X.C692702gM;
import X.InterfaceC1178470gfC;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AppMonitor {
    public static final AppMonitor INSTANCE = new AppMonitor();
    public static final PublishSubject<C692702gM> activityCreatedSubject;
    public static final PublishSubject<C692702gM> activityCreatedSubjectSync;
    public static final PublishSubject<Activity> activityDestroyedSubject;
    public static final PublishSubject<Activity> activityDestroyedSubjectSync;
    public static final PublishSubject<Activity> activityPausedSubject;
    public static final PublishSubject<Activity> activityPausedSubjectSync;
    public static final PublishSubject<Activity> activityResumedSubject;
    public static final PublishSubject<Activity> activityResumedSubjectSync;
    public static final PublishSubject<C692702gM> activitySaveInstanceSubject;
    public static final PublishSubject<C692702gM> activitySaveInstanceSubjectSync;
    public static final PublishSubject<Activity> activityStartedSubject;
    public static final PublishSubject<Activity> activityStartedSubjectSync;
    public static final PublishSubject<Activity> activityStoppedSubject;
    public static final PublishSubject<Activity> activityStoppedSubjectSync;
    public static final List<WeakReference<Activity>> allResumeActivity;
    public static final PublishSubject<Boolean> appEnterBackgroundSubject;
    public static final PublishSubject<Application> appQuitSubject;
    public static WeakReference<Activity> currentActivity;
    public static int foregroundActivityCount;
    public static boolean isColdLaunch;
    public static WeakReference<Activity> lastActivity;
    public static long mForegroundTotalTime;
    public static volatile boolean mIsActivityPaused;
    public static volatile boolean mIsAppBackground;
    public static volatile boolean mIsHomeActivityLaunch;
    public static volatile long mLastTimeEnterBackground;
    public static volatile long mLastTimeEnterForeground;
    public static int mMainActvityCount;
    public static int mSearchActivityCount;
    public static boolean mSerial;
    public static Handler mSerialExecute;
    public static boolean mSerialPending;
    public static LinkedList<Runnable> mSerialQueue;
    public static boolean mSetupFirstFrame;
    public static boolean mSetupSerial;
    public static boolean mSyncMsg;
    public static boolean mWaitFirstFrame;
    public static C1A38 processActivityLifecycleFilter;
    public static AppMonitorProcessHelper processHelper;

    /* loaded from: classes45.dex */
    public interface IHomeActivity {
    }

    public final WeakReference<Activity> getCurrentActivityReference() {
        return currentActivity;
    }

    public final int getForegroundActivityCount() {
        return foregroundActivityCount;
    }

    public final long getLastTimeEnterBackground() {
        return mLastTimeEnterBackground;
    }

    public final long getLastTimeEnterForeground() {
        return mLastTimeEnterForeground;
    }

    public final C1A38 getProcessActivityLifecycleFilter() {
        return processActivityLifecycleFilter;
    }

    public final AppMonitorProcessHelper getProcessHelper() {
        return processHelper;
    }

    public final boolean isActivityOnPaused() {
        return mIsActivityPaused;
    }

    public final boolean isAppBackground() {
        return mIsAppBackground;
    }

    public final boolean isColdLaunch() {
        return isColdLaunch;
    }

    public final boolean isHomeActivityLaunch() {
        return mIsHomeActivityLaunch;
    }

    public final boolean isAppHot() {
        if (mMainActvityCount > 0) {
            return true;
        }
        return false;
    }

    public final boolean isHomeActivityTop() {
        return getCurrentActivity() instanceof IHomeActivity;
    }

    public final Observable<C692702gM> getActivityCreatedOb() {
        Observable<C692702gM> observableShare = activityCreatedSubject.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<C692702gM> getActivityCreatedObSync() {
        Observable<C692702gM> observableShare = activityCreatedSubjectSync.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Activity> getActivityDestoryedOb() {
        Observable<Activity> observableShare = activityDestroyedSubject.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Activity> getActivityDestroyedObSync() {
        Observable<Activity> observableShare = activityDestroyedSubjectSync.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Activity> getActivityPausedOb() {
        Observable<Activity> observableShare = activityPausedSubject.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Activity> getActivityPausedObSync() {
        Observable<Activity> observableShare = activityPausedSubjectSync.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Activity> getActivityResumedOb() {
        Observable<Activity> observableShare = activityResumedSubject.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Activity> getActivityResumedObSync() {
        Observable<Activity> observableShare = activityResumedSubjectSync.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<C692702gM> getActivitySaveInstanceOb() {
        Observable<C692702gM> observableShare = activitySaveInstanceSubject.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<C692702gM> getActivitySaveInstanceObSync() {
        Observable<C692702gM> observableShare = activitySaveInstanceSubjectSync.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Activity> getActivityStartedOb() {
        Observable<Activity> observableShare = activityStartedSubject.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Activity> getActivityStartedObSync() {
        Observable<Activity> observableShare = activityStartedSubjectSync.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Activity> getActivityStoppedOb() {
        Observable<Activity> observableShare = activityStoppedSubject.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Activity> getActivityStoppedObSync() {
        Observable<Activity> observableShare = activityStoppedSubjectSync.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Boolean> getAppEnterBackgroundOb() {
        Observable<Boolean> observableShare = appEnterBackgroundSubject.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Observable<Application> getAppQuitOb() {
        Observable<Application> observableShare = appQuitSubject.share();
        Intrinsics.checkNotNullExpressionValue(observableShare, "share(...)");
        return observableShare;
    }

    public final Activity getCurrentActivity() {
        WeakReference<Activity> weakReference = currentActivity;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final boolean isAppHotLaunch() {
        if (mMainActvityCount <= 0 && mSearchActivityCount <= 0) {
            return false;
        }
        return true;
    }

    public final boolean isHomeActivityLast() {
        Activity activity;
        WeakReference<Activity> weakReference = lastActivity;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        return activity instanceof IHomeActivity;
    }

    public final void onFeedFirstFrame() {
        boolean z = true;
        mSetupFirstFrame = true;
        if (mWaitFirstFrame) {
            if (!mSetupSerial) {
                z = false;
            }
            mSerial = z;
        }
    }

    public final Activity getTopResumeActivity() {
        Object objCreateFailure;
        Activity currentActivity2 = getCurrentActivity();
        if (currentActivity2 == null) {
            Object obj = null;
            try {
                WeakReference weakReference = (WeakReference) CollectionsKt___CollectionsKt.lastOrNull((List) allResumeActivity);
                if (weakReference != null) {
                    objCreateFailure = (Activity) weakReference.get();
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.app8.AppMonitor", "getTopResumeActivity", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (Activity) obj;
        }
        return currentActivity2;
    }

    static {
        PublishSubject<C692702gM> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        activityCreatedSubject = publishSubjectCreate;
        PublishSubject<Activity> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        activityStartedSubject = publishSubjectCreate2;
        PublishSubject<Activity> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        activityResumedSubject = publishSubjectCreate3;
        PublishSubject<Activity> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        activityPausedSubject = publishSubjectCreate4;
        PublishSubject<Activity> publishSubjectCreate5 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate5, "create(...)");
        activityStoppedSubject = publishSubjectCreate5;
        PublishSubject<Activity> publishSubjectCreate6 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate6, "create(...)");
        activityDestroyedSubject = publishSubjectCreate6;
        PublishSubject<C692702gM> publishSubjectCreate7 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate7, "create(...)");
        activitySaveInstanceSubject = publishSubjectCreate7;
        PublishSubject<C692702gM> publishSubjectCreate8 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate8, "create(...)");
        activityCreatedSubjectSync = publishSubjectCreate8;
        PublishSubject<Activity> publishSubjectCreate9 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate9, "create(...)");
        activityStartedSubjectSync = publishSubjectCreate9;
        PublishSubject<Activity> publishSubjectCreate10 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate10, "create(...)");
        activityResumedSubjectSync = publishSubjectCreate10;
        PublishSubject<Activity> publishSubjectCreate11 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate11, "create(...)");
        activityPausedSubjectSync = publishSubjectCreate11;
        PublishSubject<Activity> publishSubjectCreate12 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate12, "create(...)");
        activityStoppedSubjectSync = publishSubjectCreate12;
        PublishSubject<Activity> publishSubjectCreate13 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate13, "create(...)");
        activityDestroyedSubjectSync = publishSubjectCreate13;
        PublishSubject<C692702gM> publishSubjectCreate14 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate14, "create(...)");
        activitySaveInstanceSubjectSync = publishSubjectCreate14;
        PublishSubject<Boolean> publishSubjectCreate15 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate15, "create(...)");
        appEnterBackgroundSubject = publishSubjectCreate15;
        PublishSubject<Application> publishSubjectCreate16 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate16, "create(...)");
        appQuitSubject = publishSubjectCreate16;
        isColdLaunch = true;
        mIsAppBackground = true;
        mSyncMsg = true;
        allResumeActivity = new ArrayList();
    }

    public final void setProcessActivityLifecycleFilter(C1A38 c1a38) {
        processActivityLifecycleFilter = c1a38;
    }

    public final void cleanResumeActivityList(final Activity activity) {
        CollectionsKt__MutableCollectionsKt.removeAll((List) allResumeActivity, (Function1) new Function1<WeakReference<Activity>, Boolean>() { // from class: com.bytedance.ies.ugc.appcontext.AppMonitor.cleanResumeActivityList.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(WeakReference<Activity> weakReference) {
                boolean z;
                WeakReference<Activity> it = weakReference;
                Intrinsics.checkNotNullParameter(it, "it");
                Activity activity2 = it.get();
                if (activity2 != null && activity2 != activity) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    public final long getForegroundUseTime(long j) {
        if (!isAppBackground() && j > mLastTimeEnterForeground) {
            return mForegroundTotalTime + (j - mLastTimeEnterForeground);
        }
        return mForegroundTotalTime;
    }

    public final void init(final Application app2) {
        Intrinsics.checkNotNullParameter(app2, "app");
        processHelper = new AppMonitorProcessHelper(app2);
        app2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.ies.ugc.appcontext.AppMonitor.init.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if ((activity instanceof IHomeActivity) || TextUtils.equals(activity.getClass().getName(), "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity")) {
                    AppMonitor appMonitor = AppMonitor.INSTANCE;
                    AppMonitor.mIsHomeActivityLaunch = false;
                    AppMonitor.mMainActvityCount--;
                }
                if (activity instanceof InterfaceC1178470gfC) {
                    AppMonitor.mSearchActivityCount--;
                }
                if (AppMonitor.mSerial) {
                    AppMonitor.activityDestroyedSubjectSync.onNext(activity);
                    AppMonitor.INSTANCE.enqueueAction(jCurrentTimeMillis, "onActivityDestroyed", new ALambdaS873S0100000_42(activity, 77));
                    if (AppMonitor.foregroundActivityCount == 0) {
                        AppMonitor.appQuitSubject.onNext(app2);
                    }
                } else {
                    AppMonitor.activityDestroyedSubjectSync.onNext(activity);
                    AppMonitor.activityDestroyedSubject.onNext(activity);
                    if (AppMonitor.foregroundActivityCount == 0) {
                        AppMonitor.appQuitSubject.onNext(app2);
                    }
                }
                LifecycleCallbackProxy.Companion.getInstance().onActivityDestroyed(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                long jCurrentTimeMillis = System.currentTimeMillis();
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                AppMonitorProcessHelper processHelper2 = appMonitor.getProcessHelper();
                if (processHelper2 != null) {
                    if (processHelper2.LJFF()) {
                        String strLIZLLL = processHelper2.LIZLLL();
                        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "<get-curProcessName>(...)");
                        String name = activity.getClass().getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        processHelper2.LIZJ.onNext(new C21684319mw(strLIZLLL, activity, name));
                    } else {
                        String strLIZLLL2 = processHelper2.LIZLLL();
                        Intrinsics.checkNotNullExpressionValue(strLIZLLL2, "<get-curProcessName>(...)");
                        if (AppMonitorProcessHelper.LIZ(strLIZLLL2)) {
                            processHelper2.LJII(activity, "ACTIVITY_METHOD_PAUSED");
                        }
                    }
                }
                if (appMonitor.getProcessActivityLifecycleFilter() != null) {
                    C1A38 processActivityLifecycleFilter2 = appMonitor.getProcessActivityLifecycleFilter();
                    Intrinsics.checkNotNull(processActivityLifecycleFilter2);
                    if (processActivityLifecycleFilter2.LIZ(activity)) {
                        appMonitor.setCurrentActivity(null);
                    }
                }
                appMonitor.cleanResumeActivityList(activity);
                AppMonitor.mIsActivityPaused = true;
                if (AppMonitor.mSerial) {
                    AppMonitor.activityPausedSubjectSync.onNext(activity);
                    appMonitor.enqueueAction(jCurrentTimeMillis, "onActivityPaused", new ALambdaS873S0100000_42(activity, 78));
                } else {
                    AppMonitor.activityPausedSubjectSync.onNext(activity);
                    AppMonitor.activityPausedSubject.onNext(activity);
                }
                LifecycleCallbackProxy.Companion.getInstance().onActivityPaused(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                long jCurrentTimeMillis = System.currentTimeMillis();
                AppMonitorProcessHelper processHelper2 = AppMonitor.INSTANCE.getProcessHelper();
                if (processHelper2 != null) {
                    if (processHelper2.LJFF()) {
                        for (Map.Entry<String, String> entry : processHelper2.LIZLLL.entrySet()) {
                            processHelper2.LIZJ.onNext(new C21684319mw(entry.getKey(), null, entry.getValue()));
                        }
                        processHelper2.LIZLLL.clear();
                        String strLIZLLL = processHelper2.LIZLLL();
                        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "<get-curProcessName>(...)");
                        String name = activity.getClass().getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        processHelper2.LIZIZ.onNext(new C21684319mw(strLIZLLL, activity, name));
                    } else {
                        String strLIZLLL2 = processHelper2.LIZLLL();
                        Intrinsics.checkNotNullExpressionValue(strLIZLLL2, "<get-curProcessName>(...)");
                        if (AppMonitorProcessHelper.LIZ(strLIZLLL2)) {
                            processHelper2.LJII(activity, "ACTIVITY_METHOD_RESUMED");
                        }
                    }
                }
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                if (appMonitor.getProcessActivityLifecycleFilter() != null) {
                    C1A38 processActivityLifecycleFilter2 = appMonitor.getProcessActivityLifecycleFilter();
                    Intrinsics.checkNotNull(processActivityLifecycleFilter2);
                    if (processActivityLifecycleFilter2.LIZ(activity)) {
                        appMonitor.setCurrentActivity(activity);
                    }
                }
                appMonitor.cleanResumeActivityList(activity);
                AppMonitor.allResumeActivity.add(new WeakReference<>(activity));
                AppMonitor.mIsActivityPaused = false;
                if (AppMonitor.mSerial) {
                    AppMonitor.activityResumedSubjectSync.onNext(activity);
                    appMonitor.enqueueAction(jCurrentTimeMillis, "onActivityResumed", new ALambdaS873S0100000_42(activity, 79));
                } else {
                    AppMonitor.activityResumedSubjectSync.onNext(activity);
                    AppMonitor.activityResumedSubject.onNext(activity);
                }
                LifecycleCallbackProxy.Companion.getInstance().onActivityResumed(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                long jCurrentTimeMillis = System.currentTimeMillis();
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                AppMonitorProcessHelper processHelper2 = appMonitor.getProcessHelper();
                if (processHelper2 != null) {
                    int i = processHelper2.LJIIJ + 1;
                    processHelper2.LJIIJ = i;
                    if (i == 1) {
                        processHelper2.LJIIJJI = true;
                        if (processHelper2.LJFF()) {
                            String strLIZLLL = processHelper2.LIZLLL();
                            Intrinsics.checkNotNullExpressionValue(strLIZLLL, "<get-curProcessName>(...)");
                            processHelper2.LJ = strLIZLLL;
                            processHelper2.LIZJ();
                            processHelper2.LIZIZ();
                        } else {
                            String strLIZLLL2 = processHelper2.LIZLLL();
                            Intrinsics.checkNotNullExpressionValue(strLIZLLL2, "<get-curProcessName>(...)");
                            if (AppMonitorProcessHelper.LIZ(strLIZLLL2)) {
                                processHelper2.LJIIIIZZ(processHelper2.LJIIJJI);
                            }
                        }
                    }
                }
                int i2 = AppMonitor.foregroundActivityCount + 1;
                AppMonitor.foregroundActivityCount = i2;
                if (i2 == 1) {
                    AppMonitor.mIsAppBackground = false;
                    AppMonitor.mLastTimeEnterForeground = System.currentTimeMillis();
                    AppMonitor.appEnterBackgroundSubject.onNext(Boolean.valueOf(AppMonitor.mIsAppBackground));
                    LifecycleCallbackProxy.Companion.getInstance().onAppEnterForeground(activity);
                }
                if (AppMonitor.mSerial) {
                    AppMonitor.activityStartedSubjectSync.onNext(activity);
                    appMonitor.enqueueAction(jCurrentTimeMillis, "onActivityStarted", new ALambdaS873S0100000_42(activity, 80));
                } else {
                    AppMonitor.activityStartedSubjectSync.onNext(activity);
                    AppMonitor.activityStartedSubject.onNext(activity);
                }
                LifecycleCallbackProxy.Companion.getInstance().onActivityStarted(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                long jCurrentTimeMillis = System.currentTimeMillis();
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                AppMonitorProcessHelper processHelper2 = appMonitor.getProcessHelper();
                if (processHelper2 != null) {
                    int i = processHelper2.LJIIJ - 1;
                    processHelper2.LJIIJ = i;
                    if (i == 0) {
                        processHelper2.LJIIJJI = false;
                        if (processHelper2.LJFF()) {
                            if (Intrinsics.areEqual(processHelper2.LJ, processHelper2.LIZLLL())) {
                                processHelper2.LJ = "";
                            }
                            processHelper2.LIZJ();
                            processHelper2.LIZIZ();
                        } else {
                            String strLIZLLL = processHelper2.LIZLLL();
                            Intrinsics.checkNotNullExpressionValue(strLIZLLL, "<get-curProcessName>(...)");
                            if (AppMonitorProcessHelper.LIZ(strLIZLLL)) {
                                processHelper2.LJIIIIZZ(processHelper2.LJIIJJI);
                            }
                        }
                    }
                }
                int i2 = AppMonitor.foregroundActivityCount - 1;
                AppMonitor.foregroundActivityCount = i2;
                if (i2 == 0) {
                    AppMonitor.mIsAppBackground = true;
                    if (AppMonitor.isColdLaunch) {
                        AppMonitor.isColdLaunch = false;
                    }
                    AppMonitor.mLastTimeEnterBackground = System.currentTimeMillis();
                    if (AppMonitor.mLastTimeEnterForeground > 0) {
                        AppMonitor.mForegroundTotalTime += AppMonitor.mLastTimeEnterBackground - AppMonitor.mLastTimeEnterForeground;
                    }
                    AppMonitor.appEnterBackgroundSubject.onNext(Boolean.valueOf(AppMonitor.mIsAppBackground));
                    LifecycleCallbackProxy.Companion.getInstance().onAppEnterBackGround(activity);
                }
                if (AppMonitor.mSerial) {
                    AppMonitor.activityStoppedSubjectSync.onNext(activity);
                    appMonitor.enqueueAction(jCurrentTimeMillis, "onActivityStopped", new ALambdaS873S0100000_42(activity, 81));
                } else {
                    AppMonitor.activityStoppedSubjectSync.onNext(activity);
                    AppMonitor.activityStoppedSubject.onNext(activity);
                }
                LifecycleCallbackProxy.Companion.getInstance().onActivityStopped(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if ((activity instanceof IHomeActivity) || TextUtils.equals(activity.getClass().getName(), "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity")) {
                    AppMonitor appMonitor = AppMonitor.INSTANCE;
                    AppMonitor.mIsHomeActivityLaunch = true;
                    AppMonitor.mMainActvityCount++;
                }
                if (activity instanceof InterfaceC1178470gfC) {
                    AppMonitor.mSearchActivityCount++;
                }
                if (AppMonitor.mSerial) {
                    AppMonitor.activityCreatedSubjectSync.onNext(new C692702gM(activity, bundle));
                    AppMonitor.INSTANCE.enqueueAction(jCurrentTimeMillis, "onActivityCreated", new ALambdaS576S0200000_51(activity, bundle, 42));
                } else {
                    AppMonitor.activityCreatedSubjectSync.onNext(new C692702gM(activity, bundle));
                    AppMonitor.activityCreatedSubject.onNext(new C692702gM(activity, bundle));
                }
                LifecycleCallbackProxy.Companion.getInstance().onActivityCreated(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (AppMonitor.mSerial) {
                    AppMonitor.activitySaveInstanceSubjectSync.onNext(new C692702gM(activity, bundle));
                    AppMonitor.INSTANCE.enqueueAction(jCurrentTimeMillis, "onActivitySaveInstanceState", new ALambdaS576S0200000_51(activity, bundle, 43));
                } else {
                    AppMonitor.activitySaveInstanceSubjectSync.onNext(new C692702gM(activity, bundle));
                    AppMonitor.activitySaveInstanceSubject.onNext(new C692702gM(activity, bundle));
                }
                LifecycleCallbackProxy.Companion.getInstance().onActivitySaveInstanceState(activity, bundle);
            }
        });
    }

    public final void setCurrentActivity(Activity activity) {
        if (activity == null) {
            currentActivity = null;
        } else {
            currentActivity = new WeakReference<>(activity);
            lastActivity = new WeakReference<>(activity);
        }
    }

    public final void doInvokeIfNeed(String str) {
        Integer numValueOf;
        LinkedList<Runnable> linkedList;
        LinkedList<Runnable> linkedList2;
        Runnable runnablePoll;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doInvokeIfNeed[");
        sb.append(str);
        sb.append("]: ");
        LinkedList<Runnable> linkedList3 = mSerialQueue;
        if (linkedList3 != null) {
            numValueOf = Integer.valueOf(linkedList3.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (!mSerialPending && (linkedList = mSerialQueue) != null && (!linkedList.isEmpty()) && (linkedList2 = mSerialQueue) != null && (runnablePoll = linkedList2.poll()) != null) {
            mSerialPending = true;
            Message messageObtain = Message.obtain(mSerialExecute, runnablePoll);
            if (mSyncMsg) {
                messageObtain.setAsynchronous(true);
            }
            Handler handler = mSerialExecute;
            if (handler != null) {
                AsyncStackHandler.sendMessageAtFrontOfQueue(handler, messageObtain);
            }
        }
    }

    public final void enqueueAction(long j, String str, final Function0<Unit> function0) {
        LinkedList<Runnable> linkedList = mSerialQueue;
        if (linkedList != null) {
            linkedList.offer(new Runnable() { // from class: X.19sN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    System.currentTimeMillis();
                    function0.invoke();
                    AppMonitor.mSerialPending = false;
                    AppMonitor.INSTANCE.doInvokeIfNeed("loop");
                }
            });
        }
        doInvokeIfNeed("enqueue");
    }

    public final void setSerial(boolean z, boolean z2, boolean z3) {
        if (mSetupSerial) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AppMonitor_setSerial_mSerialExecute");
        mSerialExecute = transmitHandler;
        mSerialQueue = new LinkedList<>();
        mSetupSerial = z;
        mWaitFirstFrame = z3;
        if (z3) {
            if (z && mSetupFirstFrame) {
                z = true;
            } else {
                z = false;
            }
        }
        mSerial = z;
        mSyncMsg = z2;
    }
}
