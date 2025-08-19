package com.ss.android.ugc.aweme.local_test.services.entertainment;

import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes28.dex */
public interface IEntertainmentDebugUIService {
    void appendAdInsertApiInfo(AdInsertDebugApiInfo adInsertDebugApiInfo);

    void handleResume(String str, Aweme aweme);

    void setCurrentAweme(String str, Aweme aweme);

    void tryShowWhenPageCreated(Activity activity);

    void updateMockInsertResult(String str);
}
