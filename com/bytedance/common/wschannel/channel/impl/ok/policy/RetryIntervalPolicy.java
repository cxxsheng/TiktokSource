package com.bytedance.common.wschannel.channel.impl.ok.policy;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import okhttp3.Response;

/* loaded from: classes21.dex */
public class RetryIntervalPolicy implements RetryPolicy {
    public final Context mContext;
    public int mReconnectTimes;

    @Override // com.bytedance.common.wschannel.channel.impl.ok.policy.RetryPolicy
    public void reset() {
        this.mReconnectTimes = 0;
    }

    @Override // com.bytedance.common.wschannel.channel.impl.ok.policy.RetryPolicy
    public long getRandomInterval() {
        return (long) ((Math.random() * 4500.0d) + 500.0d);
    }

    public long getNextRetryInterval() {
        if (!isNetworkAvailable(this.mContext)) {
            return -1L;
        }
        this.mReconnectTimes = this.mReconnectTimes + 1;
        return (long) (Math.min((1 << r0) * 5000, 120000L) + (Math.random() * 10.0d * 1000.0d));
    }

    public RetryIntervalPolicy(Context context) {
        this.mContext = context;
    }

    public static boolean isNetworkAvailable(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.pol3.RetryIntervalPolicy", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.common.wschannel.channel.impl.ok.policy.RetryPolicy
    public long getRetryIntervalWithResponse(Response response) throws NumberFormatException {
        String strHeader;
        long nextRetryInterval = getNextRetryInterval();
        if (nextRetryInterval == -1) {
            return -1L;
        }
        if (response != null) {
            try {
                if (!response.isSuccessful()) {
                    int iCode = response.code();
                    if ((iCode == 414 || iCode == 511 || iCode == 512) && (strHeader = response.header("Handshake-Options")) != null) {
                        for (String str : strHeader.split(";")) {
                            if (!TextUtils.isEmpty(str)) {
                                String[] strArrSplit = str.split("=");
                                if ("reconnect-interval".equals(strArrSplit[0])) {
                                    try {
                                        nextRetryInterval = Long.parseLong(strArrSplit[1]);
                                        return nextRetryInterval * 1000;
                                    } catch (NumberFormatException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.pol3.RetryIntervalPolicy", "getRetryIntervalWithResponse", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        return nextRetryInterval;
                    }
                    return nextRetryInterval;
                }
                return nextRetryInterval;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.wsc4.cha1.im.ok.pol3.RetryIntervalPolicy", "getRetryIntervalWithResponse", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return nextRetryInterval;
            }
        }
        return nextRetryInterval;
    }
}
