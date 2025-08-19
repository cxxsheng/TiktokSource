package com.bytedance.locallife.host.tempo2.preload;

import X.C1871120ygN;
import X.C1902910zVe;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.host.tempo2.POITempo2Config;
import com.bytedance.locallife.host.tempo2.preload.TempoPreloadHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoPreloadHelper {
    public static boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(247));
    public static final String LJ = "keva_repo_tempo_poi_preload_record";
    public static final String LJFF = "last_enter_poi_timestamps";
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(248));
    public static ScheduledFuture<?> LJII;

    public static C1871120ygN LIZ() {
        return (C1871120ygN) LIZLLL.getValue();
    }

    static {
        AppContextManager.INSTANCE.getApplicationContext().registerComponentCallbacks(new ComponentCallbacks() { // from class: X.0zVf
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
                boolean z = TempoPreloadHelper.LIZ;
                if (TempoPreloadHelper.LIZIZ) {
                    TempoPreloadHelper.LIZJ = true;
                    TempoPreloadHelper.LIZ().LJ();
                }
            }
        });
    }

    public static void LIZJ() {
        C1902910zVe c1902910zVeLIZIZ = POITempo2Config.LIZIZ();
        if (c1902910zVeLIZIZ != null) {
            long jLIZJ = c1902910zVeLIZIZ.LIZJ();
            if (jLIZJ > 0) {
                ScheduledFuture<?> scheduledFuture = LJII;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                LJII = ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0yfU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!TempoPreloadHelper.LIZJ) {
                            C1869840yeJ c1869840yeJ = TempoPreloadHelper.LIZ().LIZIZ;
                            synchronized (c1869840yeJ.LIZIZ) {
                                ((LinkedHashMap) c1869840yeJ.LIZIZ).clear();
                            }
                        }
                    }
                }, jLIZJ, TimeUnit.MILLISECONDS);
            }
        }
    }

    public static boolean LIZIZ(int i) {
        if ((System.currentTimeMillis() - ((Number) LJI.getValue()).longValue()) / 86400000 <= i) {
            return true;
        }
        return false;
    }
}
