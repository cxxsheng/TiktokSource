package com.tt.miniapp.manager;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.collection.WeakContainer;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class ActivityStackUtils {
    public static final ActivityStackUtils INSTANCE = new ActivityStackUtils();
    public static final LinkedList<Activity> sActivityStack = new LinkedList<>();
    public static final WeakContainer<Activity> sStartedActivities = new WeakContainer<>();

    public final LinkedList<Activity> getSActivityStack() {
        return sActivityStack;
    }

    public final WeakContainer<Activity> getSStartedActivities() {
        return sStartedActivities;
    }

    public final synchronized Activity getTopActivity() {
        LinkedList<Activity> linkedList = sActivityStack;
        if (linkedList.isEmpty()) {
            return null;
        }
        return linkedList.getLast();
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

    public final void init(Application app2) {
        Intrinsics.checkNotNullParameter(app2, "app");
        app2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.tt.miniapp.manager.ActivityStackUtils.init.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (Reflection.getOrCreateKotlinClass(ActivityStackUtils.class)) {
                    ActivityStackUtils.INSTANCE.getSActivityStack().remove(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (Reflection.getOrCreateKotlinClass(ActivityStackUtils.class)) {
                    ActivityStackUtils.INSTANCE.getSStartedActivities().add(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (Reflection.getOrCreateKotlinClass(ActivityStackUtils.class)) {
                    ActivityStackUtils.INSTANCE.getSStartedActivities().remove(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (Reflection.getOrCreateKotlinClass(ActivityStackUtils.class)) {
                    ActivityStackUtils activityStackUtils = ActivityStackUtils.INSTANCE;
                    activityStackUtils.getSActivityStack().remove(activity);
                    activityStackUtils.getSActivityStack().add(activity);
                }
            }
        });
    }
}
