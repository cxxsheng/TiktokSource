package com.unicom.online.account.kernel;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public final class x {
    public static boolean a(Context context, String str) throws InterruptedException, NoSuchMethodException, SecurityException {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo.State state = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, 5).getState();
            aa.b("TYPE_MOBILE_HIPRI network state: ".concat(String.valueOf(state)));
            if (state.compareTo(NetworkInfo.State.CONNECTED) == 0 || state.compareTo(NetworkInfo.State.CONNECTING) == 0) {
                return true;
            }
            Method method = ConnectivityManager.class.getMethod("startUsingNetworkFeature", Integer.TYPE, String.class);
            method.setAccessible(true);
            int iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, connectivityManager, new Object[]{0, "enableHIPRI"})).intValue();
            aa.b("startUsingNetworkFeature for enableHIPRI result: ".concat(String.valueOf(iIntValue)));
            if (-1 == iIntValue) {
                aa.b("Wrong result of startUsingNetworkFeature, maybe problems");
                return false;
            }
            if (iIntValue == 0) {
                aa.b("No need to perform additional network settings");
                return true;
            }
            int iD = ac.d(str);
            if (-1 == iD) {
                aa.b("Wrong host address transformation, result was -1");
                return false;
            }
            int i = 0;
            while (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, 5).getState().compareTo(NetworkInfo.State.CONNECTED) != 0) {
                try {
                    Thread.sleep(500L);
                    i++;
                    if (i >= 5) {
                        break;
                    }
                } catch (InterruptedException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return false;
                }
            }
            Class cls = Integer.TYPE;
            Method method2 = ConnectivityManager.class.getMethod("requestRouteToHost", cls, cls);
            method2.setAccessible(true);
            boolean zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, connectivityManager, new Object[]{5, Integer.valueOf(iD)})).booleanValue();
            aa.b("requestRouteToHost result: ".concat(String.valueOf(zBooleanValue)));
            return zBooleanValue;
        } catch (Exception e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        }
    }
}
