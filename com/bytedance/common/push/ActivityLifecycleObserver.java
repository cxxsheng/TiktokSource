package com.bytedance.common.push;

import X.C0HBG;
import X.C0HBJ;
import X.C0HZA;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import com.bytedance.common.push.notification.BaseBannerActivity;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Observable;

/* loaded from: classes3.dex */
public class ActivityLifecycleObserver extends Observable implements Application.ActivityLifecycleCallbacks {
    public static final C0HBJ<ActivityLifecycleObserver> INST = new C0HBJ<ActivityLifecycleObserver>() { // from class: com.bytedance.common.push.ActivityLifecycleObserver.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // X.C0HBJ
        public ActivityLifecycleObserver create(Object... objArr) {
            return new ActivityLifecycleObserver();
        }
    };
    public static volatile boolean sIsBackGround = true;
    public long lastForeGroundTime;
    public Rect launchSourceBounds;
    public WeakReference<Activity> mActivityRef;
    public boolean mAppActive;
    public List<Long> mEnterBackgroundTimeStampList;
    public int mForegroundActivityNum;
    public final List<Application.ActivityLifecycleCallbacks> mListener;
    public final Runnable mRunnable;
    public final List<Runnable> runnableNeedExecuteAfterAppLaunch;
    public final WeakHandler sHandler;

    public List<Long> getEnterBackgroundTimeStampList() {
        return this.mEnterBackgroundTimeStampList;
    }

    public long getLastForeGroundTime() {
        return this.lastForeGroundTime;
    }

    public Rect getLaunchSourceBounds() {
        return this.launchSourceBounds;
    }

    public boolean isApplicationActive() {
        return this.mAppActive;
    }

    public boolean isBackGround() {
        return sIsBackGround;
    }

    public static ActivityLifecycleObserver getIns() {
        return INST.get(new Object[0]);
    }

