package com.bytedance.common.jato.util;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes47.dex */
public class ActivityLifeManager implements Application.ActivityLifecycleCallbacks {
    public boolean changingConfigActivity;
    public int frontActivityCount;
    public volatile boolean isFront;
    public final ArrayList<IActivityLifecycleObserver> observers;
    public String topActivityClassName;
    public WeakReference<Activity> topActivityRef;

    public static final class SingletonHolder {
        public static final ActivityLifeManager instance = new ActivityLifeManager();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public static ActivityLifeManager getInstance() {
        return SingletonHolder.instance;
    }

    public boolean isForeground() {
        return this.isFront;
    }

    public ActivityLifeManager() {
        this.observers = new ArrayList<>();
        this.topActivityClassName = null;
    }

    private Object[] collectObservers() {
        Object[] array;
        synchronized (this.observers) {
            if (this.observers.size() > 0) {
                array = this.observers.toArray();
            } else {
                array = null;
            }
        }
        if (array == null) {
            return new Object[0];
        }
        return array;
    }

    public String getTopActivityClassName() {
        WeakReference<Activity> weakReference = this.topActivityRef;
        String str = "";
        if (weakReference == null) {
            return "";
        }
        Activity activity = weakReference.get();
        if (activity != null && (str = this.topActivityClassName) == null) {
            return activity.getClass().getCanonicalName();
        }
        return str;
    }

    public void init(Application application) {
        application.unregisterActivityLifecycleCallbacks(this);
        application.registerActivityLifecycleCallbacks(this);
    }

    public void register(IActivityLifecycleObserver iActivityLifecycleObserver) {
        if (iActivityLifecycleObserver == null) {
            return;
        }
        synchronized (this.observers) {
            this.observers.add(iActivityLifecycleObserver);
        }
    }

    public void unregister(IActivityLifecycleObserver iActivityLifecycleObserver) {
        if (iActivityLifecycleObserver == null) {
            return;
        }
        synchronized (this.observers) {
            this.observers.remove(iActivityLifecycleObserver);
        }
    }

    private void notifyBackground(Activity activity) {
        for (Object obj : collectObservers()) {
            ((IActivityLifecycleObserver) obj).onBackground(activity);
        }
    }

    private void notifyFront(Activity activity) {
        for (Object obj : collectObservers()) {
            ((IActivityLifecycleObserver) obj).onFront(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        for (Object obj : collectObservers()) {
            ((IActivityLifecycleObserver) obj).onActivityPause(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.topActivityRef = new WeakReference<>(activity);
        this.topActivityClassName = null;
        for (Object obj : collectObservers()) {
            ((IActivityLifecycleObserver) obj).onActivityResume(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity.isChangingConfigurations()) {
            this.changingConfigActivity = true;
            return;
        }
        int i = this.frontActivityCount - 1;
        this.frontActivityCount = i;
        if (i == 0) {
            this.isFront = false;
            notifyBackground(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        for (Object obj : collectObservers()) {
            ((IActivityLifecycleObserver) obj).onActivityStarted(activity);
        }
        if (this.changingConfigActivity) {
            this.changingConfigActivity = false;
            return;
        }
        int i = this.frontActivityCount + 1;
        this.frontActivityCount = i;
        if (i == 1) {
            this.isFront = true;
            notifyFront(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        for (Object obj : collectObservers()) {
            ((IActivityLifecycleObserver) obj).onActivityCreated(activity);
        }
    }
}
