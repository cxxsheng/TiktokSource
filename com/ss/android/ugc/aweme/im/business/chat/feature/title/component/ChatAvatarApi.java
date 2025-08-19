package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface ChatAvatarApi extends ExposeApi {
    boolean isOnlineDotShowing();

    void performClick();

    void updateActiveView(boolean z, SessionInfo sessionInfo);
}
