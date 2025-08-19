package com.bytedance.android.livesdk.player.utils;

import X.C0ZZ2;
import X.C454730Hlc;
import X.C907250Zbk;
import X.C907270Zbm;
import X.InterfaceC906790Zb0;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.utils.PlayerNetworkUtils;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes16.dex */
public final class PlayerNetworkUtils {
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static final Set<InterfaceC906790Zb0> LIZJ = new CopyOnWriteArraySet();
    public static Boolean LIZLLL = Boolean.FALSE;
    public static final C907250Zbk LJ = new BroadcastReceiver() { // from class: X.0Zbk
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public static void LIZ(Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground()) {
                if (intent != null) {
                    if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                } else {
                    return;
                }
            } else if (intent == null) {
                return;
            }
            if (intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                PlayerNetworkUtils.LIZ = PlayerNetworkUtils.LIZJ(PlayerNetworkUtils.LJ(context));
                PlayerNetworkUtils.LIZIZ = PlayerNetworkUtils.LIZLLL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceive: new network type: ");
                sb.append(PlayerNetworkUtils.LIZ);
                sb.append(" new network operate code: ");
                sb.append(PlayerNetworkUtils.LIZIZ);
                C0ZZ2.LIZJ("PlayerNetworkUtils", StringBuilderCache.release(sb));
                Iterator it = ((CopyOnWriteArraySet) PlayerNetworkUtils.LIZJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC906790Zb0) it.next()).LIZ(intent);
                }
            }
        }
    };

    public enum NetworkType {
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

        NetworkType(int i) {
            this.nativeInt = i;
        }
    }

    public static String LIZLLL() {
        try {
            String strLIZ = C454730Hlc.LIZ();
            if (strLIZ != null) {
                if (!strLIZ.isEmpty()) {
                    return strLIZ;
                }
            }
            return "unkown";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ut.pla8", "gnetope2cod", "java/lang/Exception", ProfileManager.VERSION);
            return "unkown";
        }
    }

    public static String LIZ() {
        PlayerConfig playerConfig = (PlayerConfig) LivePlayerService.INSTANCE.getConfig(PlayerConfig.class);
        if (playerConfig != null && playerConfig.getEnableNetworkOperateCodeOpt()) {
            if (!LIZIZ.isEmpty()) {
                return LIZIZ;
            }
            String strLIZLLL = LIZLLL();
            LIZIZ = strLIZLLL;
            return strLIZLLL;
        }
        return LIZLLL();
    }

    public static void LJFF() {
        Context context;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService();
        if (iLivePlayerHostServiceHostService == null || (context = iLivePlayerHostServiceHostService.context()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context.getApplicationContext(), LJ, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public static String LIZIZ(Context context) {
        PlayerConfig playerConfig = (PlayerConfig) LivePlayerService.INSTANCE.getConfig(PlayerConfig.class);
        if (playerConfig == null) {
            return "";
        }
        if (playerConfig.getEnableNetworkUtilsOpt() && !LIZ.isEmpty()) {
            return LIZ;
        }
        return LIZJ(LJ(context));
    }

    public static String LIZJ(NetworkType networkType) {
        try {
            switch (C907270Zbm.LIZ[networkType.ordinal()]) {
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ut.pla8", "gnetacc2ty", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean LJI(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null && Build.VERSION.SDK_INT >= 24) {
            connectivityManager.registerDefaultNetworkCallback(new ConnectivityManager.NetworkCallback() { // from class: X.0Zbl
                public AsyncContext _async_context;

                public static void LIZ() {
                    try {
                        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
                        if (iLivePlayerHostServiceHostService != null) {
                            Context context2 = iLivePlayerHostServiceHostService.context();
                            if (context2 != null) {
                                PlayerNetworkUtils.LIZ = PlayerNetworkUtils.LIZJ(PlayerNetworkUtils.LJ(context2));
                                PlayerNetworkUtils.LIZIZ = PlayerNetworkUtils.LIZLLL();
                                Intent intent = new Intent();
                                intent.setAction("android.net.conn.CONNECTIVITY_CHANGE");
                                Iterator it = ((CopyOnWriteArraySet) PlayerNetworkUtils.LIZJ).iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC906790Zb0) it.next()).LIZ(intent);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ut.new93", "ucacnet", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLost(Network network) {
                    super.onLost(network);
                    C0ZZ2.LIZJ("PlayerNetworkUtils", "onLost in NewNetworkCallback");
                    LIZ();
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onAvailable(Network network) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        super.onAvailable(network);
                        C0ZZ2.LIZJ("PlayerNetworkUtils", "onAvailable in NewNetworkCallback");
                        LIZ();
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                    super.onCapabilitiesChanged(network, networkCapabilities);
                    LIZ();
                    C0ZZ2.LIZJ("PlayerNetworkUtils", "onCapabilitiesChanged in NewNetworkCallback");
                }
            });
            C0ZZ2.LIZJ("PlayerNetworkUtils", "initialize: internalRegisterNetworkCallbackNew() success.");
            return true;
        }
        return false;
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
                    Integer numLIZIZ = C454730Hlc.LIZIZ();
                    if (numLIZIZ == null) {
                        return NetworkType.MOBILE;
                    }
                    switch (numLIZIZ.intValue()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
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
                            return NetworkType.MOBILE_3G;
                        case 13:
                        case 18:
                        case 19:
                            return NetworkType.MOBILE_4G;
                        case 16:
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        default:
                            return NetworkType.MOBILE;
                        case 20:
                            return NetworkType.MOBILE_5G;
                    }
                }
                return NetworkType.MOBILE;
            }
            return NetworkType.NONE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.ut.pla8", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
            return NetworkType.MOBILE;
        }
    }
}
