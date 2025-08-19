package com.tt.miniapp.permission;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAppJumpService;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes30.dex */
public class MIUIPermissionUtils {
    public static void resolveDefaultAll(Intent intent) {
        intent.setAction("android.intent.action.MAIN");
        intent.setClassName("com.android.settings", "com.android.settings.ManageApplications");
    }

    public static void startPermissionManager(Activity activity) {
        boolean z;
        if (activity == null) {
            return;
        }
        Intent intent = new Intent();
        String packageName = activity.getPackageName();
        if (DevicesUtil.isMiui()) {
            intent.setAction("miui.intent.action.APP_PERM_EDITOR");
            intent.putExtra("extra_pkgname", packageName);
            intent.putExtra("extra_package_uid", Process.myUid());
            z = true;
        } else {
            resolveDefaultDetail(intent, packageName);
            z = false;
        }
        ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).injectRouteOutParamIntent("16451330", "settings", intent);
        if (!safeStartActivity(intent, activity)) {
            if (z) {
                resolveDefaultDetail(intent, packageName);
                if (!safeStartActivity(intent, activity)) {
                    resolveDefaultAll(intent);
                    safeStartActivity(intent, activity);
                    return;
                }
                return;
            }
            resolveDefaultAll(intent);
            safeStartActivity(intent, activity);
        }
    }

    public static void resolveDefaultDetail(Intent intent, String str) {
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package://");
        sb.append(str);
        intent.setData(Uri.parse(StringBuilderCache.release(sb)));
        intent.putExtra("package", str);
        intent.setClassName("com.android.settings", "com.android.settings.applications.InstalledAppDetails");
    }

    public static boolean safeStartActivity(Intent intent, Activity activity) {
        try {
            ((BdpBpeaAppJumpService) BdpManager.getInst().getService(BdpBpeaAppJumpService.class)).startActivity(activity, intent, "bpea-miniapp_MIUIPermissionUtils_startActivity");
            return true;
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.per.miu3", "safstac", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            return false;
        }
    }
}
