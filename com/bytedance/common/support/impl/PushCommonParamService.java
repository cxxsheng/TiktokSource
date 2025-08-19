package com.bytedance.common.support.impl;

import X.C0HI4;
import X.C0HZA;
import X.C441120HBj;
import X.C448000Hal;
import X.InterfaceC448890HcC;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.service.IPushCommonParamService;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TimeZone;

/* loaded from: classes3.dex */
public class PushCommonParamService implements IPushCommonParamService {
    @Override // com.bytedance.common.support.service.IPushCommonParamService
    public Map<String, String> getHttpCommonParams() {
        return getHttpCommonParams(null);
    }

    private String getCountry() {
        String country = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().locale.getCountry();
        if (!TextUtils.isEmpty(country)) {
            return country.toUpperCase();
        }
        return "";
    }

    @Override // com.bytedance.common.support.service.IPushCommonParamService
    public Map<String, String> getHttpCommonParams(Map<String, String> map) {
        String string;
        String str;
        HashMap map2 = new HashMap();
        C441120HBj.LIZIZ().LIZJ(map2);
        HashMap map3 = new HashMap();
        if (map != null) {
            map3.putAll(map);
        }
        map3.put("push_sdk_version", String.valueOf(30917));
        map3.put("push_sdk_version_name", "3.9.17-rc.0-bugfix");
        String str2 = (String) map2.get("install_id");
        if (!StringUtils.isEmpty(str2)) {
            map3.put("iid", str2);
        }
        String str3 = (String) map2.get("device_id");
        if (!StringUtils.isEmpty(str3)) {
            map3.put("device_id", str3);
        }
        String str4 = (String) map2.get(MiPushMessage.KEY_ALIAS);
        if (!TextUtils.isEmpty(str4)) {
            map3.put(MiPushMessage.KEY_ALIAS, str4);
        }
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        String networkAccessType = NetworkUtils.getNetworkAccessType(pushCommonConfiguration.mApplication);
        if (!StringUtils.isEmpty(networkAccessType)) {
            map3.put("ac", networkAccessType);
        }
        String str5 = pushCommonConfiguration.mChannel;
        if (str5 != null) {
            map3.put("channel", str5);
        }
        map3.put("aid", String.valueOf(pushCommonConfiguration.mAid));
        String str6 = pushCommonConfiguration.mAppName;
        if (str6 != null) {
            map3.put("app_name", str6);
        }
        map3.put("version_code", String.valueOf(pushCommonConfiguration.mVersionCode));
        map3.put("version_name", pushCommonConfiguration.mVersionName);
        map3.put("update_version_code", String.valueOf(pushCommonConfiguration.mUpdateVersionCode));
        map3.put("device_type", Build.MODEL);
        map3.put("device_brand", Build.BRAND);
        map3.put("device_manufacturer", Build.MANUFACTURER);
        map3.put("language", Locale.getDefault().getLanguage());
        map3.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        int iHashCode = 0;
        try {
            String strSubstring = Build.VERSION.RELEASE;
            if (strSubstring != null && strSubstring.length() > 10) {
                strSubstring = strSubstring.substring(0, 10);
            }
            map3.put("os_version", strSubstring);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.sup.im.PushCommonParamService", "getHttpCommonParams", "java/lang/Exception", ProfileManager.VERSION);
        }
        int dpi = UIUtils.getDpi(pushCommonConfiguration.mApplication);
        if (dpi > 0) {
            map3.put("dpi", String.valueOf(dpi));
        }
        map3.put("rom", ToolUtils.LJIILL());
        map3.put("os", "android");
        map3.put("package", pushCommonConfiguration.mApplication.getPackageName());
        Application application = pushCommonConfiguration.mApplication;
        synchronized (ToolUtils.LJ) {
            try {
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "push_multi_process_config", 4);
                string = sharedPreferences.getString("depths_device_id", "");
                C0HZA.LIZIZ("ToolUtils", "[getPushFakeDeviceId]cache id:" + string);
                if (TextUtils.isEmpty(string)) {
                    DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
                    int i = displayMetrics.widthPixels;
                    int i2 = displayMetrics.heightPixels;
                    StringBuilder sb = new StringBuilder();
                    sb.append(Build.BOARD);
                    sb.append(Build.HARDWARE);
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (strArr.length > 0) {
                        iHashCode = strArr.hashCode();
                    }
                    sb.append(iHashCode);
                    sb.append(Build.BRAND);
                    sb.append(System.currentTimeMillis());
                    sb.append(new Random().nextInt(9999));
                    sb.append(i);
                    sb.append(i2);
                    string = ToolUtils.LJJJ(sb.toString());
                    C0HZA.LIZIZ("ToolUtils", "[getPushFakeDeviceId]depths device id:" + string);
                    sharedPreferences.edit().putString("depths_device_id", string).apply();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "getPushFakeDeviceId", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF("ToolUtils", "[getPushFakeDeviceId]exception ", th);
                string = "";
            }
        }
        map3.put("push_device_id", string);
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        if (timeZone != null) {
            map3.put("tz_offset", String.valueOf(timeZone.getOffset(ToolUtils.LJFF()) / 1000));
            map3.put("tz_name", timeZone.getID());
        }
        String language = Locale.getDefault().getLanguage();
        if (!StringUtils.isEmpty(language)) {
            map3.put("language", language);
        }
        String country = Locale.getDefault().getCountry();
        if (!StringUtils.isEmpty(country)) {
            map3.put("region", country.toLowerCase());
        }
        try {
            map3.put("country", getCountry());
            InterfaceC448890HcC interfaceC448890HcC = pushCommonConfiguration.mExtraParams;
            if (interfaceC448890HcC != null) {
                map3.putAll(((C448000Hal) interfaceC448890HcC).LIZ());
            }
            map3.put("rom_version", C0HI4.LIZJ);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.sup.im.PushCommonParamService", "getHttpCommonParams", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (C0HI4.LJIIIIZZ()) {
            str = "harmony";
        } else {
            str = "android";
        }
        map3.put("os_detail_type", str);
        String strLIZ = C0HI4.LIZ();
        if (!TextUtils.isEmpty(strLIZ)) {
            map3.put("extra_rom_version", strLIZ);
        }
        if (pushCommonConfiguration.mIsThroughMsgEncrypt) {
            map3.put("through_msg_encrypt", ProfileManager.VERSION);
        }
        return map3;
    }
}
