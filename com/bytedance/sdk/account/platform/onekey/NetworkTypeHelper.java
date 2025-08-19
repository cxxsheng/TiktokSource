package com.bytedance.sdk.account.platform.onekey;

import X.C0H6S;
import X.C0VY2;
import X.C441920HEl;
import X.InterfaceC799770VIu;
import X.InterfaceC804650Vae;
import X.InterfaceC804880Vb1;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class NetworkTypeHelper {
    public static InterfaceC804650Vae LIZ = null;
    public static volatile String LIZIZ = "";
    public static volatile int LIZJ = -1;

    public enum NetworkType {
        UNKNOWN(-1),
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);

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

        public boolean isAvailable() {
            if (this != UNKNOWN && this != NONE) {
                return true;
            }
            return false;
        }

        NetworkType(int i) {
            this.nativeInt = i;
        }
    }

    public static String LIZ(Context context) {
        String str;
        try {
            str = (String) C0H6S.LIZLLL(context, "phone", "getNetworkOperatorName", new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.pla.onekey.NetworkTypeHelper", "getCarrierLog", "java/lang/Throwable", ProfileManager.VERSION);
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public static String LIZJ(NetworkType networkType) {
        if (networkType == NetworkType.WIFI) {
            return "wifi";
        }
        if (networkType == NetworkType.MOBILE_2G) {
            return "2g";
        }
        if (networkType == NetworkType.MOBILE_3G) {
            return "3g";
        }
        if (networkType == NetworkType.MOBILE_4G) {
            return "4g";
        }
        if (networkType == NetworkType.MOBILE) {
            return "mobile";
        }
        return "";
    }

    public static int LIZIZ(Context context) {
        int iIntValue = -1;
        if (LIZJ == -1) {
            if (context == null || C441920HEl.LIZLLL(context)) {
                if (Build.VERSION.SDK_INT >= 24) {
                    iIntValue = SubscriptionManager.getDefaultDataSubscriptionId();
                } else {
                    try {
                        iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(SubscriptionManager.class.getDeclaredMethod("getDefaultDataSubId", new Class[0]), null, new Object[0])).intValue();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.NetworkTypeHelper", "innerGetDefaultDataSubscriptionId", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                InterfaceC804880Vb1 interfaceC804880Vb1 = (InterfaceC804880Vb1) C0VY2.LIZ(InterfaceC799770VIu.class);
                if (iIntValue <= 0 && interfaceC804880Vb1 != null) {
                    interfaceC804880Vb1.onEvent("one_click_get_subscription_id_fail", new JSONObject());
                }
            }
            LIZJ = iIntValue;
        }
        return LIZJ;
    }

    public static int LIZLLL(Context context) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return -1;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            if (connectivityManager == null) {
                return -1;
            }
            Network networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager);
            if (networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork)) != null) {
                boolean zHasTransport = networkCapabilities.hasTransport(0);
                boolean zHasTransport2 = networkCapabilities.hasTransport(1);
                if (LJFF(context, connectivityManager)) {
                    if (zHasTransport2) {
                        return 3;
                    }
                } else if (zHasTransport2) {
                    return 2;
                }
                if (zHasTransport) {
                    return 1;
                }
            }
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (type == 1) {
                    if (LJFF(context, connectivityManager)) {
                        return 3;
                    }
                    return 2;
                }
                if (type == 0) {
                    return 1;
                }
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.NetworkTypeHelper", "getNetworkStatus", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    public static NetworkType LJ(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (1 == type) {
                    return NetworkType.WIFI;
                }
                if (type == 0) {
                    try {
                        switch (((Integer) C0H6S.LIZLLL(context, "phone", "getNetworkType", new Object[0])).intValue()) {
                            case 3:
                            case 5:
                            case 6:
                            case 8:
                            case 9:
                            case 10:
                            case 12:
                            case 14:
                            case 15:
                                return NetworkType.MOBILE_3G;
                            case 13:
                                return NetworkType.MOBILE_4G;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.NetworkTypeHelper", "gnetty", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    return NetworkType.MOBILE;
                }
                return NetworkType.MOBILE;
            }
            return NetworkType.NONE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.pla.onekey.NetworkTypeHelper", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
            return NetworkType.MOBILE;
        }
    }

    public static boolean LJFF(Context context, ConnectivityManager connectivityManager) throws SecurityException {
        Method declaredMethod;
        try {
            if (C441920HEl.LIZLLL(context) && (declaredMethod = connectivityManager.getClass().getDeclaredMethod("getMobileDataEnabled", new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, connectivityManager, new Object[0])).booleanValue();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.NetworkTypeHelper", "isDataMobileEnabled", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return false;
    }
}
