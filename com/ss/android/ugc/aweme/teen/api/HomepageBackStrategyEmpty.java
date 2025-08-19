package com.ss.android.ugc.aweme.teen.api;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HomepageBackStrategyEmpty implements IHomepageBackStrategy {
    @Override // com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy
    public boolean isEnableBackOptimize() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy
    public void handleAppEnterBackground(FragmentActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "mainActivity");
    }

    @Override // com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy
    public void handleAppEnterForeground(FragmentActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "mainActivity");
    }

    @Override // com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy
    public void handleBackEvent(FragmentActivity mainActivity, boolean z) {
        Intrinsics.checkNotNullParameter(mainActivity, "mainActivity");
    }
}
