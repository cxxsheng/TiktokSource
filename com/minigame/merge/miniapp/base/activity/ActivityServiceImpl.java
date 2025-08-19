package com.minigame.merge.miniapp.base.activity;

import X.C1809300x4f;
import X.InterfaceC1809310x4g;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes30.dex */
public class ActivityServiceImpl extends ActivityServiceInterface {
    public boolean a;
    public final C1809300x4f b;
    public final List<InterfaceC1809310x4g> c;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        synchronized (this.b) {
            ((ArrayList) this.c).clear();
        }
        HostAppInfoUtil.getHostApplication().unregisterActivityLifecycleCallbacks(this.b);
    }

    public List<InterfaceC1809310x4g> getSortLifecycleCallbacks() {
        ArrayList arrayList;
        synchronized (this.b) {
            int size = ((ArrayList) this.c).size();
            if (size > 0) {
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    InterfaceC1809310x4g interfaceC1809310x4g = (InterfaceC1809310x4g) ((ArrayList) this.c).get(size);
                    if (interfaceC1809310x4g.shouldUnregister()) {
                        ((ArrayList) this.c).remove(interfaceC1809310x4g);
                    }
                }
            }
            arrayList = new ArrayList(this.c);
        }
        return arrayList;
    }

    @Override // com.minigame.merge.miniapp.base.activity.ActivityServiceInterface
    public void unregisterActivityLifecycleCallbacks(InterfaceC1809310x4g interfaceC1809310x4g) {
        synchronized (this.b) {
            ((ArrayList) this.c).remove(interfaceC1809310x4g);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0x4f] */
    public ActivityServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.b = new Application.ActivityLifecycleCallbacks() { // from class: X.0x4f
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Iterator<InterfaceC1809310x4g> it = this.a.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityDestroyed(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Iterator<InterfaceC1809310x4g> it = this.a.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityPaused(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Iterator<InterfaceC1809310x4g> it = this.a.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityResumed(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Iterator<InterfaceC1809310x4g> it = this.a.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityStarted(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Iterator<InterfaceC1809310x4g> it = this.a.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityStopped(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Iterator<InterfaceC1809310x4g> it = this.a.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivityCreated(activity, bundle);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                Iterator<InterfaceC1809310x4g> it = this.a.getSortLifecycleCallbacks().iterator();
                while (it.hasNext()) {
                    it.next().onActivitySaveInstanceState(activity, bundle);
                }
            }
        };
        this.c = new ArrayList();
    }

    @Override // com.minigame.merge.miniapp.base.activity.ActivityServiceInterface
    public void registerActivityLifecycleCallbacks(InterfaceC1809310x4g interfaceC1809310x4g) {
        synchronized (this.b) {
            if (!this.a) {
                HostAppInfoUtil.getHostApplication().registerActivityLifecycleCallbacks(this.b);
                this.a = true;
            }
            Object objUniquelyIdentify = interfaceC1809310x4g.uniquelyIdentify();
            if (objUniquelyIdentify != null) {
                Iterator it = ((ArrayList) this.c).iterator();
                while (it.hasNext()) {
                    if (objUniquelyIdentify.equals(((InterfaceC1809310x4g) it.next()).uniquelyIdentify())) {
                        return;
                    }
                }
            }
            ((ArrayList) this.c).add(interfaceC1809310x4g);
        }
    }
}
