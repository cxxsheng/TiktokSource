package com.ss.android.ugc.aweme.teen.api;

import X.C1305660jyL;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes22.dex */
public interface IHomepageBackStrategy {
    public static final C1305660jyL LIZ = C1305660jyL.LIZ;

    void handleAppEnterBackground(FragmentActivity fragmentActivity);

    void handleAppEnterForeground(FragmentActivity fragmentActivity);

    void handleBackEvent(FragmentActivity fragmentActivity, boolean z);

    boolean isEnableBackOptimize();
}
