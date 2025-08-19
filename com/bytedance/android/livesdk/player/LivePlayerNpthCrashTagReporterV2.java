package com.bytedance.android.livesdk.player;

import X.C0O3X;
import X.C0ZZ2;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePlayerNpthCrashTagReporterV2 {
    public static int LIZ;
    public static boolean LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(522));

    public static void LIZJ(LivePlayerService playerService) {
        Intrinsics.checkNotNullParameter(playerService, "playerService");
        PlayerMonitorConfig playerMonitorConfig = (PlayerMonitorConfig) playerService.getConfig(PlayerMonitorConfig.class);
        if (playerMonitorConfig != null && !playerMonitorConfig.getEnableNpthLoggerV2()) {
            return;
        }
        C0ZZ2.LIZIZ("init npth crash tag report");
        LIZIZ = ((PlayerMonitorConfig) playerService.getConfig(PlayerMonitorConfig.class)).getEnableStreamInfoSlardar();
        playerService.registerPlayerEventObserver((LivePlayerNpthCrashTagReporterV2$playerEventObserver$2$1) LIZJ.getValue());
    }

    public static void LIZLLL(int i) {
        if (i >= 0) {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("active_player_count", String.valueOf(LIZ));
                Npth.addTags(linkedHashMap);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.pl.liv671", "recplacou", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static Map LIZIZ(ILivePlayerClient iLivePlayerClient) {
        String strOptString;
        C0ZZ2.LJII("LivePlayerNpthCrashTagReporterV2", "addStreamInfoTags getStreamInfoParamsMap");
        Intrinsics.checkNotNull(iLivePlayerClient, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.LivePlayerClient");
        JSONObject liveStreamInfoForSlardarReport = ((LivePlayerClient) iLivePlayerClient).getLiveStreamInfoForSlardarReport();
        if (liveStreamInfoForSlardarReport == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = liveStreamInfoForSlardarReport.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live_stream_");
            sb.append(next);
            String strRelease = StringBuilderCache.release(sb);
            if (liveStreamInfoForSlardarReport.get(next) instanceof String) {
                strOptString = liveStreamInfoForSlardarReport.optString(next);
            } else {
                strOptString = "";
            }
            linkedHashMap.put(strRelease, strOptString);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addStreamInfoTags ");
        sb2.append(linkedHashMap);
        C0ZZ2.LJII("LivePlayerNpthCrashTagReporterV2", StringBuilderCache.release(sb2));
        return linkedHashMap;
    }

    public static void LIZ(ILivePlayerClient iLivePlayerClient, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addStreamInfoTags ");
        sb.append(str);
        C0ZZ2.LJII("LivePlayerNpthCrashTagReporterV2", StringBuilderCache.release(sb));
        Map mapLIZIZ = LIZIZ(iLivePlayerClient);
        if (mapLIZIZ == null) {
            return;
        }
        C0O3X.LIZIZ(iLivePlayerClient.hashCode(), mapLIZIZ);
    }
}
