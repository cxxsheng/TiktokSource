package com.bytedance.common.utility;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.util.Pair;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;

/* loaded from: classes41.dex */
public final class NetworkUtils {
    public static long lastAdjustTime;
    public static boolean sIsReceiverRegisted;
    public static NetworkType sNetworkType = NetworkType.UNKNOWN;
    public static NetworkTypeInterceptor sNetworkTypeInterceptor;

    /* loaded from: classes3.dex */
    public interface NetworkTypeInterceptor {
        NetworkType getNetworkType();
    }

    public static boolean is24GHz(int i) {
        return i > 2400 && i < 2500;
    }

    public static boolean is5GHz(int i) {
        return i > 4900 && i < 5900;
    }

    public enum NetworkType {
        UNKNOWN(-1),
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5),
        MOBILE_5G(6),
        WIFI_24GHZ(7),
        WIFI_5GHZ(8),
        MOBILE_3G_H(9),
        MOBILE_3G_HP(10);

        public final int nativeInt;

        public int getValue() {
            return this.nativeInt;
        }

        public boolean isWifi() {
            if (this == WIFI) {
                return true;
            }
            return false;
        }

        public boolean is2G() {
            if (this != MOBILE && this != MOBILE_2G) {
                return false;
            }
            return true;
        }

        public boolean is4GOrHigher() {
            if (this != MOBILE_4G && this != MOBILE_5G) {
                return false;
            }
            return true;
        }

        public boolean isAvailable() {
            if (this != UNKNOWN && this != NONE) {
                return true;
            }
            return false;
        }

        public boolean is3GOrHigher() {
            if (this != MOBILE_3G && this != MOBILE_3G_H && this != MOBILE_3G_HP && this != MOBILE_4G && this != MOBILE_5G) {
                return false;
            }
            return true;
        }

