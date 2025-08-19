package com.bytedance.minigame.stark.container;

import X.C472370IXo;
import X.C481240InH;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageInfo;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes30.dex */
public class UCPermissionManager {
    public static String[] unityPermissions = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.INTERNET", "android.permission.CHANGE_WIFI_MULTICAST_STATE", "android.permission.VIBRATE", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.RECORD_AUDIO", "android.permission.MODIFY_AUDIO_SETTINGS", "android.permission.BLUETOOTH"};

    public static void notifyPermissionsChange(Activity activity, String[] strArr, int[] iArr) {
    }

    public static String[] getPackagePermissions(Context context, String str) {
        PackageInfo packageInfoLIZ = C481240InH.LIZ(str);
        if (packageInfoLIZ == null) {
            BdpLogger.e("UCPermissionManager", "RequestPermissionsIfNeeded failed, PackageInfo is null");
            return null;
        }
        return packageInfoLIZ.requestedPermissions;
    }

    public static void ValidatePermissionsWhenDebugging(Context context, String str, String str2) {
        int length;
        int length2;
        if (((Boolean) C472370IXo.LIZ("isDebugBuild", Boolean.FALSE)).booleanValue()) {
            String[] packagePermissions = getPackagePermissions(context, str);
            String[] packagePermissions2 = getPackagePermissions(context, str2);
            if (packagePermissions == null) {
                length = 0;
            } else {
                length = packagePermissions.length;
            }
            HashMap map = new HashMap(length);
            for (int i = 0; i < length; i++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hostPermission:");
                sb.append(packagePermissions[i]);
                BdpLogger.d("UCPermissionManager", StringBuilderCache.release(sb));
                map.put(packagePermissions[i], Boolean.TRUE);
            }
            if (packagePermissions2 == null) {
                length2 = 0;
            } else {
                length2 = packagePermissions2.length;
            }
            StringBuilder sb2 = new StringBuilder("Remove those:");
            boolean z = false;
            for (int i2 = 0; i2 < length2; i2++) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("pluginPermission:");
                sb3.append(packagePermissions2[i2]);
                BdpLogger.d("UCPermissionManager", StringBuilderCache.release(sb3));
                if (!map.containsKey(packagePermissions2[i2])) {
                    sb2.append(packagePermissions2[i2]);
                    sb2.append('\n');
                    z = true;
                }
            }
            if (z) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(context).setTitle("Permission not allowed:\n").setMessage(sb2.toString()).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.bytedance.minigame.stark.container.UCPermissionManager.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                    }
                }).setNegativeButton(R.string.no, (DialogInterface.OnClickListener) null));
            }
        }
    }

    public static void requestPermissionsIfNeeded(Activity activity, String str, String str2) {
        if (activity == null) {
            BdpLogger.e("UCPermissionManager", "RequestPermissionsIfNeeded failed, activity is null ");
            return;
        }
        ValidatePermissionsWhenDebugging(activity, str, str2);
        String[] packagePermissions = getPackagePermissions(activity, str2);
        if (packagePermissions == null) {
            BdpLogger.e("UCPermissionManager", "RequestPermissionsIfNeeded failed, permissions is null");
            return;
        }
        IPrivacyPermission permissionDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate();
        if (permissionDelegate.hasPermissions(activity, packagePermissions)) {
            BdpLogger.e("UCPermissionManager", "RequestPermissionsIfNeeded success, permission already granted");
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < packagePermissions.length; i++) {
            int i2 = 0;
            while (true) {
                String[] strArr = unityPermissions;
                if (i2 < strArr.length) {
                    if (!strArr[i2].equals(packagePermissions[i])) {
                        i2++;
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("RequestPermissionsIfNeeded plugin permission: ");
                    sb.append(packagePermissions[i]);
                    BdpLogger.e("UCPermissionManager", StringBuilderCache.release(sb));
                    linkedHashSet.add(packagePermissions[i]);
                    break;
                }
            }
        }
        if (linkedHashSet.size() <= 0) {
            return;
        }
        permissionDelegate.requestPermissions(activity, PrivacyTokenUtil.INSTANCE.getPermitToken(null), linkedHashSet, new AbsPermitListener() { // from class: com.bytedance.minigame.stark.container.UCPermissionManager.2
            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onGranted() {
                try {
                    BdpLogger.e("UCPermissionManager", "RequestPermissionsIfNeeded granted");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.UCPermissionManager$2", "onGranted", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onDenied(List<PermitResult> list) {
                BdpLogger.e("UCPermissionManager", "RequestPermissionsIfNeeded denied");
            }
        });
    }
}
