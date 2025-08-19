package com.bytedance.salamander.ability;

import X.C1DH0;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.salamander.ability.ActivityStack;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class ActivityStack {
    public static final ActivityStack INSTANCE = new ActivityStack();
    public static LinkedList<Activity> sActivityStack = new LinkedList<>();
    public static WeakContainer<Activity> sStartedActivities = new WeakContainer<>();
    public static boolean isAppBackGround = true;
    public static Application.ActivityLifecycleCallbacks lifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: X.1DGz
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ActivityStack activityStack = ActivityStack.INSTANCE;
            if (activityStack.isPicInPicActivity(activity)) {
                return;
            }
            synchronized (ActivityStack.class) {
                activityStack.getSActivityStack().remove(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ActivityStack activityStack = ActivityStack.INSTANCE;
            if (activityStack.isPicInPicActivity(activity)) {
                return;
            }
            synchronized (ActivityStack.class) {
                activityStack.getSStartedActivities().add(activity);
                if (activityStack.isLiveIndependentActivity(activity) && !activityStack.getSActivityStack().contains(activity)) {
                    activityStack.getSActivityStack().add(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ActivityStack activityStack = ActivityStack.INSTANCE;
            if (activityStack.isPicInPicActivity(activity)) {
                return;
            }
            synchronized (ActivityStack.class) {
                if (activityStack.isAppBackGround()) {
                    activityStack.setAppBackGround(false);
                    if (!activityStack.getSAppBackgroundListeners().isEmpty()) {
                        Iterator<C1DH0> it = activityStack.getSAppBackgroundListeners().iterator();
                        while (it.hasNext()) {
                            C1DH0 next = it.next();
                            if (next != null) {
                                next.onAppForeground();
                            }
                        }
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ActivityStack activityStack = ActivityStack.INSTANCE;
            if (activityStack.isPicInPicActivity(activity)) {
                return;
            }
            synchronized (ActivityStack.class) {
                activityStack.getSStartedActivities().remove(activity);
                if (activityStack.isLiveIndependentActivity(activity)) {
                    activityStack.getSActivityStack().remove(activity);
                }
                if (!activityStack.isAppBackGround() && activityStack.getSStartedActivities().isEmpty()) {
                    activityStack.setAppBackGround(true);
                    if (!activityStack.getSAppBackgroundListeners().isEmpty()) {
                        Iterator<C1DH0> it = activityStack.getSAppBackgroundListeners().iterator();
                        while (it.hasNext()) {
                            C1DH0 next = it.next();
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
            Intrinsics.checkNotNullParameter(activity, "activity");
            synchronized (ActivityStack.class) {
                ActivityStack activityStack = ActivityStack.INSTANCE;
                if (activityStack.isPicInPicActivity(activity)) {
                    return;
                }
                activityStack.getSActivityStack().remove(activity);
                activityStack.getSActivityStack().add(activity);
            }
        }
    };
    public static WeakContainer<C1DH0> sAppBackgroundListeners = new WeakContainer<>();

    public final Application.ActivityLifecycleCallbacks getLifecycleCallbacks() {
        return lifecycleCallbacks;
    }

    public final LinkedList<Activity> getSActivityStack() {
        return sActivityStack;
    }

    public final WeakContainer<C1DH0> getSAppBackgroundListeners() {
        return sAppBackgroundListeners;
    }

    public final WeakContainer<Activity> getSStartedActivities() {
        return sStartedActivities;
    }

    public final boolean isAppBackGround() {
        return isAppBackGround;
    }

    public final synchronized Activity[] getActivityStack() {
        Object[] array;
        array = sActivityStack.toArray(new Activity[sActivityStack.size()]);
        Intrinsics.checkNotNullExpressionValue(array, "sActivityStack.toArray(activities)");
        return (Activity[]) array;
    }

    public final synchronized Activity getPreviousActivity() {
        Activity activity;
        if (sActivityStack.size() >= 2) {
            LinkedList<Activity> linkedList = sActivityStack;
            activity = linkedList.get(linkedList.size() - 2);
        } else {
            activity = null;
        }
        return activity;
    }

    public final synchronized Activity getTopActivity() {
        Activity last;
        if (!sActivityStack.isEmpty()) {
            last = sActivityStack.getLast();
        } else {
            last = null;
        }
        return last;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized Activity getResumedActivity() {
        Iterator<Activity> it = sStartedActivities.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if ((next instanceof LifecycleOwner) && ((LifecycleOwner) next).getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                return next;
            }
        }
        return null;
    }

    public final void setAppBackGround(boolean z) {
        isAppBackGround = z;
    }

    public final void setLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        Intrinsics.checkNotNullParameter(activityLifecycleCallbacks, "<set-?>");
        lifecycleCallbacks = activityLifecycleCallbacks;
    }

    public final void setSActivityStack(LinkedList<Activity> linkedList) {
        Intrinsics.checkNotNullParameter(linkedList, "<set-?>");
        sActivityStack = linkedList;
    }

    public final void setSAppBackgroundListeners(WeakContainer<C1DH0> weakContainer) {
        Intrinsics.checkNotNullParameter(weakContainer, "<set-?>");
        sAppBackgroundListeners = weakContainer;
    }

    public final void setSStartedActivities(WeakContainer<Activity> weakContainer) {
        Intrinsics.checkNotNullParameter(weakContainer, "<set-?>");
        sStartedActivities = weakContainer;
    }

    public final synchronized void removeAppBackGroundListener(C1DH0 c1dh0) {
        if (c1dh0 != null) {
            sAppBackgroundListeners.remove(c1dh0);
        }
    }

    public final synchronized void addAppBackGroundListener(C1DH0 c1dh0) {
        if (c1dh0 != null) {
            if (!sAppBackgroundListeners.contains(c1dh0)) {
                sAppBackgroundListeners.add(c1dh0);
            }
        }
    }

    public final boolean isLiveIndependentActivity(Activity activity) {
        if (activity == null) {
            return false;
        }
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "activity.localClassName");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "LivePlayShadowActivity", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final boolean isPicInPicActivity(Activity activity) {
        if (activity == null) {
            return false;
        }
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "activity.localClassName");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "PicInPicGuideActivity", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        r0 = r4.get(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized android.app.Activity getPreviousActivity(android.app.Activity r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.String r0 = "curActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)     // Catch: java.lang.Throwable -> L3c
            java.util.LinkedList<android.app.Activity> r4 = com.bytedance.salamander.ability.ActivityStack.sActivityStack     // Catch: java.lang.Throwable -> L3c
            int r0 = r4.size()     // Catch: java.lang.Throwable -> L3c
            int r3 = r0 + (-1)
            if (r3 < 0) goto L39
        L10:
            int r2 = r3 + (-1)
            java.lang.Object r1 = r4.get(r3)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = "activities[cur]"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L3c
            android.app.Activity r1 = (android.app.Activity) r1     // Catch: java.lang.Throwable -> L3c
            if (r1 == r6) goto L29
            int r1 = r1.getTaskId()     // Catch: java.lang.Throwable -> L3c
            int r0 = r6.getTaskId()     // Catch: java.lang.Throwable -> L3c
            if (r1 == r0) goto L2e
        L29:
            int r0 = r3 + (-1)
            if (r0 < 0) goto L2e
            goto L32
        L2e:
            if (r2 < 0) goto L39
            r3 = r2
            goto L10
        L32:
            java.lang.Object r0 = r4.get(r0)     // Catch: java.lang.Throwable -> L3c
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> L3c
            goto L3a
        L39:
            r0 = 0
        L3a:
            monitor-exit(r5)
            return r0
        L3c:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.salamander.ability.ActivityStack.getPreviousActivity(android.app.Activity):android.app.Activity");
    }
}
