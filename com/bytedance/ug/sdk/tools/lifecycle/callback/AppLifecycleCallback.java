package com.bytedance.ug.sdk.tools.lifecycle.callback;

import android.app.Activity;

/* loaded from: classes37.dex */
public interface AppLifecycleCallback extends AppStatusCallback {
    void onActivityDestroyed(Activity activity);

    void onEnterActivityBackground(Activity activity);

    void onEnterActivityForeground(Activity activity);
}
