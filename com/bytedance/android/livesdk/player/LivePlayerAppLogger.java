package com.bytedance.android.livesdk.player;

import X.C0ZY7;
import X.C0ZYE;
import X.C0ZYY;
import X.C905610ZXw;
import X.C905690ZYe;
import X.C905720ZYh;
import X.C905790ZYo;
import X.C906950ZbG;
import X.C907790Zcc;
import X.C908700Ze5;
import X.InterfaceC903910ZRi;
import Y.AObjectS160S0100000_22;
import android.text.TextUtils;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.player.resolution.PlayerResolution;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePlayerAppLogger extends C0ZY7 implements InterfaceC903910ZRi {
    public static final /* synthetic */ int i = 0;
    public final LivePlayerClient a;
    public volatile long b;
    public final ConcurrentHashMap<String, String> c;
    public final ConcurrentHashMap<String, String> d;
    public final Lazy e;
    public final AObjectS160S0100000_22 f;
    public final AObjectS160S0100000_22 g;
    public final AObjectS160S0100000_22 h;

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void LJII() {
        this.h.LIZ$0(Boolean.TRUE);
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onRelease() {
        AObjectS160S0100000_22 aObjectS160S0100000_22 = this.g;
        Boolean bool = Boolean.TRUE;
        aObjectS160S0100000_22.getClass();
        if (bool != null && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
            ((LivePlayerAppLogger) aObjectS160S0100000_22.l0).LJIILIIL();
        }
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onStop() {
        AObjectS160S0100000_22 aObjectS160S0100000_22 = this.f;
        Boolean bool = Boolean.TRUE;
        aObjectS160S0100000_22.getClass();
        if (bool != null && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
            ((LivePlayerAppLogger) aObjectS160S0100000_22.l0).LJIILIIL();
        }
    }

    public final void LJIILIIL() {
        C905610ZXw costTracer;
        C905790ZYo c905790ZYo;
        if (this.b == 0) {
            return;
        }
        if (new Random().nextInt(100) < ((C0ZYY) this.e.getValue()).LIZIZ() && (costTracer = this.a.getCostTracer()) != null) {
            HashMap map = new HashMap();
            Collection<C0ZYE> collectionValues = costTracer.LIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (C0ZYE c0zye : collectionValues) {
                map.put(c0zye.LIZ, String.valueOf(c0zye.LIZLLL));
            }
            if (!costTracer.LIZIZ.isEmpty()) {
                int size = costTracer.LIZIZ.size();
                Collection<C0ZYE> collectionValues2 = costTracer.LIZIZ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                String str = "undefined";
                long j = 0;
                long j2 = 0;
                for (C0ZYE c0zye2 : collectionValues2) {
                    long j3 = c0zye2.LIZLLL;
                    j += j3;
                    if (j3 > j2) {
                        str = c0zye2.LIZ;
                        j2 = j3;
                    }
                }
                map.put("sei_handle_count", String.valueOf(size));
                map.put("sei_avg_handle_cost", String.valueOf((j * 1.0f) / size));
                map.put("sei_max_handle_cost", str);
            }
            C905720ZYh livePlayerLogger$live_player_impl_release = this.a.getLivePlayerLogger$live_player_impl_release();
            if (livePlayerLogger$live_player_impl_release != null && (c905790ZYo = livePlayerLogger$live_player_impl_release.LJFF) != null) {
                map.putAll(c905790ZYo.LJFF());
            }
            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
            if (iLivePlayerHostServiceHostService != null) {
                iLivePlayerHostServiceHostService.teaLog("live_player_performance", map);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("vr_fov", String.valueOf(this.a.getVRFov()));
        if (!this.c.isEmpty()) {
            linkedHashMap.putAll(this.c);
        }
        this.a.assembleVolumeParams("ttliveplayer_player_end", linkedHashMap);
        LJIIIIZZ("live_player_play_end", linkedHashMap, new ALambdaS906S0100000_22(this, 245));
        this.a.logEnd();
        this.b = 0L;
    }

    @Override // X.InterfaceC903910ZRi
    public final void LJI(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.c.putAll(params);
    }

    @Override // X.InterfaceC903910ZRi
    public final void LJIIL(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!params.isEmpty()) {
            for (Map.Entry<String, String> entry : params.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null) {
                    if (value == null) {
                        value = "";
                    }
                    linkedHashMap.put(key, value);
                }
            }
            this.d.putAll(linkedHashMap);
        }
    }

    public LivePlayerAppLogger(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = client;
        this.c = new ConcurrentHashMap<>();
        this.d = new ConcurrentHashMap<>();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(517));
        this.f = new AObjectS160S0100000_22(this, 115);
        this.g = new AObjectS160S0100000_22(this, 113);
        this.h = new AObjectS160S0100000_22(this, 114);
    }

    @Override // X.InterfaceC903910ZRi
    public final void LJIIIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.c.put(key, value);
    }

    @Override // X.InterfaceC903910ZRi
    public final void LJIIIIZZ(final String eventName, Map<String, String> map, final Function1<? super Map<String, String>, Unit> function1) {
        C905790ZYo c905790ZYo;
        HashMap<String, String> map2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        C905720ZYh livePlayerLogger$live_player_impl_release = this.a.getLivePlayerLogger$live_player_impl_release();
        if (livePlayerLogger$live_player_impl_release != null && (c905790ZYo = livePlayerLogger$live_player_impl_release.LJFF) != null) {
            linkedHashMap.putAll(c905790ZYo.LJII());
            linkedHashMap.putAll(c905790ZYo.LIZ());
            if (Intrinsics.areEqual(eventName, "live_player_play_end") || Intrinsics.areEqual(eventName, "live_player_exception")) {
                linkedHashMap.putAll(c905790ZYo.LJIIJ(this.b));
                linkedHashMap.putAll(this.c);
                LivePlayerExceptionLogger livePlayerExceptionLogger = this.a.getLivePlayerLogger$live_player_impl_release().LIZLLL;
                if (livePlayerExceptionLogger != null && (map2 = livePlayerExceptionLogger.LJII) != null && (!map2.isEmpty())) {
                    linkedHashMap.putAll(map2);
                }
            }
            if (Intrinsics.areEqual(eventName, "live_player_play_start")) {
                linkedHashMap.putAll(this.d);
            }
        }
        PlayerOptimizeConfig playerOptimizeConfig = (PlayerOptimizeConfig) LivePlayerService.INSTANCE.getConfig(PlayerOptimizeConfig.class);
        if (playerOptimizeConfig.getAssembleNQEParams()) {
            JSONObject jSONObjectLIZ = C908700Ze5.LIZ();
            Iterator<String> itKeys = jSONObjectLIZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(jSONObjectLIZ.optString(next))) {
                    next.toString();
                    linkedHashMap.put(next, jSONObjectLIZ.optString(next));
                }
            }
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (playerOptimizeConfig.getAsyncSendAppLog()) {
            C906950ZbG.LJI().LIZ(new Callable<Boolean>(eventName, linkedHashMap, function1) { // from class: X.0ZRm
                public final String a;
                public final Map<String, String> b;
                public final Function1<Map<String, String>, Unit> c;

                @Override // java.util.concurrent.Callable
                public final Boolean call() {
                    ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
                    if (iLivePlayerHostServiceHostService != null) {
                        iLivePlayerHostServiceHostService.teaLog(this.a, this.b);
                    }
                    Function1<Map<String, String>, Unit> function12 = this.c;
                    if (function12 != null) {
                        function12.invoke(this.b);
                    }
                    return Boolean.TRUE;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(linkedHashMap, "params");
                    this.a = eventName;
                    this.b = linkedHashMap;
                    this.c = function1;
                }
            });
            return;
        }
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            iLivePlayerHostServiceHostService.teaLog(eventName, linkedHashMap);
        }
        if (function1 == null) {
            return;
        }
        function1.invoke(linkedHashMap);
    }

    @Override // X.InterfaceC903910ZRi
    public final void LJIIJJI(String oldResolution, String newResolution, String reason, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(oldResolution, "oldResolution");
        Intrinsics.checkNotNullParameter(newResolution, "newResolution");
        Intrinsics.checkNotNullParameter(reason, "reason");
        HashMap map2 = new HashMap();
        C905690ZYe c905690ZYe = PlayerResolution.LIZ;
        map2.put("old_resolution_level", String.valueOf(C907790Zcc.LIZ(oldResolution).LIZJ));
        map2.put("old_resolution_name", C907790Zcc.LIZ(oldResolution).LIZ);
        map2.put("old_resolution_sdkkey", oldResolution);
        map2.put("new_resolution_level", String.valueOf(C907790Zcc.LIZ(newResolution).LIZJ));
        map2.put("new_resolution_name", C907790Zcc.LIZ(newResolution).LIZ);
        map2.put("new_resolution_sdkkey", newResolution);
        map2.put("change_strategy", reason);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null) {
                    if (value == null) {
                        value = "";
                    }
                    map2.put(key, value);
                }
            }
        }
        HashMap map3 = new HashMap();
        map3.put("state_change_type", "resolution_change");
        map3.putAll(map2);
        LJIIIIZZ("ttliveplayer_state_change", map3, null);
        IPlayerLogger iPlayerLoggerLogger = this.a.logger();
        if (iPlayerLoggerLogger != null) {
            HashMap<String, Object> map4 = new HashMap<>();
            map4.put("state_change_info", map3.toString());
            iPlayerLoggerLogger.logLifeCycle("report ttliveplayer_state_change", map4, true);
        }
    }
}
