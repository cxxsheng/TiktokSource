package com.bytedance.timon.permission.location;

import X.C1243360iLr;
import X.C1243510iM6;
import X.C1249200iVH;
import X.C833450Wg0;
import android.app.Application;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon_monitor_impl.MonitorBusinessServiceImpl;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;

/* loaded from: classes21.dex */
public final class LocationPKLifecycleService implements ITMLifecycleService {
    public static volatile LocationPKLifecycleService LIZJ;
    public ConnectivityManager LIZ;
    public final String LIZIZ = "permission_keeper_location_exception";

    public static LocationPKLifecycleService LIZIZ() {
        if (LIZJ == null) {
            synchronized (LocationPKLifecycleService.class) {
                if (LIZJ == null) {
                    LIZJ = new LocationPKLifecycleService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "location_permission_keeper";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.BACKGROUND;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
        LIZJ();
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.HIGH;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        if (TMEnv.LIZLLL) {
            if (TMEnv.LJIIZILJ && C1243360iLr.LIZ("init.permission_keeper_location.enable", true)) {
                return true;
            }
            return false;
        }
        if (TMEnv.LJIIZILJ && C833450Wg0.LIZ(this)) {
            return true;
        }
        return false;
    }

    public final void LIZJ() {
        Object systemService;
        try {
            Application application = TMEnv.LJ;
            if (application != null) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, C1249200iVH.LJII, new IntentFilter("android.net.wifi.RSSI_CHANGED"));
            }
            Application application2 = TMEnv.LJ;
            if (application2 != null && (systemService = application2.getSystemService("connectivity")) != null) {
                this.LIZ = (ConnectivityManager) systemService;
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).build();
                ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: X.0iVG
                    public AsyncContext _async_context;

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onLost(Network network) {
                        super.onLost(network);
                        if (C1249200iVH.LIZ) {
                            C1249200iVH.LIZIZ = null;
                            C1249200iVH.LIZLLL = null;
                            C1249200iVH.LIZJ = null;
                            C1249200iVH.LJ = null;
                            C1249200iVH.LJFF = null;
                            C1249200iVH.LJI = null;
                        }
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onAvailable(Network network) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            super.onAvailable(network);
                            if (C1249200iVH.LIZ) {
                                C1249200iVH.LIZIZ = null;
                                C1249200iVH.LIZLLL = null;
                                C1249200iVH.LIZJ = null;
                                C1249200iVH.LJ = null;
                                C1249200iVH.LJFF = null;
                                C1249200iVH.LJI = null;
                            }
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }
                };
                ConnectivityManager connectivityManager = this.LIZ;
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(networkRequestBuild, networkCallback);
                }
                C1249200iVH.LIZ = true;
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.per.loc2.LocationPKLifecycleService", "initReceiver", "java/lang/Throwable", ProfileManager.VERSION);
            TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
            String str = this.LIZIZ;
            String message = th.getMessage();
            if (message == null) {
                message = "lifecycle_init_exception";
            }
            tMDataCollector.reportException(str, th, message, MapsKt__MapsKt.emptyMap(), false);
        }
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        if (!TMEnv.LJIJI) {
            LIZJ();
        }
        MonitorBusinessServiceImpl.LIZ().LJJJ(AFLambdaS378S0000000_20.get$arr$(60));
    }
}
