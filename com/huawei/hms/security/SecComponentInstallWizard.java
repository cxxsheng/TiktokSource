package com.huawei.hms.security;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes49.dex */
public class SecComponentInstallWizard {

    public interface SecComponentInstallWizardListener {
        void onFailed(int i, Intent intent);

        void onSuccess();
    }

    public static void install(Context context) {
    }
}