        NetworkType(int i) {
            this.nativeInt = i;
        }
    }

    public static void setNetworkType(NetworkType networkType) {
        sNetworkType = networkType;
    }

    public static void setNetworkTypeInterceptor(NetworkTypeInterceptor networkTypeInterceptor) {
        sNetworkTypeInterceptor = networkTypeInterceptor;
    }

    public static String getNetworkAccessType(Context context) {
        return getNetworkAccessType(getNetworkType(context));
    }

    public static NetworkType getNetworkTypeFast(Context context) {
        checkNetworkTypeInit(context);
        adjustNetwork(context);
        return sNetworkType;
    }

    public static boolean is2G(Context context) {
        NetworkType networkType = getNetworkType(context);
        if (networkType != NetworkType.MOBILE && networkType != NetworkType.MOBILE_2G) {
            return false;
        }
        return true;
    }

    public static boolean is2GFast(Context context) {
        checkNetworkTypeInit(context);
        adjustNetwork(context);
        return sNetworkType.is2G();
    }

    public static boolean isNetworkAvailableFast(Context context) {
        checkNetworkTypeInit(context);
        adjustNetwork(context);
        return sNetworkType.isAvailable();
    }

    public static boolean isWifiFast(Context context) {
        checkNetworkTypeInit(context);
        adjustNetwork(context);
        return sNetworkType.isWifi();
    }

    public static void adjustNetwork(Context context) {
        if (System.currentTimeMillis() - lastAdjustTime > 2000) {
            sNetworkType = getNetworkType(context);
            lastAdjustTime = System.currentTimeMillis();
        }
    }

    public static boolean isWifi5GHz(Context context) {
        return is5GHz(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo((WifiManager) context.getApplicationContext().getSystemService("wifi")).getFrequency());
    }

    public static void checkNetworkTypeInit(Context context) {
        NetworkTypeInterceptor networkTypeInterceptor = sNetworkTypeInterceptor;
        if (networkTypeInterceptor != null && networkTypeInterceptor.getNetworkType() != NetworkType.NONE) {
            sNetworkType = sNetworkTypeInterceptor.getNetworkType();
            return;
        }
        registerReceiver(context);
        if (sNetworkType == NetworkType.UNKNOWN) {
            sNetworkType = getNetworkType(context);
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
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.net4", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static void registerReceiver(Context context) {
        if (!sIsReceiverRegisted && context != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.STATE_CHANGE");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context.getApplicationContext(), new NetworkConnectChangeReceiver(), intentFilter);
            sIsReceiverRegisted = true;
        }
    }

    public static String getNetworkAccessType(NetworkType networkType) {
        if (networkType == NetworkType.WIFI) {
            return "wifi";
        }
        if (networkType == NetworkType.WIFI_24GHZ) {
            return "wifi24ghz";
        }
        if (networkType == NetworkType.WIFI_5GHZ) {
            return "wifi5ghz";
        }
        if (networkType == NetworkType.MOBILE_2G) {
            return "2g";
        }
        if (networkType == NetworkType.MOBILE_3G) {
            return "3g";
        }
        if (networkType == NetworkType.MOBILE_3G_H) {
            return "3gh";
        }
        if (networkType == NetworkType.MOBILE_3G_HP) {
            return "3ghp";
        }
        if (networkType == NetworkType.MOBILE_4G) {
            return "4g";
        }
        if (networkType == NetworkType.MOBILE_5G) {
            return "5g";
        }
        if (networkType == NetworkType.MOBILE) {
            return "mobile";
        }
        return "";
    }

    public static NetworkType getNetworkType(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (1 == type) {
                    return NetworkType.WIFI;
                }
                if (type == 0) {
                    int iCom_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType((TelephonyManager) context.getSystemService("phone"));
                    if (iCom_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType != 3) {
                        if (iCom_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType != 20) {
                            if (iCom_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType != 5 && iCom_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType != 6) {
                                switch (iCom_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType) {
                                    case 8:
                                    case 9:
                                    case 10:
                                        break;
                                    default:
                                        switch (iCom_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType) {
                                            case 12:
                                            case 14:
                                            case 15:
                                                break;
                                            case 13:
                                                return NetworkType.MOBILE_4G;
                                            default:
                                                return NetworkType.MOBILE;
                                        }
                                }
                            }
                        } else {
                            return NetworkType.MOBILE_5G;
                        }
                    }
                    return NetworkType.MOBILE_3G;
                }
                return NetworkType.MOBILE;
            }
            return NetworkType.NONE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.uti1.net4", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
            return NetworkType.MOBILE;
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
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.net4", "iswif", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String getNetworkTypeDetail(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (1 == type) {
                    if (isWifi5GHz(context)) {
                        return "wifi5g";
                    }
                    return "wifi";
                }
                if (type != 0) {
                    return "unknown";
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                switch (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager)) {
                    case 1:
                        return "gprs";
                    case 2:
                        return "edge";
                    case 3:
                        return "umts";
                    case 4:
                        return "cdma";
                    case 5:
                        return "evdo_0";
                    case 6:
                        return "evdo_a";
                    case 7:
                        return "1xrtt";
                    case 8:
                        return "hsdpa";
                    case 9:
                        return "hsupa";
                    case 10:
                        return "hspa";
                    case 11:
                        return "iden";
                    case 12:
                        return "evdo_b";
                    case 13:
                        return "lte";
                    case 14:
                        return "ehrpd";
                    case 15:
                        return "hspap";
                    case 16:
                        return "gsm";
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        return "td_scdma";
                    case 18:
                    default:
                        return String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager));
                    case 19:
                        return "lte_ca";
                    case 20:
                        return "nr";
                }
            }
            return "none";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.uti1.net4", "getNetworkTypeDetail", "java/lang/Throwable", ProfileManager.VERSION);
            return "unknown";
        }
    }

    public static String encode(String str, String str2) {
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.net4", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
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

    /* loaded from: classes3.dex */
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
