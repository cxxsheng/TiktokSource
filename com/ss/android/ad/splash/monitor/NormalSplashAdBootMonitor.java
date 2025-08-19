package com.ss.android.ad.splash.monitor;

import X.C18U7;
import X.C21343218Xr;
import android.os.SystemClock;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class NormalSplashAdBootMonitor {
    public static final C18U7 LIZ = new C18U7();
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public static void LIZIZ() throws JSONException {
        if (LIZIZ) {
            return;
        }
        C18U7 c18u7 = LIZ;
        c18u7.LIZJ = true;
        LIZIZ = true;
        boolean z = LIZJ;
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("total_duration", SequencesKt___SequencesKt.sumOfLong(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.onEach(MapsKt___MapsKt.asSequence(c18u7.LIZIZ), new Function1<Map.Entry<? extends String, ? extends Long>, Unit>() { // from class: com.ss.android.ad.splash.monitor.NormalSplashAdBootMonitor$report$duration$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map.Entry<? extends String, ? extends Long> entry) throws JSONException {
                Map.Entry<? extends String, ? extends Long> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                jSONObject.put(it.getKey(), it.getValue().longValue());
                return Unit.INSTANCE;
            }
        }), (NormalSplashAdBootMonitor$report$duration$1$2) new Function1<Map.Entry<? extends String, ? extends Long>, Long>() { // from class: com.ss.android.ad.splash.monitor.NormalSplashAdBootMonitor$report$duration$1$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Long invoke(Map.Entry<? extends String, ? extends Long> entry) {
                Map.Entry<? extends String, ? extends Long> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getValue();
            }
        })));
        C21343218Xr.LIZJ().LJII("splash_sdk_show_time_profile", z ? 1 : 0, jSONObject, null);
    }

    public static void LIZ(boolean z) {
        C18U7 c18u7 = LIZ;
        c18u7.LIZJ(SystemClock.uptimeMillis(), "splash_pick_model_duration");
        LIZJ = z;
        if (z) {
            c18u7.LIZ(SystemClock.uptimeMillis(), "splash_first_render_duration");
        } else {
            c18u7.LIZJ(SystemClock.uptimeMillis(), "splash_first_render_duration");
            c18u7.LIZJ = true;
        }
    }
}
