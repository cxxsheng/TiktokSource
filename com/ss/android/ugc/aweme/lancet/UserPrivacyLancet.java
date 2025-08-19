package com.ss.android.ugc.aweme.lancet;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.hardware.Sensor;
import android.net.wifi.WifiInfo;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lancet.privacy.DeviceIdCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.ArrayList;
import java.util.List;
import me.ele.lancet.base.Origin;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class UserPrivacyLancet {
    public static boolean enableToolsBusinessEnable() {
        IExternalService.Companion companion = IExternalService.Companion;
        if (companion.getOrNull() != null && companion.getOrNull().infoService().lancetService().enableLancet()) {
            return true;
        }
        return false;
    }

    public WifiInfo getConnectionInfo() {
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            return (WifiInfo) Origin.call();
        }
        Ensure.ensureNotReachHere("Helios_Skip_Err_getConnectionInfo");
        return null;
    }

    public String getDeviceId() {
        if (DeviceIdCache.getCacheDeviceId() == null) {
            DeviceIdCache.setDeviceId((String) Origin.call());
            ComplianceServiceProvider.businessService().increaseCallImeiCount();
        }
        return DeviceIdCache.getCacheDeviceId();
    }

    public String getImei() {
        if (DeviceIdCache.getImei() == null) {
            DeviceIdCache.setImei((String) Origin.call());
            ComplianceServiceProvider.businessService().increaseCallImeiCount();
        }
        return DeviceIdCache.getImei();
    }

    public Sensor getDefaultSensor(int i) {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            Ensure.ensureNotReachHere("Helios_Skip_Err_getDefaultSensor");
            return null;
        }
        return (Sensor) Origin.call();
    }

    public List<PackageInfo> getInstalledApplications(int i) {
        if (ComplianceServiceProvider.businessService().appListPermissionManager().LIZJ() != 0) {
            return null;
        }
        return (List) Origin.call();
    }

    public List<PackageInfo> getInstalledPackages(int i) {
        if (ComplianceServiceProvider.businessService().appListPermissionManager().LIZJ() != 0) {
            return null;
        }
        return (List) Origin.call();
    }

    public String[] getPackagesForUid(int i) {
        if (ComplianceServiceProvider.businessService().appListPermissionManager().LIZJ() != 0) {
            return null;
        }
        return (String[]) Origin.call();
    }

    public List<Sensor> getSensorList(int i) {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            Ensure.ensureNotReachHere("Helios_Skip_Err_getSensorList");
            return new ArrayList();
        }
        return (List) Origin.call();
    }

    public static void getPrivacyApiInfo(String str) {
        try {
            if (enableToolsBusinessEnable()) {
                IExternalService.Companion.getOrDefault().infoService().lancetService().systemApiPrivacyLancetTrace(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.use51", "gpri4apii", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public String getImei(int i) {
        if (DeviceIdCache.getImeiForSlot(i) == null) {
            DeviceIdCache.setImei(i, (String) Origin.call());
            ComplianceServiceProvider.businessService().increaseCallImeiCount();
        }
        return DeviceIdCache.getImeiForSlot(i);
    }

    public Intent getLaunchIntentForPackage(String str) {
        if (Build.VERSION.SDK_INT == 23) {
            String str2 = Build.BRAND;
            if ((str2.toLowerCase().equals("huawei") || str2.toLowerCase().equals("honor")) && (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode())) {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.splash.SplashActivity"));
                return intent;
            }
        }
        return (Intent) Origin.call();
    }

    public static JSONArray getRecentAppList(Context context, JSONObject jSONObject) {
        return new JSONArray();
    }

    public static String getString(ContentResolver contentResolver, String str) {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && str.equals("android_id")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("android.provider.Settings$Secure#getString@");
            sb.append(str);
            getPrivacyApiInfo(StringBuilderCache.release(sb));
            return "";
        }
        return (String) Origin.call();
    }
}
