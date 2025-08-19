package com.ss.android.ugc.aweme.player.dasp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.playerkit.exp.model.DaspSignalConfig;
import com.ss.android.ugc.playerkit.exp.model.SampleSignal;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class DaspSampleSignal {
    public static final Lazy<DaspSignalConfig> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(746));
    public static final Lazy<ArrayList<DaspSampleSignal>> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(748));
    public static final Lazy<JsonObject> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(747));
    public static PthreadTimer LJII;
    public final SampleSignal LIZ;
    public long LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public abstract String LIZ();

    public abstract void LIZIZ();

    public abstract String LIZLLL();

    public abstract String LJ();

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DASP-SL] SampleSignal( ");
        sb.append(LIZ());
        sb.append(") start track");
        SimRadar.keyScan("DASP", StringBuilderCache.release(sb), new Object[0]);
        LJFF.getValue().add(this);
        if (this.LIZ.getObserveMode()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[DASP-SL] SampleSignal( ");
            sb2.append(LIZ());
            sb2.append(") start observe");
            SimRadar.keyScan("DASP", StringBuilderCache.release(sb2), new Object[0]);
            LIZIZ();
        }
    }

    public DaspSampleSignal(SampleSignal config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }
}
