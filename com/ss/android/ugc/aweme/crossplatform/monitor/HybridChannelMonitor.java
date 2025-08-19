package com.ss.android.ugc.aweme.crossplatform.monitor;

import X.C1512960pMh;
import X.C1551030qM6;
import com.ss.android.ugc.aweme.global.config.settings.pojo.HybridMonitorConfig;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class HybridChannelMonitor {
    public static final Lazy<HybridChannelMonitor> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(304));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    public final ConcurrentHashMap<String, C1551030qM6> LIZIZ = new ConcurrentHashMap<>();
    public final Set<String> LIZJ = SetsKt__SetsKt.mutableSetOf("rn_base_android", "fe_lynx_main_search_transfer");

    public final C1551030qM6 LIZ(String str) {
        C1551030qM6 c1551030qM6 = this.LIZIZ.get(str);
        if (c1551030qM6 == null) {
            C1551030qM6 c1551030qM62 = new C1551030qM6();
            this.LIZIZ.put(str, c1551030qM62);
            return c1551030qM62;
        }
        return c1551030qM6;
    }

    public final boolean LIZIZ(String str) {
        List<String> geckoChannelMonitorWhitelist;
        Lazy<MonitorSessionManager> lazy = MonitorSessionManager.LJII;
        C1512960pMh.LIZ().getClass();
        HybridMonitorConfig hybridMonitorConfigLIZIZ = MonitorSessionManager.LIZIZ();
        if (hybridMonitorConfigLIZIZ != null && (geckoChannelMonitorWhitelist = hybridMonitorConfigLIZIZ.getGeckoChannelMonitorWhitelist()) != null && !geckoChannelMonitorWhitelist.isEmpty()) {
            return geckoChannelMonitorWhitelist.contains(str);
        }
        return this.LIZJ.contains(str);
    }

    public final void LIZJ(String str, Throwable th, boolean z) throws JSONException {
        String message;
        if (!LIZIZ(str)) {
            return;
        }
        Lazy<MonitorSessionManager> lazy = MonitorSessionManager.LJII;
        MonitorSessionManager monitorSessionManagerLIZ = C1512960pMh.LIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("gecko_channel", str);
        jSONObject.put("success", String.valueOf(z));
        if (th != null && (message = th.getMessage()) != null) {
            jSONObject.put("exception_msg", message);
        }
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        jSONObject2.put("cold_start_to_activate_end_interval", jCurrentTimeMillis - ((Number) this.LIZ.getValue()).longValue());
        Long lValueOf = Long.valueOf(LIZ(str).LIZ);
        if (lValueOf.longValue() > 0) {
            jSONObject2.put("activate_interval", jCurrentTimeMillis - lValueOf.longValue());
        }
        MonitorSessionManager.LJ(monitorSessionManagerLIZ, "on_activate", jSONObject, jSONObject2);
    }

    public final void LIZLLL(String str, Throwable th, boolean z) throws JSONException {
        String message;
        if (!LIZIZ(str)) {
            return;
        }
        LIZ(str);
        Lazy<MonitorSessionManager> lazy = MonitorSessionManager.LJII;
        MonitorSessionManager monitorSessionManagerLIZ = C1512960pMh.LIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("gecko_channel", str);
        jSONObject.put("success", String.valueOf(z));
        if (th != null && (message = th.getMessage()) != null) {
            jSONObject.put("exception_msg", message);
        }
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        jSONObject2.put("cold_start_to_download_end_interval", jCurrentTimeMillis - ((Number) this.LIZ.getValue()).longValue());
        Long lValueOf = Long.valueOf(LIZ(str).LIZ);
        if (lValueOf.longValue() > 0) {
            jSONObject2.put("download_interval", jCurrentTimeMillis - lValueOf.longValue());
        }
        MonitorSessionManager.LJ(monitorSessionManagerLIZ, "on_download", jSONObject, jSONObject2);
    }
}
