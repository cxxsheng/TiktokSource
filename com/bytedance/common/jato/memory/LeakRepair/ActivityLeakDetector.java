package com.bytedance.common.jato.memory.LeakRepair;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.jato.memory.LeakRepair.debug.DebugReceiver;
import com.bytedance.common.jato.memory.LeakRepair.debug.LeakReporter;
import com.bytedance.common.jato.util.DeviceInfoUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public final class ActivityLeakDetector {
    public static ActivityLeakDetector sInstance;
    public DebugReceiver debugReceiver;
    public HashMap<String, Boolean> actWhiteList = new HashMap<>();
    public boolean sEnable = false;
    public long sMinCheckInterval = 30000;
    public long sMinLeakObjectDuration = 60000;
    public LeakReporter mLeakReporter = new LeakReporter();
    public List<RefWatcher> refWatchers = new CopyOnWriteArrayList();
    public long lastCheckTime = -1;

    public LeakReporter getReporter() {
        return this.mLeakReporter;
    }

    public boolean isEnable() {
        return this.sEnable;
    }

    public static synchronized ActivityLeakDetector getInstance() {
        if (sInstance == null) {
            sInstance = new ActivityLeakDetector();
        }
        return sInstance;
    }

    public void setIsDebug(boolean z) {
        LeakRepair2.IS_DEBUG = z;
    }

    public void addConfigActivityWithWhiteList(String str) {
        this.actWhiteList.put(str, Boolean.TRUE);
    }

    private void initMonitorActivities(Application application) {
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.common.jato.memory.LeakRepair.ActivityLeakDetector.1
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
            public void onActivityDestroyed(Activity activity) {
                String name = activity.getClass().getName();
                boolean zContainsKey = ActivityLeakDetector.this.actWhiteList.containsKey("ReclaimAll");
                if (ActivityLeakDetector.this.actWhiteList.get(name) != null || zContainsKey) {
                    ActivityLeakDetector.this.addDestroyedObjectToWatchList(activity);
                }
                DebugReceiver debugReceiver = ActivityLeakDetector.this.debugReceiver;
                if (debugReceiver != null) {
                    debugReceiver.getActivityStack().remove(Integer.valueOf(activity.hashCode()));
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                DebugReceiver debugReceiver = ActivityLeakDetector.this.debugReceiver;
                if (debugReceiver != null) {
                    debugReceiver.getActivityStack().put(Integer.valueOf(activity.hashCode()), activity);
                }
            }
        });
    }

    public void addDestroyedObjectToWatchList(Object obj) {
        RefWatcher refWatcher = new RefWatcher(obj);
        refWatcher.setLeakCondition(this.sMinLeakObjectDuration);
        this.refWatchers.add(refWatcher);
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.lastCheckTime;
        long j2 = jUptimeMillis - j;
        if (j != -1 && j2 <= this.sMinCheckInterval) {
            return;
        }
        this.lastCheckTime = SystemClock.uptimeMillis();
        LeakDetectStrategy.updateLeakedRefWatchers(this.refWatchers);
    }

    public void initLeakCheck(Application application) {
        try {
            String systemProperty = DeviceInfoUtils.getSystemProperty("debug.jato.activityleak");
            if (!TextUtils.isEmpty(systemProperty)) {
                LeakRepair2.IS_DEBUG = true;
                if ("enable_receiver".equals(systemProperty)) {
                    this.debugReceiver = new DebugReceiver(application);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.LeakRepair.ActivityLeakDetector", "initLeakCheck", "java/lang/Exception", ProfileManager.VERSION);
        }
        initMonitorActivities(application);
    }

    public void setConfig(long j, long j2, int i) {
        this.sMinCheckInterval = j;
        this.sMinLeakObjectDuration = j2;
        LeakDetectStrategy.getRepairer().setEnableConfigFlag(i);
    }
}
