package com.ss.android.ugc.aweme.app.application.callback;

import X.C709802j7;
import X.C812270Vmw;
import X.C812490VnI;
import X.InterfaceC812480VnH;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.analysis.AnalysisProvider;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import com.ss.android.ugc.aweme.base.component.EventActivityComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public class DefaultActivityLifecycleCallbacks implements LifecycleAutoRegisterCallback {
    public static final Map<String, Set<String>> CLASS_INTERFACE_CACHE = new ConcurrentHashMap();
    public InterfaceC812480VnH mOnlineTimer;
    public int startedActivityNum;

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ int getPriority() {
        return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ void onAppEnterBackGround(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterBackGround(this, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ void onAppEnterForeground(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterForeground(this, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public boolean isEnable() {
        return C709802j7.LIZIZ();
    }

    public DefaultActivityLifecycleCallbacks() {
        C812270Vmw c812270Vmw = C812270Vmw.LIZIZ;
        this.mOnlineTimer = C812270Vmw.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int i = this.startedActivityNum;
        this.startedActivityNum = i + 1;
        if (i == 0) {
            this.mOnlineTimer.resume();
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = this.startedActivityNum - 1;
        this.startedActivityNum = i;
        if (i == 0) {
            this.mOnlineTimer.pause();
        }
    }

    private void registerLifecycleObservers(FragmentActivity fragmentActivity) {
        fragmentActivity.getLifecycle().addObserver(new C812490VnI(fragmentActivity));
        fragmentActivity.getLifecycle().addObserver(new EventActivityComponent(fragmentActivity));
    }

    public static Set<String> getImplementedTypes(Class<?> cls, String str) {
        Set<String> set = CLASS_INTERFACE_CACHE.get(str);
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(str);
        for (Class<?> cls2 : cls.getInterfaces()) {
            hashSet.add(cls2.getName());
        }
        CLASS_INTERFACE_CACHE.put(str, hashSet);
        return hashSet;
    }

    public static boolean implementsInterface(Activity activity, ArrayList<String> arrayList) {
        if (activity != null && arrayList != null && !arrayList.isEmpty()) {
            try {
                Class<?> cls = activity.getClass();
                Set<String> implementedTypes = getImplementedTypes(cls, cls.getName());
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (next != null && implementedTypes.contains(next)) {
                        return true;
                    }
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.app24.cal1.DefaultActivityLifecycleCallbacks", "implementsInterface", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity instanceof AbsActivity) {
            registerLifecycleObservers((FragmentActivity) activity);
        } else if (activity instanceof FragmentActivity) {
            ArrayList<String> arrayList = ActivityInterfaceLifeWhiteList.LIZ;
            if (implementsInterface(activity, (ArrayList) ActivityInterfaceLifeWhiteList.LIZIZ.getValue())) {
                registerLifecycleObservers((FragmentActivity) activity);
            }
        }
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0VmI
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
                    super.onFragmentResumed(fragmentManager, fragment);
                }

                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
                    super.onFragmentStopped(fragmentManager, fragment);
                }

                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
                    super.onFragmentAttached(fragmentManager, fragment, context);
                    if (fragment instanceof AnalysisProvider) {
                        new WeakReference(fragment);
                    }
                }
            }, true);
        }
    }
}
