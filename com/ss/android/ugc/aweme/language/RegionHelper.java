package com.ss.android.ugc.aweme.language;

import X.C01A5;
import X.C11J7;
import X.C2385231IIs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class RegionHelper {
    public static final Set<String> LIZ;
    public static final Set<String> LIZIZ;
    public static volatile String LIZJ;
    public static volatile List<String> LIZLLL;
    public static final List<String> LJ;

    public static String LIZ(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102023, telephonyManager)) {
            return telephonyManager.getSimCountryIso();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102023, telephonyManager, objArr)) {
            return telephonyManager.getSimCountryIso();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-458241422);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102023, "android/telephony/TelephonyManager", "getSimCountryIso", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimCountryIso();
    }

    public static final String LIZIZ() {
        String strLIZLLL = LIZLLL();
        if (TextUtils.isEmpty(strLIZLLL)) {
            strLIZLLL = Locale.CHINA.getCountry();
            if (TextUtils.isEmpty(strLIZLLL)) {
                strLIZLLL = Locale.CHINA.getCountry();
            }
        }
        if (TextUtils.isEmpty(strLIZLLL)) {
            strLIZLLL = "";
        }
        String region = strLIZLLL.toUpperCase();
        int i = C11J7.LIZ;
        Intrinsics.checkNotNullParameter(region, "region");
        if (C01A5.LIZ) {
            C11J7.LIZIZ = System.currentTimeMillis();
            C11J7.LIZJ = region;
        }
        return region;
    }

    public static final String LIZLLL() {
        String strLIZ;
        try {
            strLIZ = LIZ((TelephonyManager) AppContextManager.INSTANCE.getApplicationContext().getSystemService("phone"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lan7.reg3", "gsim1cou6", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            strLIZ = "";
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            return strLIZ.toUpperCase();
        }
        return strLIZ;
    }

    public static String getCurrentRegionCode() {
        if (!TextUtils.isEmpty(LIZJ)) {
            return LIZJ;
        }
        synchronized (RegionHelper.class) {
            if (TextUtils.isEmpty(LIZJ)) {
                LIZJ = SettingsManager.getInstance().getStringValue("priority_region", "");
            }
            if (TextUtils.isEmpty(LIZJ)) {
                LIZJ = LIZJ();
            }
        }
        return LIZJ;
    }

    public static final String LIZJ() {
        String strLIZLLL = LIZLLL();
        if (TextUtils.isEmpty(strLIZLLL)) {
            String networkOperatorCode = NetworkUtils.getNetworkOperatorCode(AppContextManager.INSTANCE.getApplicationContext());
            try {
                if (!TextUtils.isEmpty(networkOperatorCode) && !networkOperatorCode.equals("unkown") && networkOperatorCode.length() >= 3) {
                    Map<Integer, String> map = C2385231IIs.LIZ;
                    strLIZLLL = C2385231IIs.LIZ.get(Integer.valueOf(Integer.parseInt(networkOperatorCode.substring(0, 3))));
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lan7.reg3", "greg1ne", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (TextUtils.isEmpty(strLIZLLL)) {
                strLIZLLL = Locale.CHINA.getCountry();
                if (TextUtils.isEmpty(strLIZLLL)) {
                    strLIZLLL = Locale.CHINA.getCountry();
                }
            }
        }
        if (TextUtils.isEmpty(strLIZLLL)) {
            strLIZLLL = "";
        }
        return strLIZLLL.toUpperCase();
    }

    public static boolean LJ() {
        List<String> list;
        if (LIZLLL != null && ((ArrayList) LIZLLL).size() >= 1) {
            list = LIZLLL;
        } else {
            synchronized (RegionHelper.class) {
                if (LIZLLL == null || ((ArrayList) LIZLLL).size() <= 0) {
                    LIZLLL = new ArrayList();
                    if (!TextUtils.isEmpty(SettingsManager.getInstance().getStringValue("tt_regions", ""))) {
                        ((ArrayList) LIZLLL).addAll(Arrays.asList(SettingsManager.getInstance().getStringValue("tt_regions", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
                    } else {
                        ((ArrayList) LIZLLL).addAll(LJ);
                    }
                }
            }
            list = LIZLLL;
        }
        return list.contains(getCurrentRegionCode());
    }

    static {
        HashSet hashSet = new HashSet();
        LIZ = hashSet;
        HashSet hashSet2 = new HashSet();
        LIZIZ = hashSet2;
        LIZJ = "";
        LJ = Arrays.asList("JP", "HK", "ID", "MO", "TW", "KR", "VN", "TH", "PH", "MY", "SG", "KH", "LA", "MM", "CN");
        hashSet.add("TW");
        hashSet.add("JP");
        hashSet.add("KR");
        hashSet.add("ID");
        hashSet.add("VN");
        hashSet.add("PH");
        hashSet.add("MY");
        hashSet.add("LA");
        hashSet.add("MM");
        hashSet.add("KH");
        hashSet.add("MO");
        hashSet.add("SG");
        hashSet.add("HK");
        hashSet.add("TH");
        hashSet.add("AU");
        hashSet.add("NZ");
        hashSet.add("SA");
        hashSet.add("AE");
        hashSet.add("KW");
        hashSet.add("BH");
        hashSet.add("QA");
        hashSet.add("OM");
        hashSet.add("MA");
        hashSet.add("DZ");
        hashSet.add("TN");
        hashSet.add("EG");
        hashSet.add("LB");
        hashSet.add("IQ");
        hashSet.add("JO");
        hashSet.add("SD");
        hashSet.add("DJ");
        hashSet.add("LY");
        hashSet.add("PS");
        hashSet.add("SY");
        hashSet.add("YE");
        hashSet.add("SO");
        hashSet.add("MR");
        hashSet.add("KM");
        hashSet.add("CZ");
        hashSet.add("RO");
        hashSet.add("HU");
        hashSet.add("SK");
        hashSet.add("SI");
        hashSet.add("HR");
        hashSet.add("BG");
        hashSet.add("ZA");
        hashSet.add("NG");
        hashSet.add("KE");
        hashSet.add("ET");
        hashSet.add("TZ");
        hashSet.add("UG");
        hashSet.add("GH");
        hashSet.add("SN");
        hashSet2.add("BR");
        hashSet2.add("US");
        hashSet2.add("IN");
        hashSet2.add("RU");
        hashSet2.add("GB");
        hashSet2.add("PT");
        hashSet2.add("ES");
        hashSet2.add("AU");
        hashSet2.add("IT");
        hashSet2.add("MX");
        hashSet2.add("TR");
        hashSet2.add("CA");
        hashSet2.add("DE");
        hashSet2.add("AR");
        hashSet2.add("MN");
        hashSet2.add("SA");
        hashSet2.add("CO");
        hashSet2.add("PL");
        hashSet2.add("SE");
        hashSet2.add("NO");
        hashSet2.add("DK");
        hashSet2.add("RO");
        hashSet2.add("CZ");
        hashSet2.add("FR");
        hashSet2.add("NL");
        hashSet2.add("BE");
        hashSet2.add("IE");
        hashSet2.add("LK");
        hashSet2.add("PK");
        hashSet2.add("BD");
        hashSet2.add("TR");
        hashSet2.add("EG");
        hashSet2.add("AE");
        hashSet2.add("KW");
        hashSet2.add("MA");
        hashSet2.add("DZ");
        hashSet2.add("ZA");
        hashSet2.addAll(hashSet);
        HashSet hashSet3 = new HashSet();
        hashSet3.add("EG");
        hashSet3.add("SD");
        hashSet3.add("DZ");
        hashSet3.add("MA");
        hashSet3.add("IQ");
        hashSet3.add("SA");
        hashSet3.add("YE");
        hashSet3.add("SY");
        hashSet3.add("TD");
        hashSet3.add("TN");
        hashSet3.add("SO");
        hashSet3.add("LY");
        hashSet3.add("JO");
        hashSet3.add("ER");
        hashSet3.add("AE");
        hashSet3.add("LB");
        hashSet3.add("MR");
        hashSet3.add("KW");
        hashSet3.add("OM");
        hashSet3.add("QA");
        hashSet3.add("DJ");
        hashSet3.add("BH");
        hashSet3.add("KM");
    }
}
