package com.ss.android.ugc.aweme.frontier.ws;

import X.C1730050v0q;
import X.C1754240vdr;
import X.C20433714qi;
import X.C20441314rw;
import android.content.Context;
import android.os.Handler;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.model.metrics.DbMetricStatics;
import com.bytedance.im.core.model.metrics.NetworkMetricStatics;
import com.bytedance.im.core.model.metrics.SingleNetworkMetric;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge;
import com.ss.android.ugc.aweme.frontier.ws.ab.WsPrivateProtocolExperiment;
import com.ss.android.ugc.aweme.frontier.ws.mob.WsStateReportHelper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class WsReportServiceImpl implements WsReportService {
    public static final Companion Companion = new Companion();
    public static volatile WsReportServiceImpl singletonServiceImplInstanceOfSPI;
    public long backgroundOfflineCount;
    public long foregroundOfflineCount;
    public final Handler handler;
    public final Runnable runnable;

    public static final class Companion {
    }

    public static WsReportServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (WsReportServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new WsReportServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public WsReportServiceImpl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WsReportServiceImpl_<init>_handler");
        this.handler = transmitHandler;
        this.runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsReportServiceImpl$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.reportWsState();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsReportService
    public void timerReportWsState() {
        QmiHandler.removeCallbacks2(this.handler, this.runnable);
        this.handler.postDelayed(this.runnable, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public final void reportWsState() {
        final int i;
        try {
            final boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
            if (WsServiceManager.INSTANCE.getWsChannelBridgeService().isWsConnected()) {
                i = 1;
            } else {
                i = 0;
            }
            WsChannelBridge.Companion companion = WsChannelBridge.Companion;
            final ConnectionState lastConnectionState = companion.get().getLastConnectionState();
            if (lastConnectionState == null) {
                lastConnectionState = ConnectionState.CONNECTION_UNKNOWN;
            }
            final Error lastConnectError = WsConnectionReportManager.INSTANCE.getLastConnectError();
            final String lastConnectedUrl = companion.get().getLastConnectedUrl();
            final boolean zIsConnectEventReceived = companion.get().isConnectEventReceived();
            AhaUtil.Companion.getClass();
            Context context = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNullParameter(context, "context");
            final NetworkUtils.NetworkType networkTypeLIZ = NetworkUtils.LIZ(context);
            final boolean zLIZ = NetworkStateManager.getInstance().LIZ();
            if (i == 0) {
                if (!zIsAppBackground) {
                    this.foregroundOfflineCount++;
                } else {
                    this.backgroundOfflineCount++;
                }
            }
            final long j = this.backgroundOfflineCount;
            final long j2 = this.foregroundOfflineCount;
            Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsReportServiceImpl.reportWsState.1
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() throws JSONException {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() throws JSONException {
                    String wsUrl;
                    float f;
                    try {
                        if (lastConnectionState == ConnectionState.CONNECT_FAILED) {
                            wsUrl = WsConnectionReportManager.INSTANCE.getWsUrl(lastConnectError, lastConnectedUrl);
                        } else {
                            wsUrl = WsConnectionReportManager.INSTANCE.getWsUrl(null, lastConnectedUrl);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[aweme-frontier][WsConnectionLog]|WsState timerReportWsState: ");
                        sb.append(i);
                        sb.append(" isBackground: ");
                        sb.append(zIsAppBackground);
                        sb.append(" networkType: ");
                        sb.append(networkTypeLIZ);
                        sb.append(" networkAvailable: ");
                        sb.append(zLIZ);
                        sb.append(" connectionState: ");
                        sb.append(lastConnectionState.getTypeValue());
                        sb.append(" url: ");
                        sb.append(wsUrl);
                        IMLog.i(StringBuilderCache.release(sb));
                        JSONObject jSONObject = new JSONObject();
                        int i2 = i;
                        boolean z = zIsAppBackground;
                        NetworkUtils.NetworkType networkType = networkTypeLIZ;
                        boolean z2 = zLIZ;
                        ConnectionState connectionState = lastConnectionState;
                        boolean z3 = zIsConnectEventReceived;
                        Error error = lastConnectError;
                        jSONObject.put("is_success", i2);
                        jSONObject.put("is_background", z);
                        jSONObject.put("is_background_for_tea", String.valueOf(z));
                        jSONObject.put("type", networkType);
                        jSONObject.put("is_network_available", z2);
                        jSONObject.put("connection_state", connectionState.getTypeValue());
                        jSONObject.put("url", wsUrl);
                        jSONObject.put("is_connect_event_received", String.valueOf(z3));
                        jSONObject.put("is_private_protocol", String.valueOf(WsPrivateProtocolExperiment.isEnablePrivateProtocol()));
                        jSONObject.put("is_enable_new_frontier_access", String.valueOf(WsPrivateProtocolExperiment.isEnableNewFrontierAccess()));
                        WsChannelBridge.Companion companion2 = WsChannelBridge.Companion;
                        jSONObject.put("is_private_protocol_enable", String.valueOf(companion2.get().isPrivateProtocolEnabled()));
                        jSONObject.put("report_time_ms", String.valueOf(System.currentTimeMillis()));
                        if (companion2.get().isPrivateProtocolEnabled()) {
                            boolean zIsWsServiceConnected = companion2.get().isWsServiceConnected(5);
                            int transportMode = WsPrivateProtocolExperiment.getTransportMode();
                            jSONObject.put("is_service_connected", zIsWsServiceConnected);
                            jSONObject.put("private_protocol_mode", transportMode);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[aweme-frontier][WsConnectionLog]|WsState isServiceConnect: ");
                            sb2.append(zIsWsServiceConnected);
                            sb2.append(" ppMode: ");
                            sb2.append(transportMode);
                            IMLog.i(StringBuilderCache.release(sb2));
                        }
                        if (i2 == 0 && error != null) {
                            jSONObject.put("net_error", error.getNetError());
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        int i3 = i;
                        long j3 = j2;
                        long j4 = j;
                        WsReportServiceImpl wsReportServiceImpl = this;
                        if (i3 == 0) {
                            jSONObject2.put("fore_disconnect_count", j3);
                            jSONObject2.put("back_disconnect_count", j4);
                        }
                        try {
                            ((C1754240vdr) ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService()).getClass();
                            ((C20433714qi) C1730050v0q.LIZ()).getClass();
                            NetworkMetricStatics networkMetricStaticsX2 = SDKManager.o.getIIMUtilService().getIMetricUtil().X2();
                            ((C20433714qi) C1730050v0q.LIZ()).getClass();
                            C20441314rw c20441314rw = new C20441314rw(networkMetricStaticsX2, SDKManager.o.getIIMUtilService().getIMetricUtil().o2());
                            SingleNetworkMetric singleNetworkMetricLIZ = c20441314rw.LIZ.LIZ();
                            jSONObject2.put("network_num_total", singleNetworkMetricLIZ.LIZ);
                            jSONObject2.put("network_num_wait", singleNetworkMetricLIZ.LIZLLL);
                            jSONObject2.put("network_num_success", singleNetworkMetricLIZ.LIZIZ);
                            jSONObject2.put("network_num_fail", singleNetworkMetricLIZ.LIZJ);
                            jSONObject2.put("network_cmd_list", singleNetworkMetricLIZ.LJ);
                            jSONObject2.put("network_num_wait_pct", wsReportServiceImpl.getRightPct(singleNetworkMetricLIZ.LIZLLL, singleNetworkMetricLIZ.LIZ));
                            jSONObject2.put("network_num_success_pct", wsReportServiceImpl.getRightPct(singleNetworkMetricLIZ.LIZIZ, singleNetworkMetricLIZ.LIZ));
                            DbMetricStatics dbMetricStatics = c20441314rw.LIZIZ;
                            jSONObject2.put("db_op_num_total", dbMetricStatics.LIZ);
                            jSONObject2.put("db_op_num_wait", dbMetricStatics.LJ);
                            jSONObject2.put("db_op_num_success", dbMetricStatics.LIZJ);
                            jSONObject2.put("db_op_num_fail", dbMetricStatics.LIZLLL);
                            jSONObject2.put("db_op_duration", dbMetricStatics.LJFF);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.WsReportServiceImpl$reportWsState$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.catchException(e);
                        }
                        WsStateReportHelper wsStateReportHelper = WsStateReportHelper.INSTANCE;
                        int i4 = i;
                        if (i4 == 1) {
                            f = 0.01f;
                        } else {
                            f = 1.0f;
                        }
                        wsStateReportHelper.report("aweme_frontier_ws_state", i4, jSONObject, jSONObject2, null, f);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fro.ws.WsReportServiceImpl$reportWsState$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.catchException(e2);
                    }
                }
            }, ThreadPoolHelper.getIOExecutor());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.wsr1", "rwssta1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public static WsReportService createWsReportServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(WsReportService.class, z);
        if (serviceFromMap != null) {
            return (WsReportService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    public final int getRightPct(int i, int i2) {
        return Math.min(1, i / Math.max(1, i2));
    }
}
