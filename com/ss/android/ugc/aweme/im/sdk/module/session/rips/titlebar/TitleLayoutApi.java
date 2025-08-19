package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar;

import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes31.dex */
public interface TitleLayoutApi extends ExposeApi {
    boolean enableSwitch();

    void onStartPull();

    void onStopPull();

    boolean switchTitleLayoutVisible(boolean z);
}
