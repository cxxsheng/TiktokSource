package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;

/* loaded from: classes3.dex */
public class j {
    public static boolean a(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        try {
            new Intent().setComponent(componentName);
            context.getPackageManager().getActivityInfo(componentName, 128);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static ComponentName a(Context context, Intent intent) {
        String str;
        if (intent != null) {
            try {
                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                if (resolveInfoResolveActivity != null) {
                    if (TextUtils.isEmpty(resolveInfoResolveActivity.activityInfo.targetActivity)) {
                        str = resolveInfoResolveActivity.activityInfo.name;
                    } else {
                        str = resolveInfoResolveActivity.activityInfo.targetActivity;
                    }
                    return new ComponentName(resolveInfoResolveActivity.activityInfo.packageName, str);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
