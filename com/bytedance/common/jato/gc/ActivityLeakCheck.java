package com.bytedance.common.jato.gc;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.common.jato.gc.LightLeakObject;

/* loaded from: classes49.dex */
public class ActivityLeakCheck implements Application.ActivityLifecycleCallbacks, LightLeakObject.LeakChecker {
    public final FragmentLeakCheck fragmentLeakCheck = createFragmentLeakCheck();
    public int sampleRate;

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

    @Override // com.bytedance.common.jato.gc.LightLeakObject.LeakChecker
    public int sampleRate() {
        return this.sampleRate;
    }

    public FragmentLeakCheck createFragmentLeakCheck() {
        return new FragmentLeakCheck();
    }

    public void setSampleRate(int i) {
        setSampleRate(i, i);
    }

    public static void init(Application application) {
        application.registerActivityLifecycleCallbacks(new ActivityLeakCheck());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        LightLeakObject.getInstance().addLeakObject(activity, null, this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.fragmentLeakCheck.register(activity);
    }

    public void setSampleRate(int i, int i2) {
        this.sampleRate = i;
        this.fragmentLeakCheck.setSampleRate(i2);
    }

    @Override // com.bytedance.common.jato.gc.LightLeakObject.LeakChecker
    public LightLeakObject.LeakResult isLeaked(Object obj, LightLeakObject.LeakInfo leakInfo) {
        if ((obj instanceof Activity) && ((Activity) obj).isDestroyed()) {
            return LightLeakObject.LeakResult.LEAK;
        }
        return LightLeakObject.LeakResult.REMOVE_CHECK;
    }
}
