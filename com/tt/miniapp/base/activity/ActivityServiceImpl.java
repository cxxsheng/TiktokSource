package com.tt.miniapp.base.activity;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.tt.miniapp.base.activity.ActivityServiceInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class ActivityServiceImpl extends ActivityServiceInterface {
    public final Application.ActivityLifecycleCallbacks mActivityLifecycleCallbacks;
    public final List<ActivityServiceInterface.ActivityLifecycleCallbacks> mActivityLifecycleCallbacksList;
    public boolean mRegisterLifecycleCallbacks;

    public List<ActivityServiceInterface.ActivityLifecycleCallbacks> getSortLifecycleCallbacks() {
        ArrayList arrayList;
        synchronized (this.mActivityLifecycleCallbacks) {
            int size = this.mActivityLifecycleCallbacksList.size();
            if (size > 0) {
                for (int i = size - 1; i >= 0; i--) {
                    ActivityServiceInterface.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.mActivityLifecycleCallbacksList.get(i);
                    if (activityLifecycleCallbacks.shouldUnregister()) {
                        this.mActivityLifecycleCallbacksList.remove(activityLifecycleCallbacks);
                    }
                }
            }
            arrayList = new ArrayList(this.mActivityLifecycleCallbacksList);
        }
        return arrayList;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        synchronized (this.mActivityLifecycleCallbacks) {
            this.mActivityLifecycleCallbacksList.clear();
        }
        ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().unregisterActivityLifecycleCallbacks(this.mActivityLifecycleCallbacks);
    }

    @Override // com.tt.miniapp.base.activity.ActivityServiceInterface
    public void unregisterActivityLifecycleCallbacks(ActivityServiceInterface.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        synchronized (this.mActivityLifecycleCallbacks) {
            this.mActivityLifecycleCallbacksList.remove(activityLifecycleCallbacks);
        }
    }

    public ActivityServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mActivityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.tt.miniapp.base.activity.ActivityServiceImpl.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                Iterator<ActivityServiceInterface.ActivityLifecycleCallbacks> it = ActivityServiceImpl.this.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityDestroyed(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Iterator<ActivityServiceInterface.ActivityLifecycleCallbacks> it = ActivityServiceImpl.this.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityPaused(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                Iterator<ActivityServiceInterface.ActivityLifecycleCallbacks> it = ActivityServiceImpl.this.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityResumed(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                Iterator<ActivityServiceInterface.ActivityLifecycleCallbacks> it = ActivityServiceImpl.this.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityStarted(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                Iterator<ActivityServiceInterface.ActivityLifecycleCallbacks> it = ActivityServiceImpl.this.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityStopped(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                Iterator<ActivityServiceInterface.ActivityLifecycleCallbacks> it = ActivityServiceImpl.this.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityCreated(activity, bundle);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                Iterator<ActivityServiceInterface.ActivityLifecycleCallbacks> it = ActivityServiceImpl.this.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivitySaveInstanceState(activity, bundle);
                }
            }
        };
        this.mActivityLifecycleCallbacksList = new ArrayList();
    }

    @Override // com.tt.miniapp.base.activity.ActivityServiceInterface
    public void registerActivityLifecycleCallbacks(ActivityServiceInterface.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        synchronized (this.mActivityLifecycleCallbacks) {
            if (!this.mRegisterLifecycleCallbacks) {
                ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().registerActivityLifecycleCallbacks(this.mActivityLifecycleCallbacks);
                this.mRegisterLifecycleCallbacks = true;
            }
            Object objUniquelyIdentify = activityLifecycleCallbacks.uniquelyIdentify();
            if (objUniquelyIdentify != null) {
                Iterator<ActivityServiceInterface.ActivityLifecycleCallbacks> it = this.mActivityLifecycleCallbacksList.iterator();
                while (it.hasNext()) {
                    if (objUniquelyIdentify.equals(it.next().uniquelyIdentify())) {
                        return;
                    }
                }
            }
            this.mActivityLifecycleCallbacksList.add(activityLifecycleCallbacks);
        }
    }
}
