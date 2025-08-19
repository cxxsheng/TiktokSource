package com.ss.android.ugc.aweme.local_test.services;

import android.content.Context;
import com.ss.android.ugc.aweme.local_test.model.MLChannelDebugParams;

/* loaded from: classes6.dex */
public interface IMLChannelDebugService {
    String getBigCardMockAwemeString();

    String getSmallCardMockAwemeString();

    boolean isMissCache();

    boolean isMissFilter();

    boolean isMockAweme();

    void openDebugActivity(Context context, MLChannelDebugParams mLChannelDebugParams);

    boolean showBitrateInfo();
}
