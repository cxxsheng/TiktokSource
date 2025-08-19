package com.bytedance.ugc.glue.app;

import X.C2268581Dk5;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ugc.glue.UGCViewUtils;
import com.bytedance.ugc.ugcwidget.UGCSafeList;
import com.bytedance.ugc.ugcwidget.UGCServiceManager;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class UGCLifecycleManager {
    public final HashMap<Activity, UGCSafeList<UGCLifecycle>> map;

    public static abstract class CallbacksStub implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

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
    }

    public static abstract class UGCForegroundListener {
        public abstract void onChanged(boolean z);
    }

    public static abstract class UGCLifecycle4ViewHolder extends UGCLifecycle implements View.OnAttachStateChangeListener {
        public Activity activity;
        public boolean hasRegister;
        public View view;

        public Activity getActivity() {
            if (this.activity == null) {
                this.activity = UGCViewUtils.getActivity(this.view);
            }
            return this.activity;
        }

        public void register() {
            if (this.hasRegister) {
                return;
            }
            this.hasRegister = true;
            UGCLifecycleManager.addLifecycle(getActivity(), this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            register();
        }

        public UGCLifecycle4ViewHolder(View view) {
            this.view = view;
            view.addOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            UGCLifecycleManager.removeLifecycle(this.activity, this);
            this.hasRegister = false;
        }
    }

    public UGCLifecycleManager() {
        this.map = new HashMap<>();
        throw null;
    }

    public static boolean isBackground() {
        UGCServiceManager.getService(C2268581Dk5.class).getClass();
        return false;
    }

    public static abstract class UGCLifecycle extends CallbacksStub {
        public static final UGCLifecycleManager singleton = new UGCLifecycleManager();

        @Override // com.bytedance.ugc.glue.app.UGCLifecycleManager.CallbacksStub, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            UGCLifecycleManager.removeLifecycle(activity, this);
        }
    }

    public static void addForegroundListener(UGCForegroundListener uGCForegroundListener) {
        UGCServiceManager.getService(C2268581Dk5.class).getClass();
    }

    public static void removeForegroundListener(UGCForegroundListener uGCForegroundListener) {
        UGCServiceManager.getService(C2268581Dk5.class).getClass();
    }

    public static void removeLifecycle(Activity activity, UGCLifecycle uGCLifecycle) {
        if (activity != null && uGCLifecycle != null) {
            UGCLifecycleManager uGCLifecycleManager = UGCLifecycle.singleton;
            UGCSafeList<UGCLifecycle> uGCSafeList = uGCLifecycleManager.map.get(activity);
            if (uGCSafeList != null) {
                uGCSafeList.remove(uGCLifecycle);
                if (uGCSafeList.size() == 0) {
                    uGCLifecycleManager.map.remove(activity);
                }
            }
        }
    }

    public static void addLifecycle(Activity activity, UGCLifecycle uGCLifecycle) {
        if (activity == null || uGCLifecycle == null || activity.isFinishing()) {
            return;
        }
        UGCLifecycleManager uGCLifecycleManager = UGCLifecycle.singleton;
        UGCSafeList<UGCLifecycle> uGCSafeList = uGCLifecycleManager.map.get(activity);
        if (uGCSafeList == null) {
            uGCSafeList = new UGCSafeList<>();
            uGCLifecycleManager.map.put(activity, uGCSafeList);
        }
        uGCSafeList.add(uGCLifecycle);
    }
}
