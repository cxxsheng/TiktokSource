package com.ss.android.ugc.aweme.specact.activityButton;

import X.C1067860dmn;
import X.C21643319gK;

/* loaded from: classes40.dex */
public interface IActivityButtonResourceManager {
    C21643319gK getCurActivityButtonSettings(String str, String str2);

    C1067860dmn getShouldShowButtonData(String str, String str2);

    void onSettingsCallback(C21643319gK[] c21643319gKArr);

    boolean shouldShowActivityButton(String str, String str2);

    void storeClickedState(String str);
}
