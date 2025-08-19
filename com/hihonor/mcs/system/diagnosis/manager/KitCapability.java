package com.hihonor.mcs.system.diagnosis.manager;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

/* loaded from: classes36.dex */
public class KitCapability {
    public static boolean supportDiagKit(Context context) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.hihonor.hiview", "com.hihonor.mcs.system.diagnosis.service.DiagKitService"));
        return packageManager.queryIntentServices(intent, 0).size() != 0;
    }
}
