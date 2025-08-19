package com.vivo.push.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;

/* loaded from: classes43.dex */
public final class w {
    public static NetworkInfo a(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        } catch (Exception e) {
            t.a("NetUtils", e);
            return null;
        }
    }
}
