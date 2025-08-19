package com.ss.android.ugc.aweme.specact.activityButton.p035default;

import X.C1067860dmn;
import X.C21643319gK;
import com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DefaultActivityButtonResourceManager implements IActivityButtonResourceManager {
    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public C21643319gK getCurActivityButtonSettings(String activityTag, String activityType) {
        Intrinsics.checkNotNullParameter(activityTag, "activityTag");
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public C1067860dmn getShouldShowButtonData(String activityTag, String activityType) {
        Intrinsics.checkNotNullParameter(activityTag, "activityTag");
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public void onSettingsCallback(C21643319gK[] c21643319gKArr) {
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public boolean shouldShowActivityButton(String activityTag, String activityType) {
        Intrinsics.checkNotNullParameter(activityTag, "activityTag");
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public void storeClickedState(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
    }
}
