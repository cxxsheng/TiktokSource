package com.bytedance.apm.core;

import X.InterfaceC1287270jUg;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.IActivityLifeManager;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes21.dex */
public class ActivityLifeObserver implements Application.ActivityLifecycleCallbacks, IActivityLifeManager {
    public static final ActivityLifeObserver mInstance = new ActivityLifeObserver();
    public boolean mChangingConfigActivity;
    public String mCurActivityHash;
    public int mFrontActivityCount;
    public boolean mIsFrontV2;
    public WeakReference<Activity> mTopActivityRef;
    public ArrayList<IActivityLifeObserver> mObservers = new ArrayList<>(8);
    public ArrayList<InterfaceC1287270jUg> mLifecycleObservers = new ArrayList<>(8);
    public String mTopActivityClassName = null;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public static ActivityLifeObserver getInstance() {
        return mInstance;
    }

    public WeakReference<Activity> getTopActivityRef() {
        return this.mTopActivityRef;
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeManager
    public boolean isForeground() {
        return this.mIsFrontV2;
    }

    public boolean isV2Foreground() {
        return this.mIsFrontV2;
    }

    private Object[] collectObservers() {
        Object[] array;
        synchronized (this.mObservers) {
            if (this.mObservers.size() > 0) {
                array = this.mObservers.toArray();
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
        WeakReference<Activity> weakReference = this.mTopActivityRef;
        String str = "";
        if (weakReference == null) {
            return "";
        }
        Activity activity = weakReference.get();
        if (activity != null && (str = this.mTopActivityClassName) == null) {
            return activity.getClass().getName();
        }
        return str;
    }

    public static void init(Application application) {
        mInstance.initWithApp(application);
    }

    private void initWithApp(Application application) {
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this);
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeManager
    public void register(IActivityLifeObserver iActivityLifeObserver) {
        ArrayList<IActivityLifeObserver> arrayList = this.mObservers;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.mObservers.add(iActivityLifeObserver);
            }
        }
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeManager
    public void unregister(IActivityLifeObserver iActivityLifeObserver) {
        ArrayList<IActivityLifeObserver> arrayList = this.mObservers;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.mObservers.remove(iActivityLifeObserver);
            }
        }
    }

    private String getActivityHash(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.getClass().getName());
        sb.append(activity.hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        for (Object obj : collectObservers()) {
            ((IActivityLifeObserver) obj).onActivityPause(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity.isChangingConfigurations()) {
            this.mChangingConfigActivity = true;
            return;
        }
        int i = this.mFrontActivityCount - 1;
        this.mFrontActivityCount = i;
        if (i == 0) {
            this.mIsFrontV2 = false;
            notifyBackground(activity);
        }
    }

    public void register(InterfaceC1287270jUg interfaceC1287270jUg) {
        ArrayList<InterfaceC1287270jUg> arrayList = this.mLifecycleObservers;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.mLifecycleObservers.add(interfaceC1287270jUg);
            }
        }
    }

    public void unregister(InterfaceC1287270jUg interfaceC1287270jUg) {
        ArrayList<InterfaceC1287270jUg> arrayList = this.mLifecycleObservers;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.mLifecycleObservers.remove(interfaceC1287270jUg);
            }
        }
    }

    private void notifyBackground(Activity activity) {
        for (Object obj : collectObservers()) {
            ((IActivityLifeObserver) obj).onBackground(activity);
        }
        Iterator<InterfaceC1287270jUg> it = this.mLifecycleObservers.iterator();
        while (it.hasNext()) {
            it.next().onBackground();
        }
    }

    private void notifyFront(Activity activity) {
        for (Object obj : collectObservers()) {
            ((IActivityLifeObserver) obj).onFront(activity);
        }
        Iterator<InterfaceC1287270jUg> it = this.mLifecycleObservers.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (getActivityHash(activity).equals(this.mCurActivityHash)) {
            this.mCurActivityHash = null;
        }
        Iterator<InterfaceC1287270jUg> it = this.mLifecycleObservers.iterator();
        while (it.hasNext()) {
            it.next().onActivityDestroyed(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        for (Object obj : collectObservers()) {
            ((IActivityLifeObserver) obj).onActivityStarted(activity);
        }
        if (this.mChangingConfigActivity) {
            this.mChangingConfigActivity = false;
            return;
        }
        int i = this.mFrontActivityCount + 1;
        this.mFrontActivityCount = i;
        if (i == 1) {
            this.mIsFrontV2 = true;
            notifyFront(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.mTopActivityRef = new WeakReference<>(activity);
        this.mTopActivityClassName = null;
        Object[] objArrCollectObservers = collectObservers();
        for (Object obj : objArrCollectObservers) {
            ((IActivityLifeObserver) obj).onActivityResume(activity);
        }
        Iterator<InterfaceC1287270jUg> it = this.mLifecycleObservers.iterator();
        while (it.hasNext()) {
            it.next().onActivityResume(activity);
        }
        String activityHash = getActivityHash(activity);
        if (!activityHash.equals(this.mCurActivityHash)) {
            for (Object obj2 : objArrCollectObservers) {
                ((IActivityLifeObserver) obj2).onChange(activity, null);
            }
            this.mCurActivityHash = activityHash;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        for (Object obj : collectObservers()) {
            ((IActivityLifeObserver) obj).onActivityCreated(activity, bundle);
        }
        Iterator<InterfaceC1287270jUg> it = this.mLifecycleObservers.iterator();
        while (it.hasNext()) {
            it.next().onActivityCreated(activity);
        }
    }
}
