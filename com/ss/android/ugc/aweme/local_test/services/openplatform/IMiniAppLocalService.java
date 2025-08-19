package com.ss.android.ugc.aweme.local_test.services.openplatform;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes43.dex */
public interface IMiniAppLocalService {
    void handleBulletCardTagClick(ViewGroup viewGroup, View view);

    void initHbridDevToolInSubProcess();

    boolean isHbridDevToolEnable();

    void setHybridDevToolEnable(boolean z);
}
