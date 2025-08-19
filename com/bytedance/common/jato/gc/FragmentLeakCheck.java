package com.bytedance.common.jato.gc;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bytedance.common.jato.gc.LightLeakObject;

/* loaded from: classes49.dex */
public class FragmentLeakCheck extends FragmentManager.FragmentLifecycleCallbacks implements LightLeakObject.LeakChecker {
    public int sampleRate;

    @Override // com.bytedance.common.jato.gc.LightLeakObject.LeakChecker
    public int sampleRate() {
        return this.sampleRate;
    }

    public void setSampleRate(int i) {
        this.sampleRate = i;
    }

    public void register(Activity activity) {
        if (activity instanceof AppCompatActivity) {
            ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(this, true);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        LightLeakObject.getInstance().addLeakObject(fragment, null, this);
    }

    @Override // com.bytedance.common.jato.gc.LightLeakObject.LeakChecker
    public LightLeakObject.LeakResult isLeaked(Object obj, LightLeakObject.LeakInfo leakInfo) {
        if ((obj instanceof Fragment) && ((Fragment) obj).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.DESTROYED)) {
            return LightLeakObject.LeakResult.LEAK;
        }
        return LightLeakObject.LeakResult.REMOVE_CHECK;
    }
}
