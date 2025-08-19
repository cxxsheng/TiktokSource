package com.tt.miniapp.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.container.BaseContainerActivity;
import com.tt.miniapp.entity.AppJumpListManager;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapp.view.swipeback.SwipeBackActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class HostActivityManager {
    public static final LinkedList<WeakReference<Activity>> sHostProcessActivityWrList = new LinkedList<>();
    public static final HashMap<String, WeakReference<Activity>> sOpenSchemaRelayActivityWrMap = new HashMap<>();
    public static final String[] IGNORE_ACTIVITY_NAME_ARRAY = {"MoveHostFrontActivity", "OpenSchemaHostStackRelayActivity", "OpenSchemaRelayActivity"};

    public static synchronized Activity getHostTopActivity() {
        for (int size = sHostProcessActivityWrList.size() - 1; size >= 0; size--) {
            Activity targetIndexActivity = getTargetIndexActivity(size, false, true);
            if (targetIndexActivity != null) {
                return targetIndexActivity;
            }
        }
        BdpLogger.e("HostActivityManager", "getNullHostTopActivity");
        return null;
    }

    public static void removeOpenSchemaHostStackRelayActivity(String str) {
        sOpenSchemaRelayActivityWrMap.remove(str);
    }

    public static boolean isMiniAppActivity(Activity activity) {
        if (!(activity instanceof BaseContainerActivity) && !(activity instanceof SwipeBackActivity)) {
            return false;
        }
        return true;
    }

    public static void registerHostLifecycleListener(Application application) {
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.tt.miniapp.manager.HostActivityManager.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                if (HostActivityManager.isIgnoreActivity(activity)) {
                    return;
                }
                LinkedList<WeakReference<Activity>> linkedList = HostActivityManager.sHostProcessActivityWrList;
                if (linkedList.size() == 0) {
                    linkedList.add(new WeakReference<>(activity));
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                if (HostActivityManager.isIgnoreActivity(activity)) {
                    return;
                }
                try {
                    HostActivityManager.removeActivityInWrList(activity);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.man.HostActivityManager$1", "onActivityDestroyed", "java/lang/Exception", ProfileManager.VERSION);
                    DebugUtil.outputError("HostActivityManager", "onActivityDestroyed", e);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                if (HostActivityManager.isIgnoreActivity(activity)) {
                    return;
                }
                try {
                    HostActivityManager.removeActivityInWrList(activity);
                    HostActivityManager.sHostProcessActivityWrList.add(new WeakReference<>(activity));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.man.HostActivityManager$1", "oacsta7", "java/lang/Exception", ProfileManager.VERSION);
                    DebugUtil.outputError("HostActivityManager", "onActivityStarted", e);
                }
                AppJumpListManager.clearCurrentForegroundAppId();
            }
        });
    }

    public static void closeOpenSchemaHostStackRelayActivity(String str) {
        WeakReference<Activity> weakReference = sOpenSchemaRelayActivityWrMap.get(str);
        if (weakReference != null) {
            BdpLogger.i("HostActivityManager", "closeOpenSchemaHostStackRelayActivity appId:", str);
            Activity activity = weakReference.get();
            if (activity != null && !activity.isFinishing()) {
                activity.finish();
            }
        }
    }

    public static boolean isIgnoreActivity(Activity activity) {
        if (activity == null) {
            return true;
        }
        String name = activity.getClass().getName();
        if (ActivityUtil.isMiniProgramActivity(name) || TextUtils.isEmpty(name)) {
            return true;
        }
        for (String str : IGNORE_ACTIVITY_NAME_ARRAY) {
            if (name.endsWith(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        com.tt.miniapp.manager.HostActivityManager.sHostProcessActivityWrList.remove(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void removeActivityInWrList(android.app.Activity r4) {
        /*
            java.lang.Class<com.tt.miniapp.manager.HostActivityManager> r3 = com.tt.miniapp.manager.HostActivityManager.class
            monitor-enter(r3)
            java.util.LinkedList<java.lang.ref.WeakReference<android.app.Activity>> r0 = com.tt.miniapp.manager.HostActivityManager.sHostProcessActivityWrList     // Catch: java.lang.Throwable -> L1f
            int r2 = r0.size()     // Catch: java.lang.Throwable -> L1f
            r1 = 1
            int r2 = r2 - r1
        Lb:
            if (r2 < 0) goto L1d
            r0 = 0
            android.app.Activity r0 = getTargetIndexActivity(r2, r1, r0)     // Catch: java.lang.Throwable -> L1f
            if (r0 != r4) goto L1a
            java.util.LinkedList<java.lang.ref.WeakReference<android.app.Activity>> r0 = com.tt.miniapp.manager.HostActivityManager.sHostProcessActivityWrList     // Catch: java.lang.Throwable -> L1f
            r0.remove(r2)     // Catch: java.lang.Throwable -> L1f
            goto L1d
        L1a:
            int r2 = r2 + (-1)
            goto Lb
        L1d:
            monitor-exit(r3)
            return
        L1f:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.manager.HostActivityManager.removeActivityInWrList(android.app.Activity):void");
    }

    public static void tryMoveMiniAppActivityTaskToFront(String str) {
        BdpLogger.i("HostActivityManager", "tryMoveMiniAppActivityTaskToFront:", "targetAppId:", str);
        if (!TextUtils.isEmpty(str)) {
            ActivityUtil.moveMiniAppActivityToFront(getHostTopActivity(), str);
        }
    }

    public static void addOpenSchemaRelayHostStackActivity(String str, Activity activity) {
        BdpLogger.i("HostActivityManager", "addOpenSchemaRelayHostStackActivity appId:", str);
        closeOpenSchemaHostStackRelayActivity(str);
        sOpenSchemaRelayActivityWrMap.put(str, new WeakReference<>(activity));
    }

    public static synchronized Activity getHostTopActivityButMiniApp(Context context, boolean z) {
        for (int size = sHostProcessActivityWrList.size() - 1; size >= 0; size--) {
            Activity targetIndexActivity = getTargetIndexActivity(size, false, true);
            if ((!z || !isMiniAppActivity(targetIndexActivity)) && targetIndexActivity != null) {
                return targetIndexActivity;
            }
        }
        List<Activity> activitiesByReflect = ActivityUtil.getActivitiesByReflect();
        for (int size2 = activitiesByReflect.size() - 1; size2 >= 0; size2--) {
            Activity activity = activitiesByReflect.get(size2);
            if (activity != null && !activity.isFinishing() && (!z || (!isMiniAppActivity(activity) && !isIgnoreActivity(activity)))) {
                return activity;
            }
        }
        return null;
    }

    public static Activity getTargetIndexActivity(int i, boolean z, boolean z2) {
        WeakReference<Activity> weakReference;
        Activity activity;
        try {
            weakReference = sHostProcessActivityWrList.get(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.man.hos12", "gtarindac", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.logOrThrow("HostActivityManager", e);
            weakReference = null;
        }
        if (weakReference != null && (activity = weakReference.get()) != null) {
            if (z2 && activity.isFinishing()) {
                return null;
            }
            return activity;
        }
        if (z) {
            try {
                sHostProcessActivityWrList.remove(i);
                return null;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.man.hos12", "gtarindac", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.logOrThrow("HostActivityManager", e2);
            }
        }
        return null;
    }
}
