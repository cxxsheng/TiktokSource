package com.huawei.hmf.tasks.a;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.huawei.hmf.tasks.ExecuteResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class g extends Fragment {
    public static final WeakHashMap<Activity, WeakReference<g>> b = new WeakHashMap<>();
    public final List<WeakReference<ExecuteResult<?>>> a = new ArrayList();

    public static g a(Activity activity) {
        WeakHashMap<Activity, WeakReference<g>> weakHashMap = b;
        WeakReference<g> weakReference = weakHashMap.get(activity);
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get();
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        try {
            g gVarA = (g) fragmentManager.findFragmentByTag("com.huawei.hmf.tasks.lifecycle_fragment_tag");
            if (gVarA == null) {
                try {
                    gVarA = a(fragmentManager);
                } catch (ClassCastException unused) {
                    return gVarA;
                }
            }
            weakHashMap.put(activity, new WeakReference<>(gVarA));
            return gVarA;
        } catch (ClassCastException unused2) {
            return null;
        }
    }

    public static g a(FragmentManager fragmentManager) {
        try {
            g gVar = new g();
            try {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentManager.beginTransaction(), gVar, "com.huawei.hmf.tasks.lifecycle_fragment_tag").commitAllowingStateLoss();
                return gVar;
            } catch (Exception unused) {
                return gVar;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public static void a(Activity activity, ExecuteResult executeResult) {
        g gVarA = a(activity);
        if (gVarA != null) {
            synchronized (gVarA.a) {
                gVarA.a.add(new WeakReference<>(executeResult));
            }
        }
    }

    public final void com_huawei_hmf_tasks_a_g_fork_by_sceneContext_onStop() {
        super.onStop();
        synchronized (this.a) {
            Iterator<WeakReference<ExecuteResult<?>>> it = this.a.iterator();
            while (it.hasNext()) {
                ExecuteResult<?> executeResult = it.next().get();
                if (executeResult != null) {
                    executeResult.cancel();
                }
            }
            this.a.clear();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        boolean zPush = SceneContextTracker.push(this, "onStop", "fragment");
        com_huawei_hmf_tasks_a_g_fork_by_sceneContext_onStop();
        SceneContextTracker.pop(zPush);
    }
}
