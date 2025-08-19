package com.ss.android.ugc.aweme.application;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;

/* loaded from: classes21.dex */
public class PreinstallInstrumentation extends Instrumentation {
    public Instrumentation mOrigin;

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) {
        if (!str.equals("com.ss.android.ugc.aweme.splash.PolicyActivityMainProcess")) {
            str = "com.ss.android.ugc.aweme.splash.PermissionActivityMainProcess";
        }
        Instrumentation instrumentation = this.mOrigin;
        if (instrumentation != null) {
            return instrumentation.newActivity(classLoader, str, intent);
        }
        return super.newActivity(classLoader, str, intent);
    }
}
