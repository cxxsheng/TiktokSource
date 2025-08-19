package com.bytedance.android.livesdk.player.monitor;

import O.O;
import X.C0ZP9;
import X.C0ZZ2;
import X.C0ZZL;
import X.C435350GvS;
import X.C903550ZPy;
import X.C905720ZYh;
import X.C905730ZYi;
import X.C905790ZYo;
import X.C906630Zak;
import X.C906650Zam;
import X.C906680Zap;
import X.C906880Zb9;
import X.C906930ZbE;
import Y.AObjectS160S0100000_22;
import android.app.ActivityManager;
import android.content.Context;
import android.content.IntentFilter;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerAppLogger;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerSpmLogger;
import com.bytedance.android.livesdk.player.utils.PlayerNetworkUtils;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePlayerExceptionLogger {
    public final LivePlayerClient LIZ;
    public final C906650Zam LIZIZ;
    public final C906680Zap LIZJ;
    public final C906630Zak LIZLLL;
    public final PlayerRenderExceptionMonitor LJ;
    public final String LJFF;
    public long LJI;
    public final HashMap<String, String> LJII;
    public final AObjectS160S0100000_22 LJIIIIZZ;

    public final LivePlayerClient LIZ() {
        return this.LIZ;
    }

    public final void LIZJ() {
        IRoomEventHub eventHub;
        Context context;
        IRoomEventHub eventHub2;
        C906650Zam c906650Zam = this.LIZIZ;
        if (c906650Zam != null) {
            LivePlayerClient livePlayerClient = c906650Zam.a.get();
            if (livePlayerClient != null && (eventHub2 = livePlayerClient.getEventHub()) != null) {
                eventHub2.getStartPullStream().observeForever(c906650Zam.w);
                eventHub2.getPlaying().observeForever(c906650Zam.x);
                eventHub2.getStopped().observeForever(c906650Zam.y);
                eventHub2.getReleased().observeForever(c906650Zam.z);
                eventHub2.getBackgroundHandlerRunning().observeForever(c906650Zam.s);
                eventHub2.getPlayingHandlerRunning().observeForever(c906650Zam.f2678t);
            }
            ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(c906650Zam.r);
            if (!c906650Zam.i) {
                if (c906650Zam.c.getEnableNetworkUtilsOpt()) {
                    ((CopyOnWriteArraySet) PlayerNetworkUtils.LIZJ).add(c906650Zam.v);
                } else {
                    IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
                    ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
                    if (iLivePlayerHostServiceHostService != null && (context = iLivePlayerHostServiceHostService.context()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c906650Zam.u, intentFilter);
                    }
                }
                c906650Zam.i = true;
            }
        }
        C906630Zak c906630Zak = this.LIZLLL;
        if (c906630Zak != null) {
            IRoomEventHub eventHub3 = c906630Zak.a.getEventHub();
            c906630Zak.o = eventHub3;
            if (eventHub3 != null) {
                eventHub3.getSceneChange().observeForever(c906630Zak.x);
                eventHub3.getBindRenderView().observeForever(c906630Zak.y);
                eventHub3.getStartPullStream().observeForever(c906630Zak.z);
                eventHub3.getResetSurface().observeForever(c906630Zak.A);
                eventHub3.getPlayPrepared().observeForever(c906630Zak.B);
                eventHub3.getFirstFrame().observeForever(c906630Zak.C);
                eventHub3.getSurfaceReady().observeForever(c906630Zak.D);
                eventHub3.getStopped().observeForever(c906630Zak.E);
                eventHub3.getReleased().observeForever(c906630Zak.F);
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), c906630Zak);
            QmiHandler.setName2(transmitHandler, "PlayerBlackScreenMonitor_launch_handler");
            c906630Zak.q = transmitHandler;
        }
        C906680Zap c906680Zap = this.LIZJ;
        if (c906680Zap != null) {
            LivePlayerClient livePlayerClient2 = c906680Zap.LIZ.get();
            if (livePlayerClient2 != null) {
                eventHub = livePlayerClient2.getEventHub();
            } else {
                eventHub = null;
            }
            c906680Zap.LIZJ = eventHub;
            if (eventHub != null) {
                eventHub.getStartPullStream().observeForever(c906680Zap.LJ);
                eventHub.getReleased().observeForever(c906680Zap.LJFF);
            }
        }
        this.LIZ.getEventHub().getStartPullStream().observeForever(this.LJIIIIZZ);
        PlayerRenderExceptionMonitor playerRenderExceptionMonitor = this.LJ;
        if (playerRenderExceptionMonitor != null) {
            PlayerTimer playerTimer = playerRenderExceptionMonitor.a.getPlayerTimer();
            if (playerTimer != null) {
                playerTimer.LJIILIIL(playerRenderExceptionMonitor);
                playerRenderExceptionMonitor.a.addEventListener(playerRenderExceptionMonitor, false);
            }
            if (playerRenderExceptionMonitor.LJIILIIL().LIZLLL()) {
                ScreenJumpRenderChecker screenJumpRenderChecker = (ScreenJumpRenderChecker) playerRenderExceptionMonitor.e.getValue();
                screenJumpRenderChecker.LIZ.getEventHub().getSceneChange().observeForever(screenJumpRenderChecker.LIZLLL);
            }
        }
    }

    public LivePlayerExceptionLogger(LivePlayerClient client) {
        C906650Zam c906650Zam;
        C906680Zap c906680Zap;
        C906630Zak c906630Zak;
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = client;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (((PlayerMonitorConfig) livePlayerService.getConfig(PlayerMonitorConfig.class)).getEnableTrafficMonitor() && ((C906880Zb9) livePlayerService.getConfig(C906880Zb9.class)).LJI()) {
            c906650Zam = new C906650Zam(new WeakReference(this.LIZ));
        } else {
            c906650Zam = null;
        }
        this.LIZIZ = c906650Zam;
        if (((PlayerMonitorConfig) livePlayerService.getConfig(PlayerMonitorConfig.class)).getEnableStallMonitor()) {
            c906680Zap = new C906680Zap(this.LIZ);
        } else {
            c906680Zap = null;
        }
        this.LIZJ = c906680Zap;
        if (((PlayerMonitorConfig) livePlayerService.getConfig(PlayerMonitorConfig.class)).getEnableBlackScreenMonitor()) {
            c906630Zak = new C906630Zak(client);
        } else {
            c906630Zak = null;
        }
        this.LIZLLL = c906630Zak;
        this.LJ = ((PlayerMonitorConfig) livePlayerService.getConfig(PlayerMonitorConfig.class)).getEnableRenderMonitor() ? new PlayerRenderExceptionMonitor(client) : null;
        this.LJFF = "livesdk_live_player_exception";
        this.LJII = new HashMap<>();
        this.LJIIIIZZ = new AObjectS160S0100000_22(this, 137);
    }

    public final void LIZIZ(JSONObject event) {
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        long j;
        Context applicationContext;
        String string;
        String string2;
        Double d;
        Double d2;
        long jLongValue;
        ActivityManager activityManager;
        Intrinsics.checkNotNullParameter(event, "event");
        C906650Zam c906650Zam = this.LIZIZ;
        if (c906650Zam != null && Intrinsics.areEqual(event.opt("event_key"), "play_stop")) {
            Pair<Long, String> pairLIZ = c906650Zam.LIZ("play_stop", false);
            long jLongValue2 = pairLIZ.getFirst().longValue();
            String second = pairLIZ.getSecond();
            event.put("traffic_from_last", jLongValue2);
            event.put("traffic_cause_from_last", second);
            c906650Zam.LJ(event);
        }
        C906680Zap c906680Zap = this.LIZJ;
        if (c906680Zap != null) {
            String str = "";
            Object objOpt = event.opt("event_key");
            if (objOpt != null) {
                if (Intrinsics.areEqual(objOpt, "decode_stall")) {
                    str = "decode_stall";
                } else if (Intrinsics.areEqual(objOpt, "demux_stall")) {
                    str = "demux_stall";
                } else if (Intrinsics.areEqual(objOpt, "render_stall")) {
                    Object obj = event.get("type");
                    if (Intrinsics.areEqual(obj, UGCMonitor.TYPE_VIDEO)) {
                        str = "video_render_stall";
                    } else if (Intrinsics.areEqual(obj, "audio")) {
                        str = "audio_render_stall";
                    }
                } else {
                    return;
                }
            }
            if (str.length() > 0) {
                Object systemService = null;
                if (1 != 0) {
                    int i = c906680Zap.LIZIZ + 1;
                    c906680Zap.LIZIZ = i;
                    if (i % c906680Zap.LIZLLL.LIZ() == 0 && (iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService()) != null) {
                        synchronized (C435350GvS.LIZ) {
                            Context context = iLivePlayerHostServiceHostService.context();
                            if (!C435350GvS.LIZIZ) {
                                if (context != null) {
                                    systemService = context.getSystemService("activity");
                                }
                                if ((systemService instanceof ActivityManager) && (activityManager = (ActivityManager) systemService) != null) {
                                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                    activityManager.getMemoryInfo(memoryInfo);
                                    C435350GvS.LIZJ = memoryInfo.totalMem / 1024;
                                    C435350GvS.LIZIZ = true;
                                }
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Map<String, Long> pssInfo = iLivePlayerHostServiceHostService.getPssInfo(false, false);
                            long jLongValue3 = -1;
                            if (pssInfo != null) {
                                Long l = pssInfo.get("mem_pss_total");
                                if (l != null && l.longValue() > 0) {
                                    jLongValue = l.longValue() / 1024;
                                } else {
                                    jLongValue = -1;
                                }
                                Long l2 = pssInfo.get("mem_pss_dalvik");
                                if (l2 != null && l2.longValue() > 0) {
                                    jLongValue3 = l2.longValue() / 1024;
                                }
                                j = jLongValue3;
                                jLongValue3 = jLongValue;
                            } else {
                                j = -1;
                            }
                            linkedHashMap.put("total_pss_kb", String.valueOf(jLongValue3));
                            linkedHashMap.put("dalvik_pss_kb", String.valueOf(j));
                            linkedHashMap.put("total_ram_size_kb", String.valueOf(C435350GvS.LIZJ));
                            if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                                Map<String, Double> cpuRateAndSpeed = iLivePlayerHostServiceHostService.getCpuRateAndSpeed(applicationContext, false);
                                if (cpuRateAndSpeed == null || (d2 = cpuRateAndSpeed.get("cpu_rate")) == null || (string = d2.toString()) == null) {
                                    string = "-2";
                                }
                                linkedHashMap.put("cpu_rate", string);
                                if (cpuRateAndSpeed == null || (d = cpuRateAndSpeed.get("cpu_speed")) == null || (string2 = d.toString()) == null) {
                                    string2 = "-2";
                                }
                                linkedHashMap.put("cpu_speed_rate", string2);
                            }
                            linkedHashMap.put("screen_height", String.valueOf(C0ZP9.LIZLLL()));
                            linkedHashMap.put("screen_width", String.valueOf(C0ZP9.LJ()));
                        }
                    }
                }
            }
        }
    }

    public final void LIZLLL(String exceptionName, String exceptionReason, Map<String, String> map) {
        LivePlayerSpmLogger livePlayerSpmLogger;
        C905730ZYi c905730ZYi;
        LivePlayerAppLogger livePlayerAppLogger;
        LivePlayerVqosLogger livePlayerVqosLogger;
        C905790ZYo c905790ZYo;
        Intrinsics.checkNotNullParameter(exceptionName, "exceptionName");
        Intrinsics.checkNotNullParameter(exceptionReason, "exceptionReason");
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("exception_type", exceptionName);
        map2.put("exception_reason", exceptionReason);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        C905720ZYh livePlayerLogger$live_player_impl_release = this.LIZ.getLivePlayerLogger$live_player_impl_release();
        if (livePlayerLogger$live_player_impl_release != null && (c905790ZYo = livePlayerLogger$live_player_impl_release.LJFF) != null) {
            c905790ZYo.LJIIIZ(false, map2);
        }
        map2.put("pull_duration", String.valueOf(C435350GvS.LIZ(this.LJI, System.currentTimeMillis())));
        map2.put("live_event_info", C0ZZ2.LJFF(this.LIZ.hashCode()));
        C903550ZPy.LJ(0L, false, false, new ALambdaS547S0200000_22(this, (LivePlayerExceptionLogger) map2, (HashMap<String, String>) 106), 7);
        SimpleDateFormat simpleDateFormat = C906930ZbE.LIZ;
        JSONObject jSONObject = new JSONObject();
        for (String str : map2.keySet()) {
            jSONObject.put(str, map2.get(str));
        }
        C905720ZYh livePlayerLogger$live_player_impl_release2 = this.LIZ.getLivePlayerLogger$live_player_impl_release();
        if (livePlayerLogger$live_player_impl_release2 != null && (livePlayerVqosLogger = livePlayerLogger$live_player_impl_release2.LIZIZ) != null) {
            livePlayerVqosLogger.LIZLLL(this.LJFF, null, jSONObject);
        }
        C905720ZYh livePlayerLogger$live_player_impl_release3 = this.LIZ.getLivePlayerLogger$live_player_impl_release();
        if (livePlayerLogger$live_player_impl_release3 != null && (livePlayerAppLogger = livePlayerLogger$live_player_impl_release3.LIZ) != null) {
            livePlayerAppLogger.LJIIIIZZ("live_player_exception", map2, null);
        }
        if (((C0ZZL) LivePlayerService.INSTANCE.getConfig(C0ZZL.class)).LIZ()) {
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("exception_type", exceptionName), TuplesKt.to("exception_reason", exceptionReason));
            C905720ZYh livePlayerLogger$live_player_impl_release4 = this.LIZ.getLivePlayerLogger$live_player_impl_release();
            if (livePlayerLogger$live_player_impl_release4 != null && (c905730ZYi = livePlayerLogger$live_player_impl_release4.LJ) != null) {
                c905730ZYi.LJIILJJIL("ttlive_live_player_exception", mapMapOf, jSONObject);
            }
        }
        C905720ZYh livePlayerLogger$live_player_impl_release5 = this.LIZ.getLivePlayerLogger$live_player_impl_release();
        if (livePlayerLogger$live_player_impl_release5 != null && (livePlayerSpmLogger = livePlayerLogger$live_player_impl_release5.LIZJ) != null) {
            livePlayerSpmLogger.logPlayerException(O.C("[Exception Occurred]: ", exceptionName), map2);
        }
        this.LJII.put(exceptionName, "true");
        HashMap<String, String> map3 = this.LJII;
        new StringBuilder();
        map3.put(O.C(exceptionName, "_reason"), exceptionReason);
    }
}
