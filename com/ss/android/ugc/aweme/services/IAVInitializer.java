package com.ss.android.ugc.aweme.services;

import android.app.Application;

/* loaded from: classes47.dex */
public interface IAVInitializer {
    void ensureInitialize(Application application);

    void initAvEnv(Application application);

    void initAvEnv(Application application, boolean z);

    void initialize(Application application);

    void initialize(Application application, boolean z);

    void preload(Application application);

    void preloadShortVideoConfig();
}
