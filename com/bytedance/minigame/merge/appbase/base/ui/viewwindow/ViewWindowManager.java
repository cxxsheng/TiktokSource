package com.bytedance.minigame.merge.appbase.base.ui.viewwindow;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes48.dex */
public class ViewWindowManager {
    public static WeakHashMap<Activity, Integer> activityLifecycleStateMap;
    public static List<WeakReference<ViewWindowRoot>> viewWindowRootList;

    static {
        init(HostAppInfoUtil.getHostApplication());
        viewWindowRootList = Collections.synchronizedList(new ArrayList());
        activityLifecycleStateMap = new WeakHashMap<>();
    }

    public static void init(Application application) {
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowManager.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                ViewWindowManager.activityLifecycleStateMap.put(activity, 6);
                ViewWindowManager.dispatchActivityDestroy(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                ViewWindowManager.activityLifecycleStateMap.put(activity, 4);
                ViewWindowManager.dispatchActivityPause(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                ViewWindowManager.activityLifecycleStateMap.put(activity, 3);
                ViewWindowManager.dispatchActivityResume(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                ViewWindowManager.activityLifecycleStateMap.put(activity, 2);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                ViewWindowManager.activityLifecycleStateMap.put(activity, 5);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                ViewWindowManager.activityLifecycleStateMap.put(activity, 1);
            }
        });
    }

    public static int getActivityLifecycleState(Activity activity) {
        Integer num = activityLifecycleStateMap.get(activity);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static void registerViewWindowRoot(ViewWindowRoot viewWindowRoot) {
        if (viewWindowRoot != null) {
            viewWindowRootList.add(new WeakReference<>(viewWindowRoot));
            return;
        }
        throw new Error("ViewWindowRoot must be not null");
    }

    public static void dispatchActivityDestroy(Activity activity) {
        synchronized (viewWindowRootList) {
            Iterator<WeakReference<ViewWindowRoot>> it = viewWindowRootList.iterator();
            while (it.hasNext()) {
                WeakReference<ViewWindowRoot> next = it.next();
                if (next == null) {
                    it.remove();
                } else {
                    ViewWindowRoot viewWindowRoot = next.get();
                    if (viewWindowRoot == null) {
                        it.remove();
                    } else if (viewWindowRoot.getActivity() == activity) {
                        viewWindowRoot.dispatchOnActivityDestroy();
                        it.remove();
                    }
                }
            }
        }
    }

    public static void dispatchActivityPause(Activity activity) {
        synchronized (viewWindowRootList) {
            Iterator<WeakReference<ViewWindowRoot>> it = viewWindowRootList.iterator();
            while (it.hasNext()) {
                WeakReference<ViewWindowRoot> next = it.next();
                if (next == null) {
                    it.remove();
                } else {
                    ViewWindowRoot viewWindowRoot = next.get();
                    if (viewWindowRoot == null) {
                        it.remove();
                    } else if (viewWindowRoot.getActivity() == activity) {
                        viewWindowRoot.dispatchOnActivityPause();
                    }
                }
            }
        }
    }

    public static void dispatchActivityResume(Activity activity) {
        synchronized (viewWindowRootList) {
            Iterator<WeakReference<ViewWindowRoot>> it = viewWindowRootList.iterator();
            while (it.hasNext()) {
                WeakReference<ViewWindowRoot> next = it.next();
                if (next == null) {
                    it.remove();
                } else {
                    ViewWindowRoot viewWindowRoot = next.get();
                    if (viewWindowRoot == null) {
                        it.remove();
                    } else if (viewWindowRoot.getActivity() == activity) {
                        viewWindowRoot.dispatchOnActivityResume();
                    }
                }
            }
        }
    }

    public static void unregisterViewWindowRoot(ViewWindowRoot viewWindowRoot) {
        if (viewWindowRoot == null) {
            return;
        }
        synchronized (viewWindowRootList) {
            Iterator<WeakReference<ViewWindowRoot>> it = viewWindowRootList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference<ViewWindowRoot> next = it.next();
                if (next == null) {
                    it.remove();
                } else {
                    ViewWindowRoot viewWindowRoot2 = next.get();
                    if (viewWindowRoot2 == null) {
                        it.remove();
                    } else if (viewWindowRoot2 == viewWindowRoot) {
                        it.remove();
                        break;
                    }
                }
            }
        }
    }

    public static void dispatchActivityResult(Activity activity, int i, int i2, Intent intent) {
        synchronized (viewWindowRootList) {
            Iterator<WeakReference<ViewWindowRoot>> it = viewWindowRootList.iterator();
            while (it.hasNext()) {
                WeakReference<ViewWindowRoot> next = it.next();
                if (next == null) {
                    it.remove();
                } else {
                    ViewWindowRoot viewWindowRoot = next.get();
                    if (viewWindowRoot == null) {
                        it.remove();
                    } else if (viewWindowRoot.getActivity() == activity) {
                        viewWindowRoot.dispatchActivityResult(i, i2, intent);
                    }
                }
            }
        }
    }
}
