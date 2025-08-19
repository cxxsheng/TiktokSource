package com.bytedance.live.livelink.kmp.impl.base.rtc;

import X.C0P1F;
import X.C0P1M;
import X.C0P2J;
import X.C0P2L;
import X.C0P2M;
import X.C0P2N;
import X.C0P35;
import X.C0P3F;
import X.C0P5E;
import X.C0P9S;
import X.C470810IRo;
import X.InterfaceC642090P0i;
import X.InterfaceC642410P1o;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.api.base.rtc.Env;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class CommonRTCEngineManager implements InterfaceC642090P0i {
    public final InterfaceC642470P1u LIZ;
    public final Map<String, InterfaceC642410P1o> LIZIZ;

    public final void LIZJ() {
        C0P3F c0p3fLJIJI = this.LIZ.LJIJI();
        if (c0p3fLJIJI != null) {
            c0p3fLJIJI.LIZIZ(0L, "CommonRTCEngineManager- release", new ALambdaS846S0100000_15(this, 516));
        }
    }

    @Override // X.InterfaceC642090P0i
    public final InterfaceC642410P1o LIZ() {
        if ((!((ConcurrentHashMap) this.LIZIZ).isEmpty()) && ((ConcurrentHashMap) this.LIZIZ).containsKey("myEngineID")) {
            return (InterfaceC642410P1o) ((ConcurrentHashMap) this.LIZIZ).get("myEngineID");
        }
        return null;
    }

    public CommonRTCEngineManager(LiveLinkService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
        this.LIZIZ = new ConcurrentHashMap();
    }

    public final InterfaceC642410P1o LIZIZ(HashMap<String, Object> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (this) {
            if (config.size() == 0) {
                C0P9S.LIZLLL("CommonRTCEngineManager", "config is empty");
                return null;
            }
            InterfaceC642410P1o interfaceC642410P1oLIZ = (InterfaceC642410P1o) ((ConcurrentHashMap) this.LIZIZ).get("myEngineID");
            if (interfaceC642410P1oLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("engine existed ");
                sb.append(interfaceC642410P1oLIZ);
                C0P9S.LIZJ("CommonRTCEngineManager", StringBuilderCache.release(sb));
                return interfaceC642410P1oLIZ;
            }
            try {
                if (config.containsKey("parameters") && (config.get("parameters") instanceof JSONObject)) {
                    Object obj = config.get("parameters");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject{ com.bytedance.revenue.platform.api.core.OrgJson_jvmAndroidSharedKt.JSONObject }");
                    LIZLLL((JSONObject) obj);
                } else {
                    JSONObject jSONObject = new JSONObject();
                    LIZLLL(jSONObject);
                    config.put("parameters", jSONObject);
                }
                C0P9S.LIZJ("CommonRTCEngineManager", "create config " + config);
                interfaceC642410P1oLIZ = C0P2J.LIZ(this.LIZ, config);
                ((ConcurrentHashMap) this.LIZIZ).put("myEngineID", interfaceC642410P1oLIZ);
                C0P9S.LIZJ("CommonRTCEngineManager", "created engine " + interfaceC642410P1oLIZ + ' ' + this.LIZIZ);
                InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
                if (interfaceC642540P2bLJIILL != null) {
                    interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_ENGINE_MANAGER, C0P5E.LIZIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("rtcEngine", interfaceC642410P1oLIZ))));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.rt.CommonRTCEngineManager", "c", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createEngineException ");
                sb2.append(e);
                C0P9S.LIZIZ("CommonRTCEngineManager", StringBuilderCache.release(sb2));
            }
            return interfaceC642410P1oLIZ;
        }
    }

    public final void LIZLLL(JSONObject jSONObject) throws JSONException {
        Env env;
        String str;
        C0P2N c0p2n;
        C0P2M c0p2m;
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ != null) {
            String strLJIIIIZZ = c0p1mLIZ.LJIIIIZZ();
            String str2 = null;
            if ((!StringsKt__StringsKt.isBlank(strLJIIIIZZ)) && strLJIIIIZZ != null) {
                jSONObject.put("rtc.ab_label", strLJIIIIZZ);
                boolean zLIZ = C470810IRo.LIZ(strLJIIIIZZ, "rtc_ab_android_client_mixer_setup_program_v2", "rtc_enable_client_mixer_setup_program_v2", true);
                boolean zLIZ2 = C470810IRo.LIZ(strLJIIIIZZ, "rtc_ab_server_mix_switch_opt", "rtc_enable_server_mix_switch_opt", false);
                jSONObject.put("rtc_enable_client_mixer_setup_program_v2", zLIZ);
                jSONObject.put("rtc.rtc_enable_server_mix_switch_opt", zLIZ2);
                if (C470810IRo.LIZ(strLJIIIIZZ, "rtc_ab_close_pitch_vad", "rtc_close_pitch_vad", false)) {
                    jSONObject.put("rtc.audio_enable_pitch_vad", false);
                }
                if (C470810IRo.LIZ(strLJIIIIZZ, "rtc_ab_rtc_local_persistent_cache", "enable_file_cache", false)) {
                    jSONObject.put("rtc.persistent_cache_config", new JSONObject("{\"enable_file_cache\":true,\"file_path\":\"persistent_cache.json\"}"));
                }
            }
            Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "rtcEnv");
            if (!(objLIZ instanceof Env) || (env = (Env) objLIZ) == null) {
                env = c0p1mLIZ.LJJJI;
            }
            jSONObject.put("rtc.env", env.ordinal());
            Object objLIZ2 = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "deviceId");
            if (!(objLIZ2 instanceof String) || objLIZ2 == null) {
                objLIZ2 = c0p1mLIZ.LJIILLIIL;
            }
            jSONObject.put("rtc.device_id", objLIZ2);
            jSONObject.put("rtc.audio_mode_strategy", new JSONObject("{\"Default\":1,\"ChatRoom\":1,\"GameStreaming\":1,\"Chorus\":1}"));
            Object objLIZ3 = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "bizChannelId");
            if (!(objLIZ3 instanceof String) || (str = (String) objLIZ3) == null) {
                str = c0p1mLIZ.LJIIIZ;
            }
            if (!StringsKt__StringsKt.isBlank(str)) {
                Object objLIZ4 = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "bizChannelId");
                if (!(objLIZ4 instanceof String) || objLIZ4 == null) {
                    objLIZ4 = c0p1mLIZ.LJIIIZ;
                }
                jSONObject.put("rtc.access_group_id", objLIZ4);
            } else {
                C0P35 c0p35LIZJ = this.LIZ.LIZJ();
                if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c0p2m = c0p2n.LIZJ) != null) {
                    str2 = c0p2m.LIZIZ;
                }
                String strValueOf = String.valueOf(str2);
                if ((!StringsKt__StringsKt.isBlank(strValueOf)) && strValueOf != null) {
                    jSONObject.put("rtc.access_group_id", strValueOf);
                }
            }
            Object objLIZ5 = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "appId");
            if (!(objLIZ5 instanceof String) || objLIZ5 == null) {
                objLIZ5 = c0p1mLIZ.LJIJ;
            }
            jSONObject.put("rtc.aid", objLIZ5);
            JSONObject jSONObject2 = new JSONObject();
            Object objLIZ6 = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "appVersion");
            if (!(objLIZ6 instanceof String) || objLIZ6 == null) {
                objLIZ6 = c0p1mLIZ.LJIJI;
            }
            jSONObject2.put(Constants.EXTRA_KEY_APP_VERSION, objLIZ6);
            Object objLIZ7 = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "appMinVersion");
            if (!(objLIZ7 instanceof String) || objLIZ7 == null) {
                objLIZ7 = c0p1mLIZ.LJIJJ;
            }
            jSONObject2.put("app_min_version", objLIZ7);
            Object objLIZ8 = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "appChannel");
            if (!(objLIZ8 instanceof String) || objLIZ8 == null) {
                objLIZ8 = c0p1mLIZ.LJIIZILJ;
            }
            jSONObject2.put("app_channel", objLIZ8);
            jSONObject.put("rtc.common_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            C0P9S.LIZJ("CommonRTCEngineManager", "setRTCRunningParameters " + jSONObject);
        }
    }
}
