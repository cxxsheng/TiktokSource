package com.bytedance.realx.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Pair;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class NetworkTypeUtils {
    public static String debugInfo = "";
    public static NetworkTypeInterceptor sNetworkTypeInterceptor;

    public interface NetworkTypeInterceptor {
        NetworkType getNetworkType();
    }

    public enum NetworkType {
        UNKNOWN(-1),
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5),
        MOBILE_5G(6);

        public final int nativeInt;

        public int getValue() {
            return this.nativeInt;
        }

        public boolean isAvailable() {
            if (this != NONE) {
                return true;
            }
            return false;
        }

        NetworkType(int i) {
            this.nativeInt = i;
        }
    }

    public static String getDebugInfo() {
        return debugInfo;
    }

    /* renamed from: com.bytedance.realx.base.NetworkTypeUtils$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType;

        static {
            int[] iArr = new int[NetworkType.values().length];
            $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType = iArr;
            try {
                iArr[NetworkType.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.rea.ba.NetworkTypeUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[NetworkType.MOBILE_2G.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.rea.ba.NetworkTypeUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[NetworkType.MOBILE_3G.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.rea.ba.NetworkTypeUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[NetworkType.MOBILE_4G.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.rea.ba.NetworkTypeUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[NetworkType.MOBILE_5G.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.rea.ba.NetworkTypeUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[NetworkType.MOBILE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.rea.ba.NetworkTypeUtils$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static void setNetworkTypeInterceptor(NetworkTypeInterceptor networkTypeInterceptor) {
        sNetworkTypeInterceptor = networkTypeInterceptor;
    }

    public static boolean isIpv4(String str) {
        return Pattern.matches("^(\\d{1,2}|1\\d\\d|2[0-4]\\d|25[0-5]).(\\d{1,2}|1\\d\\d|2[0-4]\\d|25[0-5]).(\\d{1,2}|1\\d\\d|2[0-4]\\d|25[0-5]).(\\d{1,2}|1\\d\\d|2[0-4]\\d|25[0-5])$", str);
    }

    public static boolean isIpv6(String str) {
        return Pattern.matches("^\\s*((([0-9A-Fa-f]{1,4}:){7}([0-9A-Fa-f]{1,4}|:))|(([0-9A-Fa-f]{1,4}:){6}(:[0-9A-Fa-f]{1,4}|((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3})|:))|(([0-9A-Fa-f]{1,4}:){5}(((:[0-9A-Fa-f]{1,4}){1,2})|:((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3})|:))|(([0-9A-Fa-f]{1,4}:){4}(((:[0-9A-Fa-f]{1,4}){1,3})|((:[0-9A-Fa-f]{1,4})?:((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}))|:))|(([0-9A-Fa-f]{1,4}:){3}(((:[0-9A-Fa-f]{1,4}){1,4})|((:[0-9A-Fa-f]{1,4}){0,2}:((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}))|:))|(([0-9A-Fa-f]{1,4}:){2}(((:[0-9A-Fa-f]{1,4}){1,5})|((:[0-9A-Fa-f]{1,4}){0,3}:((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}))|:))|(([0-9A-Fa-f]{1,4}:){1}(((:[0-9A-Fa-f]{1,4}){1,6})|((:[0-9A-Fa-f]{1,4}){0,4}:((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}))|:))|(:(((:[0-9A-Fa-f]{1,4}){1,7})|((:[0-9A-Fa-f]{1,4}){0,5}:((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}))|:)))(%.+)?\\s*$", str);
    }

    public static String getNetworkAccessType(Context context) {
        return getNetworkAccessType(getNetworkType(context, null));
    }

    public static boolean is2G(Context context) {
        NetworkType networkType = getNetworkType(context, null);
        if (networkType != NetworkType.MOBILE && networkType != NetworkType.MOBILE_2G) {
            return false;
        }
        return true;
    }

    public static String getNetworkAccessType(NetworkType networkType) {
        try {
            switch (AnonymousClass1.$SwitchMap$com$bytedance$realx$base$NetworkTypeUtils$NetworkType[networkType.ordinal()]) {
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rea.ba.NetworkTypeUtils", "gnetacc2ty", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean isNetworkAvailable(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rea.ba.NetworkTypeUtils", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isWifi(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            NetworkTypeInterceptor networkTypeInterceptor = sNetworkTypeInterceptor;
            if (networkTypeInterceptor != null && networkTypeInterceptor.getNetworkType() != NetworkType.NONE) {
                if (sNetworkTypeInterceptor.getNetworkType() != NetworkType.WIFI) {
                    return false;
                }
                return true;
            }
            if (1 != networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rea.ba.NetworkTypeUtils", "iswif", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getNetWorkTypeThroughBPEA(android.content.Context r10) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            java.lang.String r0 = "phone"
            java.lang.Object r7 = r10.getSystemService(r0)
            android.telephony.TelephonyManager r7 = (android.telephony.TelephonyManager) r7
            r6 = -1
            java.lang.String r0 = "com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry"
            java.lang.Class r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L76
            java.lang.String r0 = "com.bytedance.bpea.basics.Cert"
            java.lang.Class r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L76
            java.lang.String r0 = "com.bytedance.bpea.cert.token.TokenCert"
            java.lang.Class r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L76
            if (r10 == 0) goto L8c
            if (r5 == 0) goto L8c
            if (r4 == 0) goto L8c
            java.lang.String r2 = "getNetworkType"
            r3 = 2
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L76
            java.lang.Class<android.telephony.TelephonyManager> r0 = android.telephony.TelephonyManager.class
            r9 = 0
            r1[r9] = r0     // Catch: java.lang.Exception -> L76
            r8 = 1
            r1[r8] = r5     // Catch: java.lang.Exception -> L76
            java.lang.reflect.Method r5 = r10.getDeclaredMethod(r2, r1)     // Catch: java.lang.Exception -> L76
            java.lang.String r2 = "with"
            java.lang.Class[] r1 = new java.lang.Class[r8]     // Catch: java.lang.Exception -> L76
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1[r9] = r0     // Catch: java.lang.Exception -> L76
            java.lang.reflect.Method r4 = r4.getDeclaredMethod(r2, r1)     // Catch: java.lang.Exception -> L76
            if (r5 == 0) goto L8c
            if (r4 == 0) goto L8c
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L76
            r3[r9] = r7     // Catch: java.lang.Exception -> L76
            java.lang.Object[] r2 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L76
            java.lang.String r0 = "bpea-rtc_generic_device_info"
            r2[r9] = r0     // Catch: java.lang.Exception -> L76
            r1 = 0
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r4, r1, r2)     // Catch: java.lang.Exception -> L76
            r3[r8] = r0     // Catch: java.lang.Exception -> L76
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r5, r1, r3)     // Catch: java.lang.Exception -> L76
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> L76
            int r5 = r0.intValue()     // Catch: java.lang.Exception -> L76
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = com.bytedance.realx.base.NetworkTypeUtils.debugInfo     // Catch: java.lang.Exception -> L74
            r1.append(r0)     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = " getNetworkType through BPEA;"
            r1.append(r0)     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L74
            com.bytedance.realx.base.NetworkTypeUtils.debugInfo = r0     // Catch: java.lang.Exception -> L74
            goto L8a
        L74:
            r4 = move-exception
            goto L78
        L76:
            r4 = move-exception
            r5 = -1
        L78:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.rea.ba.NetworkTypeUtils"
            java.lang.String r0 = "getNetWorkTypeThroughBPEA"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "NetworkTypeUtils"
            java.lang.String r0 = "BPEA not exist"
            com.bytedance.realx.base.RXLogging.i(r1, r0)
        L8a:
            if (r5 != r6) goto Lac
        L8c:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getDataNetworkType(r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r5 = r0.intValue()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = com.bytedance.realx.base.NetworkTypeUtils.debugInfo
            r1.append(r0)
            java.lang.String r0 = " getNetworkType through system;"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.realx.base.NetworkTypeUtils.debugInfo = r0
        Lac:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.realx.base.NetworkTypeUtils.getNetWorkTypeThroughBPEA(android.content.Context):int");
    }

    public static void unregisterReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null && context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context.getApplicationContext(), broadcastReceiver);
        }
    }

    public static String encode(String str, String str2) {
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.rea.ba.NetworkTypeUtils", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }

    public static void registerReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null && context != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.STATE_CHANGE");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context.getApplicationContext(), broadcastReceiver, intentFilter);
        }
    }

    public static NetworkInfo isNetWorkConnected(Context context, Intent intent) {
        NetworkInfo networkInfo;
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && (networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo")) != null) {
            if (NetworkInfo.State.CONNECTED == networkInfo.getState() && networkInfo.isAvailable()) {
                if (networkInfo.getType() == 1 || networkInfo.getType() == 0) {
                    RXLogging.i("NetworkTypeUtils", "-------networkInfo wifi or mobile is connected");
                }
                return networkInfo;
            }
            RXLogging.i("NetworkTypeUtils", "------networkInfo is discconnected");
        }
        return null;
    }

    public static String format(List<Pair<String, String>> list, String str) {
        String strEncode;
        StringBuilder sb = new StringBuilder();
        for (Pair<String, String> pair : list) {
            String strEncode2 = encode((String) pair.first, str);
            String str2 = (String) pair.second;
            if (str2 != null) {
                strEncode = encode(str2, str);
            } else {
                strEncode = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(strEncode2);
            sb.append("=");
            sb.append(strEncode);
        }
        return sb.toString();
    }

    public static NetworkType getNetworkType(Context context, Intent intent) {
        int subtype;
        NetworkTypeInterceptor networkTypeInterceptor = sNetworkTypeInterceptor;
        if (networkTypeInterceptor != null && networkTypeInterceptor.getNetworkType() != NetworkType.NONE) {
            return sNetworkTypeInterceptor.getNetworkType();
        }
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable();
            } else if (intent != null && ((networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = isNetWorkConnected(context, intent)) == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable())) {
                RXLogging.i("NetworkTypeUtils", "-----------info is null");
                return NetworkType.NONE;
            }
            int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
            debugInfo = "NetworkInfo type:" + type;
            if (1 == type) {
                return NetworkType.WIFI;
            }
            if (type == 0) {
                if (ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) {
                    debugInfo += " getNetworkType through TelephoneManager;";
                    subtype = getNetWorkTypeThroughBPEA(context);
                } else {
                    subtype = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtype();
                    debugInfo += " getNetworkType through ConnectivityManager;";
                }
                debugInfo += " TelephonyManager type:" + subtype;
                switch (subtype) {
                    case 0:
                        return NetworkType.UNKNOWN;
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return NetworkType.MOBILE_2G;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        return NetworkType.MOBILE_3G;
                    case 13:
                    case 18:
                        return NetworkType.MOBILE_4G;
                    case 19:
                    default:
                        return NetworkType.UNKNOWN;
                    case 20:
                        return NetworkType.MOBILE_5G;
                }
            }
            return NetworkType.MOBILE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rea.ba.NetworkTypeUtils", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
            debugInfo = th.toString();
            return NetworkType.UNKNOWN;
        }
    }

    public enum CompressType {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        public final int nativeInt;

        CompressType(int i) {
            this.nativeInt = i;
        }
    }
}
