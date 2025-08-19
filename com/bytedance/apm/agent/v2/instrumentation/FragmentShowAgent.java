package com.bytedance.apm.agent.v2.instrumentation;

import androidx.fragment.app.Fragment;

/* loaded from: classes23.dex */
public class FragmentShowAgent {
    public static void onHiddenChanged(Fragment fragment, boolean z) {
    }

    public static void onPause(Fragment fragment) {
        if (fragment.getUserVisibleHint()) {
            fragment.isHidden();
        }
    }

    public static void onResume(Fragment fragment) {
        if (fragment.getUserVisibleHint()) {
            fragment.isHidden();
        }
    }

    public static void setUserVisibleHint(Fragment fragment, boolean z) {
        if (fragment.isResumed()) {
            fragment.isHidden();
        }
    }
}
