package com.ss.android.ugc.aweme.local_test.services.lifeservice;

import android.app.Activity;

/* loaded from: classes43.dex */
public interface INearbyLifeServiceOfflineDebugTools {
    void checkFloatingView(Activity activity);

    void detachFloatingView(Activity activity);

    void log(String str, Object obj);

    void release();
}
