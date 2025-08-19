package com.bytedance.android.livesdk.player.monitor;

import X.C0ZZB;
import X.C905720ZYh;
import X.C905790ZYo;
import X.C906910ZbC;
import X.C906920ZbD;
import X.InterfaceC908060Zd3;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePlayerVqosLogger implements InterfaceC908060Zd3 {
    public static final Lazy<C906910ZbC> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(548));
    public static final Map<String, Long> LIZLLL;
    public final WeakReference<LivePlayerClient> LIZ;
    public final SimpleDateFormat LIZIZ;

    @Override // X.InterfaceC908060Zd3
    public final void markStart() {
        C0ZZB.LIZ().markStart();
    }

    @Override // X.InterfaceC908060Zd3
    public final void resetMark() {
        C0ZZB.LIZ().resetMark();
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("playing", 1L);
        linkedHashMap.put("recved_spspps", 2L);
        linkedHashMap.put("play_stop", 4L);
        linkedHashMap.put("start_play", 8L);
        linkedHashMap.put("first_frame", 4096L);
        linkedHashMap.put("prepare_result", 16L);
        linkedHashMap.put("stream_abnormal", 32L);
        linkedHashMap.put("session_stop", 64L);
        linkedHashMap.put("decode_stall", 128L);
        linkedHashMap.put("render_stall", 8192L);
        linkedHashMap.put("link", 256L);
        linkedHashMap.put("demux_stall", 512L);
        linkedHashMap.put("retry", 1024L);
        linkedHashMap.put("play_error", 2048L);
        linkedHashMap.put("rtm_session_stop", 16384L);
        LIZLLL = linkedHashMap;
    }

    @Override // X.InterfaceC908060Zd3
    public final void LIZ(JSONObject jSONObject) {
        C0ZZB.LIZ().LIZ(jSONObject);
    }

    public LivePlayerVqosLogger(WeakReference<LivePlayerClient> client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = client;
        this.LIZIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS");
    }

    public static String LIZJ(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "livesdk_", false, 2, null)) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC908060Zd3
    public final void LIZIZ(String str, JSONObject jSONObject) {
        C0ZZB.LIZ().LIZIZ(str, jSONObject);
    }

    public final void LIZLLL(String msg, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String str;
        LivePlayerClient livePlayerClient;
        C905720ZYh livePlayerLogger$live_player_impl_release;
        C905790ZYo c905790ZYo;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C906920ZbD c906920ZbD = new C906920ZbD(msg);
        if (jSONObject != null || ((livePlayerClient = this.LIZ.get()) != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (c905790ZYo = livePlayerLogger$live_player_impl_release.LJFF) != null && (jSONObject = c905790ZYo.LJIIIIZZ()) != null)) {
            jSONObject.put("event_key", LIZJ(msg));
            Date date = c906920ZbD.LIZ;
            if (date == null || (str = this.LIZIZ.format(date)) == null) {
                str = "error time";
            }
            jSONObject.put("livesdk_time", str);
            jSONObject.put("livesdk_log_level", c906920ZbD.LIZIZ);
            String strOptString = jSONObject.optString("stream_play_url");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                jSONObject.put("cdn_play_url", strOptString);
            }
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next));
                }
            }
            HashMap<String, Object> map = c906920ZbD.LIZJ;
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(LIZJ(entry.getKey()), LIZJ(entry.getValue().toString()));
                }
            }
            LIZIZ("live_client_monitor_log", jSONObject);
        }
    }
}
