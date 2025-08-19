package com.bytedance.android.livesdk.player;

import X.C0W7E;
import X.C0ZZ2;
import X.C905840ZYt;
import X.InterfaceC905600ZXv;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class LivePlayerSpmLogger implements InterfaceC905600ZXv {
    public static final C905840ZYt Companion = new Object() { // from class: X.0ZYt
    };
    public static final boolean playerLoggerSimplify;
    public static final PlayerOptimizeConfig playerOptimizeConfig;
    public final LivePlayerClient client;
    public final PlayerSpmLoggerConfig spmConfig;

    public final LivePlayerClient getClient() {
        return this.client;
    }

    private final boolean isSimpleLog() {
        return this.spmConfig.getSimpleLog();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ZYt] */
    static {
        PlayerOptimizeConfig playerOptimizeConfig2 = (PlayerOptimizeConfig) LivePlayerService.INSTANCE.getConfig(PlayerOptimizeConfig.class);
        playerOptimizeConfig = playerOptimizeConfig2;
        playerLoggerSimplify = playerOptimizeConfig2.getPlayerLoggerSimplify();
    }

    @Override // X.InterfaceC905600ZXv
    public void logExtraRender(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0ZZ2.LIZJ("ttlive_logger_player_player_extra_render", msg);
    }

    public LivePlayerSpmLogger(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
        this.spmConfig = (PlayerSpmLoggerConfig) LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class);
    }

    @Override // X.InterfaceC905600ZXv
    public void logAudio(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        reportSpm("a100.b9000.a700", msg, "player_player_audio", null, true);
    }

    @Override // X.InterfaceC905600ZXv
    public void logCallStack(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((PlayerConfig) LivePlayerService.INSTANCE.getConfig(PlayerConfig.class)).getPrintCallStack()) {
            String stackTraceString = Log.getStackTraceString(new Throwable());
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msg);
            sb.append(" call stacktrace : ");
            sb.append(stackTraceString);
            logPlayerClient(StringBuilderCache.release(sb), null, true, "");
        }
    }

    @Override // X.InterfaceC905600ZXv
    public void logLivePlayer(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.spmConfig.getLogTTLivePlayer()) {
            reportSpm("a100.b9000.a1200", msg, "player_live_player_sdk", null, false);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(" -- client_code@");
        sb.append(this.client.hashCode());
        C0ZZ2.LIZJ("ttlive_player_sdk", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC905600ZXv
    public void logPlayerClientEventHub(String msg, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        reportSpm("a100.b9000.a300", msg, "player_event_hub", map, true);
    }

    @Override // X.InterfaceC905600ZXv
    public void logPlayerException(String msg, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        reportSpm("a100.b9000.a1000", msg, "player_player_exception", map, false);
    }

    @Override // X.InterfaceC905600ZXv
    public void logPlayerMonitor(String msg, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        reportSpm("a100.b9000.a900", msg, "player_player_monitor", map, true);
    }

    @Override // X.InterfaceC905600ZXv
    public void logPlayerMute(String msg, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        reportSpm("a100.b9000.a600", msg, "player_player_client_mute", map, true);
    }

    @Override // X.InterfaceC905600ZXv
    public void logPlayerWidget(String msg, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        reportSpm("a100.b9000.a500", msg, "player_player_widget", map, true);
    }

    @Override // X.InterfaceC905600ZXv
    public void logLifeCycle(String msg, HashMap<String, Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        reportSpm("a100.b9000.a200", msg, "player_lifecycle", map, z);
    }

    @Override // X.InterfaceC905600ZXv
    public void logPlayerView(String msg, HashMap<String, Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        reportSpm("a100.b9000.a400", msg, "player_player_view", map, z);
    }

    @Override // X.InterfaceC905600ZXv
    public void logPlayerClient(String msg, HashMap<String, Object> map, boolean z, String subTag) {
        String strRelease;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player_player_client");
        if (subTag.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('_');
            sb2.append(subTag);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        reportSpm("a100.b9000.a600", msg, StringBuilderCache.release(sb), map, z);
    }

    private final void reportSpm(final String str, final String str2, final String str3, final HashMap<String, Object> map, final boolean z) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ThreadMethodProxy.currentThread().getName());
            sb.append(':');
            sb.append(ThreadMethodProxy.currentThread().getId());
            final String strRelease = StringBuilderCache.release(sb);
            if (map != null) {
                map.put("thread", strRelease);
            }
            try {
                if (this.spmConfig.getAsyncLog()) {
                    if (playerOptimizeConfig.getUseHandlerThreadLogger()) {
                        if (C0W7E.LIZJ == null) {
                            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("spm_logger_thread");
                            C0W7E.LIZIZ = pthreadHandlerThreadV2;
                            ThreadMethodProxy.start(pthreadHandlerThreadV2);
                            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = C0W7E.LIZIZ;
                            Intrinsics.checkNotNull(pthreadHandlerThreadV22);
                            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV22.getLooper());
                            QmiHandler.setName2(transmitHandler, "LivePlayerSpmLogger_reportSpm_workHandler");
                            C0W7E.LIZJ = transmitHandler;
                        }
                        TransmitHandler transmitHandler2 = C0W7E.LIZJ;
                        if (transmitHandler2 != null) {
                            transmitHandler2.post(new Runnable() { // from class: X.0Zb1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.innerReportSpm(str, str2, str3, map, strRelease, z);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    C0W7E.LIZ.submit(new Runnable() { // from class: X.0Zb2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.innerReportSpm(str, str2, str3, map, strRelease, z);
                        }
                    });
                    return;
                }
                innerReportSpm(str, str2, str3, map, strRelease, z);
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv314", "rspm", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void innerReportSpm(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.util.HashMap<java.lang.String, java.lang.Object> r12, java.lang.String r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerSpmLogger.innerReportSpm(java.lang.String, java.lang.String, java.lang.String, java.util.HashMap, java.lang.String, boolean):void");
    }
}
