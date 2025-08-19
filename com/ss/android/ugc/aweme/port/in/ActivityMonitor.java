package com.ss.android.ugc.aweme.port.in;

import X.C2269271DlC;
import X.InterfaceC2269251DlA;
import X.InterfaceC2269261DlB;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.port.in.ActivityMonitor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes46.dex */
public final class ActivityMonitor {
    public final Set<Activity> LIZ = Collections.newSetFromMap(new WeakHashMap());
    public final List<InterfaceC2269261DlB> LIZIZ = new ArrayList();
    public final List<InterfaceC2269251DlA> LIZJ = new ArrayList();
    public int LIZLLL = 0;

    public final void LIZ(Class<?> cls) {
        for (Activity activity : this.LIZ) {
            if (cls.isInstance(activity)) {
                activity.finish();
            }
        }
    }

    public final void LIZJ(C2269271DlC c2269271DlC) {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC2269251DlA) it.next()).LIZ();
        }
    }

    public ActivityMonitor(Application application) {
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.1Dl9
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                this.a.LIZJ(new C2269271DlC());
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                ActivityMonitor activityMonitor = this.a;
                activityMonitor.getClass();
                activityMonitor.LIZJ(new C2269271DlC());
                this.a.LIZ.remove(activity);
                this.a.getClass();
                if (ActivityMonitor.LIZIZ(activity)) {
                    this.a.getClass();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                ActivityMonitor activityMonitor = this.a;
                int i = activityMonitor.LIZLLL + 1;
                activityMonitor.LIZLLL = i;
                if (i == 1) {
                    Iterator it = ((ArrayList) activityMonitor.LIZIZ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC2269261DlB) it.next()).LIZ();
                    }
                }
                this.a.LIZJ(new C2269271DlC());
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                ActivityMonitor activityMonitor = this.a;
                int i = activityMonitor.LIZLLL - 1;
                activityMonitor.LIZLLL = i;
                if (i == 0) {
                    Iterator it = ((ArrayList) activityMonitor.LIZIZ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC2269261DlB) it.next()).LIZ();
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                ActivityMonitor activityMonitor = this.a;
                activityMonitor.getClass();
                activityMonitor.LIZJ(new C2269271DlC());
                this.a.LIZ.add(activity);
                this.a.getClass();
                if (ActivityMonitor.LIZIZ(activity)) {
                    this.a.getClass();
                }
            }
        });
    }

    public static boolean LIZIZ(Activity activity) {
        if (!TextUtils.equals(activity.getClass().getSimpleName(), "LiveBgBroadcastActivity") && !TextUtils.equals(activity.getClass().getSimpleName(), "LiveBroadcastActivity") && !TextUtils.equals(activity.getClass().getSimpleName(), "TransparentLiveBroadcastActivity")) {
            return false;
        }
        return true;
    }
}
