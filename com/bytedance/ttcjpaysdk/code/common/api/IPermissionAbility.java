package com.bytedance.ttcjpaysdk.code.common.api;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes35.dex */
public interface IPermissionAbility {

    public interface PermissionSettingsFinishCallback {
        void onFinish();
    }

    void openPermissionSettingsPage(Activity activity, Intent intent, PermissionSettingsFinishCallback permissionSettingsFinishCallback);

    void requestPermissions(Activity activity, String[] strArr, ResultCallback resultCallback);
}