    public Activity getTopActivity() {
        WeakReference<Activity> weakReference = this.mActivityRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private Object[] collectActivityLifecycleCallbacks() {
        Object[] array;
        synchronized (this.mListener) {
            if (this.mListener.size() > 0) {
                array = this.mListener.toArray();
            } else {
                array = null;
            }
        }
        return array;
    }

    public ActivityLifecycleObserver() {
        this.mRunnable = new Runnable() { // from class: com.bytedance.common.push.ActivityLifecycleObserver.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ActivityLifecycleObserver activityLifecycleObserver = ActivityLifecycleObserver.this;
                if (activityLifecycleObserver.mAppActive) {
                    activityLifecycleObserver.mAppActive = false;
                    C0HZA.LIZIZ("ActivityLifecycleObserver", "sAppAlive = false");
                }
            }
        };
        this.mEnterBackgroundTimeStampList = new ArrayList();
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: com.bytedance.common.push.ActivityLifecycleObserver.3
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "ActivityLifecycleObserver_<init>_sHandler");
        this.sHandler = weakHandler;
        this.mListener = new ArrayList();
        this.runnableNeedExecuteAfterAppLaunch = new ArrayList();
    }

    private void onEnterBackground() {
        C0HZA.LIZIZ("ActivityLifecycleObserver", "onEnterBackground");
        sIsBackGround = true;
        C0HBG.LIZ().LIZIZ();
        setChanged();
        notifyObservers(Boolean.valueOf(sIsBackGround));
        this.mEnterBackgroundTimeStampList.add(Long.valueOf(System.currentTimeMillis()));
    }

    private void onEnterForeground() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onEnterForeground]runnableNeedExecuteAfterAppLaunch size:");
        sb.append(this.runnableNeedExecuteAfterAppLaunch.size());
        C0HZA.LIZIZ("ActivityLifecycleObserver", StringBuilderCache.release(sb));
        sIsBackGround = false;
        this.lastForeGroundTime = System.currentTimeMillis();
        C0HBG.LIZ().LIZJ();
        setChanged();
        notifyObservers(Boolean.valueOf(sIsBackGround));
        if (this.runnableNeedExecuteAfterAppLaunch.size() > 0) {
            synchronized (this.runnableNeedExecuteAfterAppLaunch) {
                Iterator<Runnable> it = this.runnableNeedExecuteAfterAppLaunch.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                this.runnableNeedExecuteAfterAppLaunch.clear();
            }
        }
    }

    public void removeActivityLifeCycleListener(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        if (activityLifecycleCallbacks == null) {
            return;
        }
        synchronized (this.mListener) {
            this.mListener.remove(activityLifecycleCallbacks);
        }
    }

    public void addActivityLifeCycleListener(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        if (activityLifecycleCallbacks == null) {
            return;
        }
        synchronized (this.mListener) {
            if (this.mListener.contains(activityLifecycleCallbacks)) {
                return;
            }
            this.mListener.add(activityLifecycleCallbacks);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityDestroyed:");
        sb.append(activity.getClass().getName());
        C0HZA.LIZIZ("ActivityLifecycleObserver", StringBuilderCache.release(sb));
        Object[] objArrCollectActivityLifecycleCallbacks = collectActivityLifecycleCallbacks();
        if (objArrCollectActivityLifecycleCallbacks != null) {
            for (Object obj : objArrCollectActivityLifecycleCallbacks) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivityDestroyed(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (C0HZA.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityPaused:");
            sb.append(activity.getClass().getName());
            C0HZA.LIZIZ("ActivityLifecycleObserver", StringBuilderCache.release(sb));
        }
        Object[] objArrCollectActivityLifecycleCallbacks = collectActivityLifecycleCallbacks();
        if (objArrCollectActivityLifecycleCallbacks != null) {
            for (Object obj : objArrCollectActivityLifecycleCallbacks) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivityPaused(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResumed:");
        sb.append(activity.getClass().getName());
        C0HZA.LIZIZ("ActivityLifecycleObserver", StringBuilderCache.release(sb));
        this.mActivityRef = new WeakReference<>(activity);
        Object[] objArrCollectActivityLifecycleCallbacks = collectActivityLifecycleCallbacks();
        if (objArrCollectActivityLifecycleCallbacks != null) {
            for (Object obj : objArrCollectActivityLifecycleCallbacks) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivityResumed(activity);
            }
        }
    }

    public void runAfterUserLaunch(Runnable runnable) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[runAfterUserLaunch]lastForeGroundTime:");
        sb.append(this.lastForeGroundTime);
        C0HZA.LIZIZ("ActivityLifecycleObserver", StringBuilderCache.release(sb));
        if (this.lastForeGroundTime > 0) {
            runnable.run();
            return;
        }
        synchronized (this.runnableNeedExecuteAfterAppLaunch) {
            this.runnableNeedExecuteAfterAppLaunch.add(runnable);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityStopped:");
        sb.append(activity.getClass().getName());
        C0HZA.LIZIZ("ActivityLifecycleObserver", StringBuilderCache.release(sb));
        if (this.mAppActive) {
            this.sHandler.postDelayed(this.mRunnable, 30000L);
        }
        Object[] objArrCollectActivityLifecycleCallbacks = collectActivityLifecycleCallbacks();
        if (objArrCollectActivityLifecycleCallbacks != null) {
            for (Object obj : objArrCollectActivityLifecycleCallbacks) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivityStopped(activity);
            }
        }
        int i = this.mForegroundActivityNum - 1;
        this.mForegroundActivityNum = i;
        if (i <= 0) {
            onEnterBackground();
        }
        if (this.mForegroundActivityNum < 0) {
            this.mForegroundActivityNum = 0;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (C0HZA.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityStarted:");
            sb.append(activity.getClass().getName());
            C0HZA.LIZIZ("ActivityLifecycleObserver", StringBuilderCache.release(sb));
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            Rect sourceBounds = intent.getSourceBounds();
            if (C0HZA.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onActivityCreated]sourceBounds:");
                sb2.append(sourceBounds);
                C0HZA.LIZIZ("ActivityLifecycleObserver", StringBuilderCache.release(sb2));
            }
            if (sourceBounds != null) {
                this.launchSourceBounds = sourceBounds;
            }
        }
        Object[] objArrCollectActivityLifecycleCallbacks = collectActivityLifecycleCallbacks();
        if (objArrCollectActivityLifecycleCallbacks != null) {
            for (Object obj : objArrCollectActivityLifecycleCallbacks) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivityStarted(activity);
            }
        }
        if (activity instanceof BaseBannerActivity) {
            C0HZA.LIZIZ("ActivityLifecycleObserver", "on banner ActivityStarted,ignore");
            return;
        }
        if (this.mForegroundActivityNum < 0) {
            this.mForegroundActivityNum = 0;
        }
        if (this.mForegroundActivityNum == 0) {
            onEnterForeground();
        }
        this.mForegroundActivityNum++;
        if (!this.mAppActive) {
            this.mAppActive = true;
            C0HZA.LIZIZ("ActivityLifecycleObserver", "onResume sAppAlive = true");
        }
        QmiHandler.removeCallbacks2(this.sHandler, this.mRunnable);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Object[] objArrCollectActivityLifecycleCallbacks = collectActivityLifecycleCallbacks();
        if (objArrCollectActivityLifecycleCallbacks != null) {
            for (Object obj : objArrCollectActivityLifecycleCallbacks) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivityCreated(activity, bundle);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Object[] objArrCollectActivityLifecycleCallbacks = collectActivityLifecycleCallbacks();
        if (objArrCollectActivityLifecycleCallbacks != null) {
            for (Object obj : objArrCollectActivityLifecycleCallbacks) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivitySaveInstanceState(activity, bundle);
            }
        }
    }
}
