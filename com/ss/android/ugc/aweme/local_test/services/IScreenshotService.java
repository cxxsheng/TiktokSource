package com.ss.android.ugc.aweme.local_test.services;

import android.app.Application;
import android.content.Context;

/* loaded from: classes.dex */
public interface IScreenshotService {
    void initScreenShotService(Application application);

    boolean isOpen();

    void release(Context context);

    void showScreenShotBall(Context context);
}
