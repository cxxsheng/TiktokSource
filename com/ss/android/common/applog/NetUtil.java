package com.ss.android.common.applog;

import X.C0H94;
import X.C0IAF;
import X.C0IB8;
import X.C0IBX;
import X.C0IBY;
import X.C0IC1;
import X.C0IC4;
import X.C0IC5;
import X.C0IC6;
import X.C0IC7;
import X.C0ICE;
import X.C442330HGa;
import X.C465980I8z;
import X.C466190I9u;
import X.C466200I9v;
import X.C466520IBb;
import X.C466730IBw;
import X.C466740IBx;
import X.C466750IBy;
import X.C467250IDw;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.Level;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.common.AppContext;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.deviceregister.base.Oaid;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallBootService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class NetUtil {
    public static AppContext sAppContext;
    public static volatile C0IC5 sInitCustomParams;
    public static final C0IC1<ConcurrentHashMap<String, String>> sCustomParam = new C0IC1<ConcurrentHashMap<String, String>>() { // from class: X.0IBz
        @Override // X.C0IC1
        public final ConcurrentHashMap<String, String> LIZIZ() {
            return new ConcurrentHashMap<>();
        }
    };
    public static final ConcurrentHashMap<String, String> sL0OnlyParams = new ConcurrentHashMap<>();

    public static int checkHttpRequestException(Throwable th, String[] strArr) {
        return 1;
    }

    public static void setAppContext(AppContext appContext) {
        com_ss_android_common_applog_NetUtil_com_ss_android_ugc_aweme_lancet_network_NetUtilLancet_setAppContext(appContext);
    }

    public static String getAliyunUuid() {
        C0IC6 c0ic6 = C466730IBw.LJIIL;
        if (c0ic6 != null) {
            return c0ic6.LIZ();
        }
        return null;
    }

    public static void setAliYunHanlder(C0IC6 c0ic6) {
        C466730IBw.LJIIL = c0ic6;
    }

    public static void setAppParam(C0IC4 c0ic4) {
    }

    public static void setInitCustomParams(C0IC5 c0ic5) {
    }

    public static void setParamsFilter(C0IC7 c0ic7) {
        if (DeviceRegisterManager.getSwitchToBdtracker()) {
            C0IAF.LIZIZ.getClass();
        }
    }

    public static void com_ss_android_common_applog_NetUtil__setAppContext$___twin___(AppContext appContext) {
        sAppContext = appContext;
        if (DeviceRegisterManager.getSwitchToBdtracker()) {
            DeviceRegisterManager.getBdtrackerImpl().LJI(appContext);
        } else {
            C466730IBw.LIZLLL = appContext;
        }
    }

    public static void com_ss_android_common_applog_NetUtil_com_ss_android_ugc_aweme_lancet_network_NetUtilLancet_setAppContext(AppContext appContext) {
        IECMallBootService iECMallBootServiceLJI;
        com_ss_android_common_applog_NetUtil__setAppContext$___twin___(appContext);
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && (iECMallBootServiceLJI = ECMallBootService.LJI()) != null) {
            iECMallBootServiceLJI.LJ(appContext);
        }
    }

    public static boolean isBadId(String str) {
        if (StringUtils.isEmpty(str) || str.equalsIgnoreCase("unknown") || str.equalsIgnoreCase("None")) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != '0') {
                return false;
            }
        }
        return true;
    }

    public static void setExtraparams(C0IBX c0ibx) {
        if (DeviceRegisterManager.getSwitchToBdtracker()) {
            C466520IBb c466520IBb = new C466520IBb(c0ibx);
            C466190I9u c466190I9u = C0IAF.LIZIZ;
            if (c466190I9u.LIZJ()) {
                C466200I9v c466200I9v = c466190I9u.LJIIIIZZ;
                if (c466200I9v.LIZ == null) {
                    c466200I9v.LIZ = c466520IBb;
                    return;
                }
                return;
            }
            return;
        }
        if (C466730IBw.LJIIJJI != null || c0ibx == null) {
            return;
        }
        C466730IBw.LJIIJJI = c0ibx;
    }

    public static String addCommonParams(String str, boolean z) {
        return addCommonParamsWithLevel(str, z, Level.L0);
    }

    public static void addCustomParams(String str, String str2) {
        addCustomParamsWithLevel(str, str2, Level.L1);
    }

    public static void appendCommonParams(StringBuilder sb, boolean z) {
        appendCommonParamsWithLevel(sb, z, Level.L0);
    }

    public static void putCommonParams(Map<String, String> map, boolean z) {
        putCommonParamsWithLevel(map, z, Level.L0);
    }

    public static void activePutCommonParams(StringBuilder sb, Map<String, String> map) {
        Uri uri = Uri.parse(sb.toString());
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!queryParameterNames.contains(key) && !TextUtils.isEmpty(value)) {
                builderBuildUpon.appendQueryParameter(key, entry.getValue());
            }
        }
        sb.delete(0, sb.length());
        sb.append(builderBuildUpon.build().toString());
    }

    public static String addCommonParamsWithLevel(String str, boolean z, Level level) {
        AppContext appContext = sAppContext;
        if (!StringUtils.isEmpty(str) && appContext != null) {
            StringBuilder sb = new StringBuilder(str);
            appendCommonParamsWithLevel(sb, z, level);
            return sb.toString();
        }
        return str;
    }

    public static void addCustomParamsWithLevel(String str, String str2, Level level) {
        if (level != null && !StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
            int i = C466740IBx.LIZ[level.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    sCustomParam.LIZ().put(str, str2);
                }
            } else {
                sL0OnlyParams.put(str, str2);
            }
            if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
                int i2 = C466750IBy.LIZ[level.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        C466730IBw.LJIIIZ.LIZ().put(str, str2);
                        return;
                    }
                    return;
                }
                C466730IBw.LJIIJ.put(str, str2);
            }
        }
    }

    public static void appendCommonParamsWithLevel(StringBuilder sb, boolean z, Level level) {
        if (sAppContext != null && sb != null) {
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            Uri uri = Uri.parse(string);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Uri.Builder builderBuildUpon = uri.buildUpon();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            putCommonParamsWithLevel(linkedHashMap, z, level);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (!queryParameterNames.contains(str) && !TextUtils.isEmpty(str2)) {
                    builderBuildUpon.appendQueryParameter(str, (String) entry.getValue());
                }
            }
            sb.delete(0, sb.length());
            sb.append(builderBuildUpon.build().toString());
        }
    }

    public static void putCommonParamsWithLevel(Map<String, String> map, boolean z, Level level) {
        boolean z2;
        C0IB8 c0ib8;
        HashMap mapLIZ;
        AppContext appContext = sAppContext;
        if (appContext == null) {
            return;
        }
        Context context = appContext.getContext();
        if (DeviceRegisterManager.getSwitchToBdtracker()) {
            C466190I9u c466190I9u = C0IAF.LIZIZ;
            if (c466190I9u.LIZJ()) {
                c466190I9u.LJIIIIZZ.LIZIZ(context, z, map, level);
                return;
            }
            return;
        }
        AppContext appContext2 = C466730IBw.LIZLLL;
        if (map == null || appContext2 == null || level == null) {
            return;
        }
        HashMap map2 = new HashMap();
        try {
            if (ToolUtils.isMessageProcess(appContext2.getContext())) {
                Logger.debug();
            } else {
                DeviceRegisterManager.getSSIDs(map2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.NetUtilWrapper", "putCommonParamsWithLevel", "java/lang/Exception", ProfileManager.VERSION);
            DeviceRegisterManager.getSSIDs(map2);
        }
        String str = (String) map2.get("klink_egdi");
        if (!StringUtils.isEmpty(str)) {
            map.put("klink_egdi", str);
        }
        String str2 = (String) map2.get("install_id");
        if (!StringUtils.isEmpty(str2)) {
            map.put("iid", str2);
        }
        String str3 = (String) map2.get("device_id");
        if (!StringUtils.isEmpty(str3)) {
            map.put("device_id", str3);
        }
        Context context2 = appContext2.getContext();
        if (context2 != null) {
            String networkAccessType = NetworkUtils.getNetworkAccessType(context2);
            if (!StringUtils.isEmpty(networkAccessType)) {
                map.put("ac", networkAccessType);
            }
        }
        if (context2 == null) {
            z2 = false;
        } else {
            z2 = true;
            if (!C0IBY.LIZ) {
                z2 = C0IBY.LIZIZ.LIZIZ(context2).getBoolean("_install_started_v2", false);
            }
        }
        String tweakedChannel = appContext2.getTweakedChannel();
        if (tweakedChannel != null) {
            map.put("channel", tweakedChannel);
        }
        map.put("aid", String.valueOf(appContext2.getAid()));
        String appName = appContext2.getAppName();
        if (appName != null) {
            map.put("app_name", appName);
        }
        map.put("version_code", String.valueOf(appContext2.getVersionCode()));
        map.put("version_name", appContext2.getVersion());
        String str4 = "android";
        map.put("device_platform", "android");
        if (C442330HGa.LJII()) {
            str4 = "harmony";
        }
        map.put("os", str4);
        try {
            if (C442330HGa.LJII()) {
                map.put("sub_os_api", String.valueOf(C0H94.LIZ("hw_sc.build.os.apiversion")));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.NetUtilWrapper", "appendCommonParam", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        String abVersion = appContext2.getAbVersion();
        if (!StringUtils.isEmpty(abVersion)) {
            map.put("ab_version", abVersion);
        }
        String abClient = appContext2.getAbClient();
        if (!StringUtils.isEmpty(abClient)) {
            map.put("ab_client", abClient);
        }
        String abGroup = appContext2.getAbGroup();
        if (!StringUtils.isEmpty(abGroup)) {
            map.put("ab_group", abGroup);
        }
        String abFeature = appContext2.getAbFeature();
        if (!StringUtils.isEmpty(abFeature)) {
            map.put("ab_feature", abFeature);
        }
        long abFlag = appContext2.getAbFlag();
        if (abFlag > 0) {
            map.put("abflag", String.valueOf(abFlag));
        }
        if (z) {
            map.put("ssmix", "a");
        }
        map.put("device_type", Build.MODEL);
        map.put("device_brand", Build.BRAND);
        map.put("language", Locale.getDefault().getLanguage());
        map.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        try {
            String strSubstring = Build.VERSION.RELEASE;
            if (strSubstring != null && strSubstring.length() > 10) {
                strSubstring = strSubstring.substring(0, 10);
            }
            map.put("os_version", strSubstring);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.NetUtilWrapper", "putCommonParamsWithLevel", "java/lang/Exception", ProfileManager.VERSION);
        }
        Level level2 = Level.L0;
        if (level == level2) {
            if (!DeviceRegisterManager.isChildMode() && z2) {
                String str5 = (String) map2.get("openudid");
                if (!StringUtils.isEmpty(str5)) {
                    map.put("openudid", str5);
                }
            }
            C0IC6 c0ic6 = C466730IBw.LJIIL;
            if (c0ic6 != null) {
                String strLIZ = c0ic6.LIZ();
                if (!TextUtils.isEmpty(strLIZ)) {
                    map.put("aliyun_uuid", strLIZ);
                }
            }
        }
        map.put("manifest_version_code", String.valueOf(appContext2.getManifestVersionCode()));
        String screenResolution = UIUtils.getScreenResolution(appContext2.getContext());
        if (!StringUtils.isEmpty(screenResolution)) {
            map.put("resolution", screenResolution);
        }
        int dpi = UIUtils.getDpi(appContext2.getContext());
        if (dpi > 0) {
            map.put("dpi", String.valueOf(dpi));
        }
        map.put("update_version_code", String.valueOf(appContext2.getUpdateVersionCode()));
        map.put("_rticket", String.valueOf(System.currentTimeMillis()));
        C466730IBw.LIZJ(C466730IBw.LJIIIZ.LIZ(), map);
        if (level == level2) {
            C466730IBw.LIZJ(C466730IBw.LJIIJ, map);
        }
        try {
            if (C466730IBw.LJIIJJI != null && (mapLIZ = C466730IBw.LJIIJJI.LIZ()) != null && !mapLIZ.isEmpty()) {
                for (Map.Entry entry : mapLIZ.entrySet()) {
                    if (entry != null) {
                        String str6 = (String) entry.getKey();
                        String str7 = (String) entry.getValue();
                        if (!StringUtils.isEmpty(str6) && !StringUtils.isEmpty(str7) && !map.containsKey(str6)) {
                            map.put(str6, str7);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.com.app1.NetUtilWrapper", "putCommonParamsWithLevel", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        String strLIZ2 = C465980I8z.LIZ(context2);
        if (!StringUtils.isEmpty(strLIZ2)) {
            map.put("cdid", strLIZ2);
        }
        if (level == Level.L0) {
            if (!z2) {
                if (DeviceRegisterManager.getAdIdConfig().LIZ()) {
                    C0ICE.LIZJ(context2).LIZIZ();
                }
            } else {
                if (!DeviceRegisterManager.isTouristMode()) {
                    String deviceId = appContext2.getDeviceId();
                    if (!isBadId(deviceId)) {
                        map.put(UserBox.TYPE, deviceId);
                    }
                }
                try {
                    String oaidId = Oaid.instance(context2).getOaidId();
                    if (oaidId != null) {
                        map.put("oaid", oaidId);
                    }
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.dev4.ba.DrHelperWithRegion", "appendCommonParam", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                }
            }
        }
        if (!DeviceRegisterManager.isNewUserMode(context2) || (c0ib8 = (C0IB8) C467250IDw.LIZ(C0IB8.class)) == null) {
            return;
        }
        c0ib8.LIZ();
    }

    public static String doPost(String str, byte[] bArr, boolean z, String str2, boolean z2, Map<String, String> map, final boolean z3, boolean z4) throws Throwable {
        HashMap map2 = new HashMap();
        if (z) {
            try {
                bArr = NetworkClient.compressWithgzip(bArr);
                map2.put("Content-Encoding", "gzip");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.net58", "dopo", "java/lang/Exception", ProfileManager.VERSION);
                throw new CommonHttpException(0, e.getMessage());
            }
        }
        if (!StringUtils.isEmpty(str2)) {
            map2.put("Content-Type", str2);
        }
        if (map != null) {
            map2.putAll(map);
        }
        if (!z4) {
            try {
                Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.common.applog.NetUtil.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }

                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public boolean markAsNewUser() {
                        return z3;
                    }
                });
                if (pairBuildBDNetworkTag != null) {
                    map2.put((String) pairBuildBDNetworkTag.first, (String) pairBuildBDNetworkTag.second);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.net58", "dopo", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
        reqContext.addCommonParams = z2;
        return NetworkClient.getDefault().post(str, bArr, map2, reqContext);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:71|(4:141|72|124|73)|(4:143|74|(2:75|(1:77)(1:129))|78)|133|95|112) */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01c4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.dev4.co.ca.in.EncryptUtils", "gzipUncompress", "java/io/IOException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String sendEncryptLog(X.C0IC3 r10, java.lang.String r11, byte[] r12, android.content.Context r13, boolean r14, java.lang.String[] r15, java.util.Map<java.lang.String, java.lang.String> r16, java.lang.String r17, final boolean r18, boolean r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.NetUtil.sendEncryptLog(X.0IC3, java.lang.String, byte[], android.content.Context, boolean, java.lang.String[], java.util.Map, java.lang.String, boolean, boolean):java.lang.String");
    }
}
