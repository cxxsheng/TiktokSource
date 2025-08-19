package com.ss.android.ugc.aweme.base.utils;

import X.C19771912Hi;
import X.C3148013v;
import X.C840820Wrt;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes35.dex */
public class NetworkStateManager implements NetworkUtils.NetworkTypeInterceptor {
    public NetworkInfo LIZIZ;
    public long LIZLLL;
    public final CopyOnWriteArrayList<NetworkStateChangeListener> LIZ = new CopyOnWriteArrayList<>();
    public NetworkUtils.NetworkType LIZJ = NetworkUtils.NetworkType.NONE;
    public final long LJ = SettingsManager.getInstance().getIntValue("network_info_cold_time", 0);

    public interface NetworkStateChangeListener {
        void onChange(NetworkUtils.NetworkType networkType);
    }

    public static NetworkStateManager getInstance() {
        return C19771912Hi.LIZ;
    }

    @Override // com.bytedance.common.utility.NetworkUtils.NetworkTypeInterceptor
    public final NetworkUtils.NetworkType getNetworkType() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        boolean z;
        synchronized (NetworkStateManager.class) {
            NetworkInfo networkInfo = this.LIZIZ;
            z = false;
            if (networkInfo != null && networkInfo.isAvailable() && 1 == this.LIZIZ.getType()) {
                z = true;
            }
        }
        return z;
    }

    public NetworkStateManager() {
        this.LIZLLL = 0L;
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) C840820Wrt.LIZJ().getSystemService("connectivity"));
            this.LIZIZ = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
            LJ(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo);
            NetworkUtils.setNetworkTypeInterceptor(this);
            this.LIZLLL = SystemClock.elapsedRealtime();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.net22", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final boolean LIZ() {
        boolean z;
        boolean z2;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        NetworkInfo networkInfo = this.LIZIZ;
        if (networkInfo != null && networkInfo.isAvailable()) {
            z = true;
        } else {
            z = false;
        }
        if (((Boolean) C3148013v.LIZ.getValue()).booleanValue()) {
            return LIZIZ(C840820Wrt.LIZJ());
        }
        if (z) {
            return true;
        }
        if (this.LJ <= 0) {
            return z;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.LIZLLL > this.LJ) {
            synchronized (NetworkStateManager.class) {
                if (jElapsedRealtime - this.LIZLLL > this.LJ) {
                    this.LIZLLL = jElapsedRealtime;
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                try {
                    networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) C840820Wrt.LIZJ().getSystemService("connectivity"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.net22", "act2gneti", "java/lang/Exception", ProfileManager.VERSION);
                    networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = null;
                }
                LIZLLL(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo);
            }
        }
        NetworkInfo networkInfo2 = this.LIZIZ;
        if (networkInfo2 == null || !networkInfo2.isAvailable()) {
            return false;
        }
        return true;
    }

    public boolean unRegisterChangeListener(NetworkStateChangeListener networkStateChangeListener) {
        return this.LIZ.remove(networkStateChangeListener);
    }

    public final void LIZLLL(NetworkInfo networkInfo) {
        synchronized (NetworkStateManager.class) {
            this.LIZIZ = networkInfo;
            LJ(networkInfo);
        }
    }

    public boolean registerChangeListener(NetworkStateChangeListener networkStateChangeListener) {
        if (!this.LIZ.contains(networkStateChangeListener) && networkStateChangeListener != null) {
            return this.LIZ.add(networkStateChangeListener);
        }
        return false;
    }

    public static boolean LIZIZ(Context context) {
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.net22", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LJ(NetworkInfo networkInfo) {
        NetworkUtils.NetworkType networkType;
        if (networkInfo != null && networkInfo.isAvailable()) {
            int type = networkInfo.getType();
            if (1 == type) {
                networkType = NetworkUtils.NetworkType.WIFI;
            } else if (type == 0) {
                switch (TelephonyManagerEntry.getNetworkType((TelephonyManager) C840820Wrt.LIZJ().getSystemService("phone"), TokenCert.with("bpea-dnu-network-do_not_use")).intValue()) {
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        networkType = NetworkUtils.NetworkType.MOBILE_3G;
                        break;
                    case 4:
                    case 7:
                    case 11:
                    default:
                        networkType = NetworkUtils.NetworkType.MOBILE;
                        break;
                    case 13:
                        networkType = NetworkUtils.NetworkType.MOBILE_4G;
                        break;
                }
            } else {
                networkType = NetworkUtils.NetworkType.MOBILE;
            }
        } else {
            networkType = NetworkUtils.NetworkType.NONE;
        }
        if (networkType != this.LIZJ) {
            this.LIZJ = networkType;
            Iterator<NetworkStateChangeListener> it = this.LIZ.iterator();
            while (it.hasNext()) {
                it.next().onChange(this.LIZJ);
            }
        }
    }
}
