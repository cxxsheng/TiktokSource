package com.ss.android.ad.splash.monitor;

import X.C18U7;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes40.dex */
public final class OriginSplashBootMonitor {
    public static final C18U7 LIZ = new C18U7();
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public static void LIZ(boolean z) {
        C18U7 c18u7 = LIZ;
        c18u7.LIZJ(SystemClock.uptimeMillis(), "splash_pick_model_duration");
        LIZJ = z;
        if (z) {
            c18u7.LIZ(SystemClock.uptimeMillis(), "topview_first_render");
        } else {
            c18u7.LIZJ(SystemClock.uptimeMillis(), "topview_first_render");
            c18u7.LIZJ = true;
        }
    }

    public static void LIZIZ(Function3 onMonitor) {
        Intrinsics.checkNotNullParameter(onMonitor, "onMonitor");
        if (LIZIZ) {
            return;
        }
        C18U7 c18u7 = LIZ;
        c18u7.LIZJ = true;
        LIZIZ = true;
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("has_ad", Integer.valueOf(NormalSplashAdBootMonitor.LIZJ ? 1 : 0)), TuplesKt.to("has_topView", Integer.valueOf(LIZJ ? 1 : 0)));
        final HashMap map = new HashMap();
        map.put("total_duration", Long.valueOf(SequencesKt___SequencesKt.sumOfLong(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.onEach(MapsKt___MapsKt.asSequence(c18u7.LIZIZ), new Function1<Map.Entry<? extends String, ? extends Long>, Unit>() { // from class: com.ss.android.ad.splash.monitor.OriginSplashBootMonitor$report$metric$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map.Entry<? extends String, ? extends Long> entry) {
                Map.Entry<? extends String, ? extends Long> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                map.put(it.getKey(), it.getValue());
                return Unit.INSTANCE;
            }
        }), (OriginSplashBootMonitor$report$metric$1$2) new Function1<Map.Entry<? extends String, ? extends Long>, Long>() { // from class: com.ss.android.ad.splash.monitor.OriginSplashBootMonitor$report$metric$1$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Long invoke(Map.Entry<? extends String, ? extends Long> entry) {
                Map.Entry<? extends String, ? extends Long> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getValue();
            }
        }))));
        onMonitor.invoke("topview_show_time_profile", mapMapOf, map);
    }
}
