package com.bytedance.bdp.appbase.base.ui.viewwindow;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.ui.viewwindow.ViewWindowManager;
import com.bytedance.bdp.appbase.base.ui.viewwindow.ViewWindowRoot;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ViewWindowManager {
    public static final List<WeakReference<ViewWindowRoot>> LIZ;
    public static final WeakHashMap<Activity, Integer> LIZIZ;

    static {
        ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0zMf
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                ViewWindowManager.LIZIZ.put(activity, 2);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                ViewWindowManager.LIZIZ.put(activity, 5);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                ViewWindowManager.LIZIZ.put(activity, 6);
                List<WeakReference<ViewWindowRoot>> list = ViewWindowManager.LIZ;
                synchronized (list) {
                    Iterator<WeakReference<ViewWindowRoot>> it = list.iterator();
                    while (it.hasNext()) {
                        WeakReference<ViewWindowRoot> next = it.next();
                        if (next == null) {
                            it.remove();
                        } else {
                            ViewWindowRoot viewWindowRoot = next.get();
                            if (viewWindowRoot == null) {
                                it.remove();
                            } else if (viewWindowRoot.LIZ == activity) {
                                throw null;
                            }
                        }
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                AbstractC10751042g abstractC10751042g;
                ViewWindowManager.LIZIZ.put(activity, 4);
                List<WeakReference<ViewWindowRoot>> list = ViewWindowManager.LIZ;
                synchronized (list) {
                    Iterator<WeakReference<ViewWindowRoot>> it = list.iterator();
                    while (it.hasNext()) {
                        WeakReference<ViewWindowRoot> next = it.next();
                        if (next == null) {
                            it.remove();
                        } else {
                            ViewWindowRoot viewWindowRoot = next.get();
                            if (viewWindowRoot == null) {
                                it.remove();
                            } else if (viewWindowRoot.LIZ == activity && (abstractC10751042g = (AbstractC10751042g) CollectionsKt___CollectionsKt.lastOrNull((List) null)) != null && abstractC10751042g.b) {
                                abstractC10751042g.b = false;
                            }
                        }
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                AbstractC10751042g abstractC10751042g;
                ViewWindowManager.LIZIZ.put(activity, 3);
                List<WeakReference<ViewWindowRoot>> list = ViewWindowManager.LIZ;
                synchronized (list) {
                    Iterator<WeakReference<ViewWindowRoot>> it = list.iterator();
                    while (it.hasNext()) {
                        WeakReference<ViewWindowRoot> next = it.next();
                        if (next == null) {
                            it.remove();
                        } else {
                            ViewWindowRoot viewWindowRoot = next.get();
                            if (viewWindowRoot == null) {
                                it.remove();
                            } else if (viewWindowRoot.LIZ == activity && (abstractC10751042g = (AbstractC10751042g) CollectionsKt___CollectionsKt.lastOrNull((List) null)) != null && !abstractC10751042g.b) {
                                abstractC10751042g.b = true;
                            }
                        }
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                ViewWindowManager.LIZIZ.put(activity, 1);
            }
        });
        LIZ = Collections.synchronizedList(new ArrayList());
        LIZIZ = new WeakHashMap<>();
    }

    public static void dispatchActivityResult(Activity activity, int i, int i2, Intent data) {
        List<WeakReference<ViewWindowRoot>> list = LIZ;
        synchronized (list) {
            Iterator<WeakReference<ViewWindowRoot>> it = list.iterator();
            while (it.hasNext()) {
                WeakReference<ViewWindowRoot> next = it.next();
                if (next == null) {
                    it.remove();
                } else {
                    ViewWindowRoot viewWindowRoot = next.get();
                    if (viewWindowRoot == null) {
                        it.remove();
                    } else if (viewWindowRoot.LIZ == activity) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        throw null;
                    }
                }
            }
        }
    }
}
