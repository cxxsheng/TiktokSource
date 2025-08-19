package com.huawei.updatesdk.a.a.c.b;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes3.dex */
public class b {
    public static String a = "NetworkUtil";
    public static int b = -1;
    public static int c = -1;
    public static Proxy d;

    public static int a(NetworkInfo networkInfo) {
        if (networkInfo != null && networkInfo.isConnected()) {
            int type = networkInfo.getType();
            if (1 == type || 13 == type) {
                return 1;
            }
            if (type == 0) {
                switch (networkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return 3;
                    case 13:
                        return 4;
                }
            }
        }
        return 0;
    }

    public static Proxy a() {
        return d;
    }

    public static void a(int i) {
        c = i;
    }

    public static void a(Proxy proxy) {
        d = proxy;
    }

    public static boolean a(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        return (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) ? false : true;
    }

    public static boolean a(NetworkInfo networkInfo, Context context) {
        int type = networkInfo.getType();
        boolean zB = a.b(context);
        if (type != 0 || !zB) {
            return false;
        }
        String host = android.net.Proxy.getHost(context);
        int port = android.net.Proxy.getPort(context);
        a((host == null || host.length() <= 0 || port == -1) ? null : new Proxy(Proxy.Type.HTTP, new InetSocketAddress(host, port)));
        return true;
    }

    public static boolean b(Context context) {
        if (-1 == c) {
            c(context);
        }
        return c == -3;
    }

    public static int c(Context context) {
        if (-1 == b) {
            com.huawei.updatesdk.a.a.b.a.a.a.a(a, "getPsType() need init");
            if (context != null) {
                e(context);
            }
        }
        return b;
    }

    public static Proxy d(Context context) {
        if (b(context)) {
            return a();
        }
        return null;
    }

    public static void e(Context context) {
        a(0);
        NetworkInfo networkInfoF = f(context);
        if (networkInfoF == null) {
            com.huawei.updatesdk.a.a.b.a.a.a.a(a, "setPsType() info = null");
            return;
        }
        int iA = a(networkInfoF);
        b = iA;
        if (1 != iA) {
            a(a(networkInfoF, context) ? -3 : -2);
        }
    }

    public static NetworkInfo f(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
    }
}
