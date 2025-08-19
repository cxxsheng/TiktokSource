package com.ss.android.ugc.aweme.utils;

import X.C240000pX;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.ability.AppMonitorAbility;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;

/* loaded from: classes44.dex */
public final class ActivityStack {
    public static LinkedList<Activity> sActivityStack = new LinkedList<>();
    public static WeakContainer<Activity> sStartedActivities = new WeakContainer<>();
    public static boolean sAppBackGround = true;
    public static Application.ActivityLifecycleCallbacks lifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: X.1DGy
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            if (ActivityStack.isPicInPicActivity(activity)) {
                return;
            }
            synchronized (ActivityStack.class) {
                ActivityStack.sActivityStack.remove(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            if (ActivityStack.isPicInPicActivity(activity)) {
                return;
            }
            synchronized (ActivityStack.class) {
                if (ActivityStack.sAppBackGround) {
                    ActivityStack.sAppBackGround = false;
                    if (!ActivityStack.sAppBackgroundListeners.isEmpty()) {
                        Iterator<ActivityStack.OnAppBackGroundListener> it = ActivityStack.sAppBackgroundListeners.iterator();
                        while (it.hasNext()) {
                            ActivityStack.OnAppBackGroundListener next = it.next();
                            if (next != null) {
                                next.onAppForeground();
                            }
                        }
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (ActivityStack.isPicInPicActivity(activity)) {
                return;
            }
            synchronized (ActivityStack.class) {
                ActivityStack.sStartedActivities.add(activity);
                if (ActivityStack.isLiveIndependentActivity(activity) && !ActivityStack.sActivityStack.contains(activity)) {
                    ActivityStack.sActivityStack.add(activity);
                }
                if (ActivityStack.isMiniAppHostIndependentActivity(activity) && !ActivityStack.sActivityStack.contains(activity)) {
                    ActivityStack.sActivityStack.add(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            if (ActivityStack.isPicInPicActivity(activity)) {
                return;
            }
            synchronized (ActivityStack.class) {
                ActivityStack.sStartedActivities.remove(activity);
                if (ActivityStack.isLiveIndependentActivity(activity)) {
                    ActivityStack.sActivityStack.remove(activity);
                }
                if (ActivityStack.isMiniAppHostIndependentActivity(activity)) {
                    ActivityStack.sActivityStack.remove(activity);
                }
                if (!ActivityStack.sAppBackGround && ActivityStack.sStartedActivities.isEmpty()) {
                    ActivityStack.sAppBackGround = true;
                    if (!ActivityStack.sAppBackgroundListeners.isEmpty()) {
                        Iterator<ActivityStack.OnAppBackGroundListener> it = ActivityStack.sAppBackgroundListeners.iterator();
                        while (it.hasNext()) {
                            ActivityStack.OnAppBackGroundListener next = it.next();
                            if (next != null) {
                                next.onAppBackground();
                            }
                        }
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            synchronized (ActivityStack.class) {
                if (ActivityStack.isPicInPicActivity(activity)) {
                    return;
                }
                ActivityStack.sActivityStack.remove(activity);
                ActivityStack.sActivityStack.add(activity);
            }
        }
    };
    public static WeakContainer<OnAppBackGroundListener> sAppBackgroundListeners = new WeakContainer<>();

    /* loaded from: classes42.dex */
    public interface OnAppBackGroundListener {
        void onAppBackground();

        void onAppForeground();
    }

    public static boolean isAppBackGround() {
        return sAppBackGround;
    }

    public static synchronized Activity[] getActivityStack() {
        return (Activity[]) sActivityStack.toArray(new Activity[sActivityStack.size()]);
    }

    public static synchronized Activity getTopActivity() {
        Activity last;
        if (!sActivityStack.isEmpty()) {
            last = sActivityStack.getLast();
        } else {
            last = null;
        }
        return last;
    }

    public static synchronized Activity getValidTopActivity() {
        Activity topActivity;
        topActivity = getTopActivity();
        if (topActivity != null && topActivity.isFinishing()) {
            sActivityStack.removeLast();
            topActivity = getValidTopActivity();
        }
        return topActivity;
    }

    public static synchronized Activity getMainActivity() {
        Iterator<Activity> it = sActivityStack.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if (AppMonitorAbility.LIZJ().LIZ(next)) {
                return next;
            }
        }
        return null;
    }

    public static synchronized Activity getPreviousActivity() {
        if (sActivityStack.size() >= 2) {
            LinkedList<Activity> linkedList = sActivityStack;
            return linkedList.get(linkedList.size() - 2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized Activity getResumedActivity() {
        Iterator<Activity> it = sStartedActivities.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if ((next instanceof LifecycleOwner) && ((LifecycleOwner) next).getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                return next;
            }
        }
        return null;
    }

    public static synchronized Activity[] getStartedActivitys() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<Activity> it = sStartedActivities.iterator();
        while (it != null && it.hasNext()) {
            Activity next = it.next();
            if (next != null) {
                arrayList.add(next);
            }
        }
        return (Activity[]) arrayList.toArray(new Activity[arrayList.size()]);
    }

    public static synchronized void removeAppBackGroundListener(OnAppBackGroundListener onAppBackGroundListener) {
        if (onAppBackGroundListener != null) {
            sAppBackgroundListeners.remove(onAppBackGroundListener);
        }
    }

    public static synchronized void addAppBackGroundListener(OnAppBackGroundListener onAppBackGroundListener) {
        if (onAppBackGroundListener != null) {
            if (!sAppBackgroundListeners.contains(onAppBackGroundListener)) {
                sAppBackgroundListeners.add(onAppBackGroundListener);
            }
        }
    }

    public static boolean isLiveIndependentActivity(Activity activity) {
        if (activity != null && activity.getLocalClassName().contains("LivePlayShadowActivity")) {
            return true;
        }
        return false;
    }

    public static boolean isPicInPicActivity(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            if (!activity.getLocalClassName().contains("PicInPicGuideActivity")) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.act75", "ispicinpicac", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isMiniAppHostIndependentActivity(Activity activity) {
        Lazy lazy = C240000pX.LIZ;
        if (!((Boolean) C240000pX.LIZ.getValue()).booleanValue() || activity == null || !activity.getLocalClassName().contains("MiniAppHostActivity")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        r0 = r3.get(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized android.app.Activity getPreviousActivity(android.app.Activity r5) {
        /*
            java.lang.Class<com.ss.android.ugc.aweme.utils.ActivityStack> r4 = com.ss.android.ugc.aweme.utils.ActivityStack.class
            monitor-enter(r4)
            java.util.LinkedList<android.app.Activity> r3 = com.ss.android.ugc.aweme.utils.ActivityStack.sActivityStack     // Catch: java.lang.Throwable -> L31
            int r0 = r3.size()     // Catch: java.lang.Throwable -> L31
            int r2 = r0 + (-1)
        Lb:
            if (r2 < 0) goto L2e
            java.lang.Object r0 = r3.get(r2)     // Catch: java.lang.Throwable -> L31
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> L31
            if (r0 == r5) goto L1f
            int r1 = r0.getTaskId()     // Catch: java.lang.Throwable -> L31
            int r0 = r5.getTaskId()     // Catch: java.lang.Throwable -> L31
            if (r1 == r0) goto L24
        L1f:
            int r0 = r2 + (-1)
            if (r0 < 0) goto L24
            goto L27
        L24:
            int r2 = r2 + (-1)
            goto Lb
        L27:
            java.lang.Object r0 = r3.get(r0)     // Catch: java.lang.Throwable -> L31
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> L31
            goto L2f
        L2e:
            r0 = 0
        L2f:
            monitor-exit(r4)
            return r0
        L31:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.ActivityStack.getPreviousActivity(android.app.Activity):android.app.Activity");
    }
}
