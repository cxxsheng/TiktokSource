package com.huawei.hms.framework.network.grs.local.model;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.framework.common.EmuiUtil;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.SystemPropUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;

/* loaded from: classes3.dex */
public class CountryCodeBean {
    public String countryCode;
    public String countrySource = "UNKNOWN";

    public CountryCodeBean(Context context, boolean z) {
        this.countryCode = "UNKNOWN";
        init(context, z);
        this.countryCode = this.countryCode.toUpperCase(Locale.ENGLISH);
    }

    private void checkCodeLenth() {
        String str = this.countryCode;
        if (str == null || str.length() != 2) {
            this.countryCode = "UNKNOWN";
            this.countrySource = "UNKNOWN";
        }
    }

    /* renamed from: com_huawei_hms_framework_network_grs_local_model_CountryCodeBean_-1715441640_android_telephony_TelephonyManager_getNetworkCountryIso, reason: not valid java name */
    public static String m701xa4dbd7e9(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102022, telephonyManager)) {
            return telephonyManager.getNetworkCountryIso();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102022, telephonyManager, objArr)) {
            return telephonyManager.getNetworkCountryIso();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1715441640);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102022, "android/telephony/TelephonyManager", "getNetworkCountryIso", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getNetworkCountryIso();
    }

    /* renamed from: com_huawei_hms_framework_network_grs_local_model_CountryCodeBean_-1715441640_android_telephony_TelephonyManager_getPhoneType, reason: not valid java name */
    public static int m702x492a0fd4(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102146, telephonyManager)) {
            return telephonyManager.getPhoneType();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102146, telephonyManager, objArr)) {
            return telephonyManager.getPhoneType();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1715441640);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102146, "android/telephony/TelephonyManager", "getPhoneType", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getPhoneType();
    }

    /* renamed from: com_huawei_hms_framework_network_grs_local_model_CountryCodeBean_-1715441640_android_telephony_TelephonyManager_getSimCountryIso, reason: not valid java name */
    public static String m703x14e2a152(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102023, telephonyManager)) {
            return telephonyManager.getSimCountryIso();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102023, telephonyManager, objArr)) {
            return telephonyManager.getSimCountryIso();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1715441640);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102023, "android/telephony/TelephonyManager", "getSimCountryIso", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimCountryIso();
    }

    private void getLocaleCountryCode() {
        String str;
        if (SystemPropUtils.getProperty(FetchV3Method.METHOD_GET, "ro.build.version.emui", "android.os.SystemProperties", "").isEmpty()) {
            if (Build.VERSION.SDK_INT >= 28 || Build.VERSION.RELEASE.charAt(0) >= '9') {
                getRegionSettingCountryCode();
                str = "other Android 9.0 upper， get countryCode form Locale.getDefault().getCountry()";
            } else {
                getProductCountryCode();
                str = "other Android 9.0 lower, get countryCode form ro.product.locale.region or locale";
            }
        } else if (EmuiUtil.isUpPVersion()) {
            getRegionSettingCountryCode();
            str = "EMUI 9.0 upper System, get countryCode form Locale.getDefault().getCountry()";
        } else {
            getProductCountryCode();
            str = "EMUI 9.0 lower System, get countryCode form ro.product.locale.region or locale";
        }
        Logger.i("CountryCodeBean", str);
        this.countrySource = "LOCALE_INFO";
    }

    private void getProductCountryCode() {
        int iLastIndexOf;
        this.countryCode = SystemPropUtils.getProperty(FetchV3Method.METHOD_GET, "ro.product.locale.region", "android.os.SystemProperties", "UNKNOWN");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("countryCode by ro.product.locale.region is:");
        sb.append(this.countryCode);
        Logger.i("CountryCodeBean", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(this.countryCode) || "UNKNOWN".equals(this.countryCode)) {
            String property = SystemPropUtils.getProperty(FetchV3Method.METHOD_GET, "ro.product.locale", "android.os.SystemProperties", "UNKNOWN");
            if (!TextUtils.isEmpty(property) && (iLastIndexOf = property.lastIndexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) != -1) {
                this.countryCode = property.substring(iLastIndexOf + 1);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("countryCode by ro.product.locale is:");
                sb2.append(this.countryCode);
                Logger.i("CountryCodeBean", StringBuilderCache.release(sb2));
            }
        }
        if ("cn".equalsIgnoreCase(this.countryCode)) {
            return;
        }
        this.countryCode = "UNKNOWN";
    }

    private void getRegionSettingCountryCode() {
        this.countryCode = Locale.getDefault().getCountry();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("countryCode by system's region setting is: ");
        sb.append(this.countryCode);
        Logger.i("CountryCodeBean", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(this.countryCode)) {
            this.countryCode = "UNKNOWN";
        }
    }

    private void getSimCountryCode(Context context) {
        getSimCountryCode(context, false);
    }

    private void getSimCountryCode(Context context, boolean z) {
        StringBuilder sb;
        String str;
        TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
        if (telephonyManager != null) {
            if (!z || m702x492a0fd4(telephonyManager) == 2) {
                this.countryCode = m703x14e2a152(telephonyManager);
                this.countrySource = "SIM_COUNTRY";
                sb = StringBuilderCache.get();
                str = "countryCode by SimCountryIso is: ";
            } else {
                this.countryCode = m701xa4dbd7e9(telephonyManager);
                this.countrySource = "NETWORK_COUNTRY";
                sb = StringBuilderCache.get();
                str = "countryCode by NetworkCountryIso is: ";
            }
            sb.append(str);
            sb.append(this.countryCode);
            Logger.i("CountryCodeBean", StringBuilderCache.release(sb));
        }
        checkCodeLenth();
    }

    private void getVendorCountryCode() {
        this.countrySource = "VENDOR_COUNTRY";
        this.countryCode = SystemPropUtils.getProperty(FetchV3Method.METHOD_GET, "ro.hw.country", "android.os.SystemProperties", "UNKNOWN");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("countryCode by ro.hw.country is: ");
        sb.append(this.countryCode);
        Logger.i("CountryCodeBean", StringBuilderCache.release(sb));
        if ("eu".equalsIgnoreCase(this.countryCode) || "la".equalsIgnoreCase(this.countryCode)) {
            this.countryCode = "UNKNOWN";
            this.countrySource = "UNKNOWN";
        } else {
            if (!"uk".equalsIgnoreCase(this.countryCode)) {
                checkCodeLenth();
                return;
            }
            Logger.i("CountryCodeBean", "special country of UK to map GB.");
            this.countryCode = "gb";
            this.countrySource = "VENDOR_COUNTRY";
        }
    }

    private void init(Context context, boolean z) {
        if (context == null) {
            throw new NullPointerException("context must be not null.Please provide app's Context");
        }
        try {
            getVendorCountryCode();
            if (isCodeValidate()) {
                Logger.i("CountryCodeBean", "get issue_country code from VENDOR_COUNTRY");
                return;
            }
            getSimCountryCode(context);
            if (isCodeValidate()) {
                Logger.i("CountryCodeBean", "get issue_country code from SIM_COUNTRY");
                return;
            }
            getLocaleCountryCode();
            if (isCodeValidate()) {
                Logger.i("CountryCodeBean", "get issue_country code from LOCALE_INFO");
            }
        } catch (Exception unused) {
            Logger.w("CountryCodeBean", "get CountryCode error");
        }
    }

    private boolean isCodeValidate() {
        return !"UNKNOWN".equals(this.countryCode);
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getCountrySource() {
        return this.countrySource;
    }
}
