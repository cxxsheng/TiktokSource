package com.ss.android.ugc.aweme.forward.service;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes28.dex */
public interface IForwardPlayContinueService {
    boolean isContinuePlayEnable(Aweme aweme, Aweme aweme2);

    void removePlayRecord(Aweme aweme);

    void removeRecord(String str);

    void tryPreloadIfNotCached(String str);

    void trySaveRecord(String str, long j);
}
