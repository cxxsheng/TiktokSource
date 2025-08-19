package com.bytedance.ug.sdk.tools.lifecycle.callback;

import android.app.Activity;

/* loaded from: classes37.dex */
public interface AppStatusCallback {
    void onEnterBackground(Activity activity);

    void onEnterForeground(Activity activity);
}
