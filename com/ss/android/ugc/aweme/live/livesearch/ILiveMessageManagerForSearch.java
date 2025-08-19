package com.ss.android.ugc.aweme.live.livesearch;

import android.content.Context;

/* loaded from: classes15.dex */
public interface ILiveMessageManagerForSearch {
    void addMessageListener(String str, ILiveMessageListenerForSearch iLiveMessageListenerForSearch);

    void init(long j, Context context, String str);

    void release();

    void removeMessageListener(String str, ILiveMessageListenerForSearch iLiveMessageListenerForSearch);

    void startMessage();

    void stopMessage(boolean z);
}
