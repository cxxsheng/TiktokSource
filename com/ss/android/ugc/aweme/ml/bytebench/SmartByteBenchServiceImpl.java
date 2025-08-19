package com.ss.android.ugc.aweme.ml.bytebench;

import X.C03W1;
import X.C19948512ue;
import X.C199926134f;
import X.InterfaceC19936012sd;
import Y.ACallableS427S0100000_40;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.api.SmartByteBenchService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartByteBenchServiceImpl implements SmartByteBenchService, InterfaceC19936012sd {
    public static volatile SmartByteBenchServiceImpl f;
    public boolean b;
    public boolean d;
    public boolean e;
    public final ConcurrentHashMap<String, Object> a = new ConcurrentHashMap<>();
    public final String c = "cl_bytebench_";

    public static SmartByteBenchServiceImpl LIZ() {
        if (f == null) {
            synchronized (SmartByteBenchServiceImpl.class) {
                if (f == null) {
                    f = new SmartByteBenchServiceImpl();
                }
            }
        }
        return f;
    }

    public final void LIZIZ() {
        IVEPluginService iVEPluginServiceVePluginService;
        System.currentTimeMillis();
        Bundle bundle = new Bundle();
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iVEPluginServiceVePluginService = orNull.vePluginService()) != null) {
            iVEPluginServiceVePluginService.setByteBenchScoreParams(bundle);
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = this.a;
        Object objValueOf = bundle.get("cpu_score");
        if (objValueOf == null) {
            objValueOf = Float.valueOf(0.0f);
        }
        concurrentHashMap.put("cpu_score", objValueOf);
        ConcurrentHashMap<String, Object> concurrentHashMap2 = this.a;
        Object objValueOf2 = bundle.get("gpu_score");
        if (objValueOf2 == null) {
            objValueOf2 = Float.valueOf(0.0f);
        }
        concurrentHashMap2.put("gpu_score", objValueOf2);
        ConcurrentHashMap<String, Object> concurrentHashMap3 = this.a;
        Object objValueOf3 = bundle.get("memory_score");
        if (objValueOf3 == null) {
            objValueOf3 = Float.valueOf(0.0f);
        }
        concurrentHashMap3.put("memory_score", objValueOf3);
        ConcurrentHashMap<String, Object> concurrentHashMap4 = this.a;
        Object objValueOf4 = bundle.get("video_score");
        if (objValueOf4 == null) {
            objValueOf4 = Float.valueOf(0.0f);
        }
        concurrentHashMap4.put("video_score", objValueOf4);
        ConcurrentHashMap<String, Object> concurrentHashMap5 = this.a;
        Object objValueOf5 = bundle.get("io_score");
        if (objValueOf5 == null) {
            objValueOf5 = Float.valueOf(0.0f);
        }
        concurrentHashMap5.put("io_score", objValueOf5);
        ConcurrentHashMap<String, Object> concurrentHashMap6 = this.a;
        Object objValueOf6 = bundle.get("overall_score");
        if (objValueOf6 == null) {
            objValueOf6 = Float.valueOf(0.0f);
        }
        concurrentHashMap6.put("overall_score", objValueOf6);
        ConcurrentHashMap<String, Object> concurrentHashMap7 = this.a;
        Object objValueOf7 = bundle.get("app_launch_scene");
        if (objValueOf7 == null) {
            objValueOf7 = Float.valueOf(0.0f);
        }
        concurrentHashMap7.put("app_launch_scene", objValueOf7);
        ConcurrentHashMap<String, Object> concurrentHashMap8 = this.a;
        Object objValueOf8 = bundle.get("video_play_scene");
        if (objValueOf8 == null) {
            objValueOf8 = Float.valueOf(0.0f);
        }
        concurrentHashMap8.put("video_play_scene", objValueOf8);
        ConcurrentHashMap<String, Object> concurrentHashMap9 = this.a;
        Object objValueOf9 = bundle.get("video_record_scene");
        if (objValueOf9 == null) {
            objValueOf9 = Float.valueOf(0.0f);
        }
        concurrentHashMap9.put("video_record_scene", objValueOf9);
    }

    public final void LIZJ() {
        Number number;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        float fFloatValue6;
        float fFloatValue7;
        float fFloatValue8;
        Number number2;
        Number number3;
        Number number4;
        Number number5;
        Number number6;
        Number number7;
        Number number8;
        Number number9;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append("cpu_score");
        String strRelease = StringBuilderCache.release(sb);
        Object obj = this.a.get("cpu_score");
        if (obj instanceof Number) {
            number = (Number) obj;
        } else {
            number = null;
        }
        float fFloatValue9 = 0.0f;
        if (number != null) {
            fFloatValue = number.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        C199926134f.LJIIJ(strRelease, fFloatValue);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.c);
        sb2.append("gpu_score");
        String strRelease2 = StringBuilderCache.release(sb2);
        Object obj2 = this.a.get("gpu_score");
        if ((obj2 instanceof Number) && (number9 = (Number) obj2) != null) {
            fFloatValue2 = number9.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        C199926134f.LJIIJ(strRelease2, fFloatValue2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.c);
        sb3.append("memory_score");
        String strRelease3 = StringBuilderCache.release(sb3);
        Object obj3 = this.a.get("memory_score");
        if ((obj3 instanceof Number) && (number8 = (Number) obj3) != null) {
            fFloatValue3 = number8.floatValue();
        } else {
            fFloatValue3 = 0.0f;
        }
        C199926134f.LJIIJ(strRelease3, fFloatValue3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.c);
        sb4.append("video_score");
        String strRelease4 = StringBuilderCache.release(sb4);
        Object obj4 = this.a.get("video_score");
        if ((obj4 instanceof Number) && (number7 = (Number) obj4) != null) {
            fFloatValue4 = number7.floatValue();
        } else {
            fFloatValue4 = 0.0f;
        }
        C199926134f.LJIIJ(strRelease4, fFloatValue4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(this.c);
        sb5.append("io_score");
        String strRelease5 = StringBuilderCache.release(sb5);
        Object obj5 = this.a.get("io_score");
        if ((obj5 instanceof Number) && (number6 = (Number) obj5) != null) {
            fFloatValue5 = number6.floatValue();
        } else {
            fFloatValue5 = 0.0f;
        }
        C199926134f.LJIIJ(strRelease5, fFloatValue5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(this.c);
        sb6.append("overall_score");
        String strRelease6 = StringBuilderCache.release(sb6);
        Object obj6 = this.a.get("overall_score");
        if ((obj6 instanceof Number) && (number5 = (Number) obj6) != null) {
            fFloatValue6 = number5.floatValue();
        } else {
            fFloatValue6 = 0.0f;
        }
        C199926134f.LJIIJ(strRelease6, fFloatValue6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(this.c);
        sb7.append("app_launch_scene");
        String strRelease7 = StringBuilderCache.release(sb7);
        Object obj7 = this.a.get("app_launch_scene");
        if ((obj7 instanceof Number) && (number4 = (Number) obj7) != null) {
            fFloatValue7 = number4.floatValue();
        } else {
            fFloatValue7 = 0.0f;
        }
        C199926134f.LJIIJ(strRelease7, fFloatValue7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(this.c);
        sb8.append("video_play_scene");
        String strRelease8 = StringBuilderCache.release(sb8);
        Object obj8 = this.a.get("video_play_scene");
        if ((obj8 instanceof Number) && (number3 = (Number) obj8) != null) {
            fFloatValue8 = number3.floatValue();
        } else {
            fFloatValue8 = 0.0f;
        }
        C199926134f.LJIIJ(strRelease8, fFloatValue8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(this.c);
        sb9.append("video_record_scene");
        String strRelease9 = StringBuilderCache.release(sb9);
        Object obj9 = this.a.get("video_record_scene");
        if ((obj9 instanceof Number) && (number2 = (Number) obj9) != null) {
            fFloatValue9 = number2.floatValue();
        }
        C199926134f.LJIIJ(strRelease9, fFloatValue9);
        C199926134f.LJIIIZ("has_save_score_map", true);
    }

    @Override // com.ss.android.ugc.aweme.feature.api.SmartByteBenchService
    public final Object getByteBenchScore(String key) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        System.currentTimeMillis();
        if (!this.b) {
            Keva kevaLIZJ = C199926134f.LIZJ();
            boolean z2 = false;
            if (kevaLIZJ != null) {
                z = kevaLIZJ.getBoolean("has_save_score_map", false);
            } else {
                z = false;
            }
            if (z) {
                ConcurrentHashMap<String, Object> concurrentHashMap = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.c);
                sb.append("cpu_score");
                concurrentHashMap.put("cpu_score", Float.valueOf(C199926134f.LIZ(StringBuilderCache.release(sb), 0.0f)));
                ConcurrentHashMap<String, Object> concurrentHashMap2 = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.c);
                sb2.append("gpu_score");
                concurrentHashMap2.put("gpu_score", Float.valueOf(C199926134f.LIZ(StringBuilderCache.release(sb2), 0.0f)));
                ConcurrentHashMap<String, Object> concurrentHashMap3 = this.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.c);
                sb3.append("memory_score");
                concurrentHashMap3.put("memory_score", Float.valueOf(C199926134f.LIZ(StringBuilderCache.release(sb3), 0.0f)));
                ConcurrentHashMap<String, Object> concurrentHashMap4 = this.a;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.c);
                sb4.append("video_score");
                concurrentHashMap4.put("video_score", Float.valueOf(C199926134f.LIZ(StringBuilderCache.release(sb4), 0.0f)));
                ConcurrentHashMap<String, Object> concurrentHashMap5 = this.a;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.c);
                sb5.append("io_score");
                concurrentHashMap5.put("io_score", Float.valueOf(C199926134f.LIZ(StringBuilderCache.release(sb5), 0.0f)));
                ConcurrentHashMap<String, Object> concurrentHashMap6 = this.a;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(this.c);
                sb6.append("overall_score");
                concurrentHashMap6.put("overall_score", Float.valueOf(C199926134f.LIZ(StringBuilderCache.release(sb6), 0.0f)));
                ConcurrentHashMap<String, Object> concurrentHashMap7 = this.a;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(this.c);
                sb7.append("app_launch_scene");
                concurrentHashMap7.put("app_launch_scene", Float.valueOf(C199926134f.LIZ(StringBuilderCache.release(sb7), 0.0f)));
                ConcurrentHashMap<String, Object> concurrentHashMap8 = this.a;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(this.c);
                sb8.append("video_play_scene");
                concurrentHashMap8.put("video_play_scene", Float.valueOf(C199926134f.LIZ(StringBuilderCache.release(sb8), 0.0f)));
                ConcurrentHashMap<String, Object> concurrentHashMap9 = this.a;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(this.c);
                sb9.append("video_record_scene");
                concurrentHashMap9.put("video_record_scene", Float.valueOf(C199926134f.LIZ(StringBuilderCache.release(sb9), 0.0f)));
                z2 = true;
            } else {
                LIZIZ();
            }
            this.d = z2;
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("app_background", this);
            this.b = true;
        }
        Object obj = this.a.get(key);
        if (obj == null) {
            return Float.valueOf(0.0f);
        }
        return obj;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background") && AppMonitor.INSTANCE.isAppBackground()) {
            Task.callInBackground(new ACallableS427S0100000_40(this, 29));
        }
    }
}
