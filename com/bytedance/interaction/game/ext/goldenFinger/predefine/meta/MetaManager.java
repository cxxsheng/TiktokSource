package com.bytedance.interaction.game.ext.goldenFinger.predefine.meta;

import X.C1501000p3P;
import X.C1529270pn0;
import X.C1529380pnB;
import X.C1529490pnM;
import X.C406030FpG;
import android.app.Application;
import com.bytedance.forest.Forest;
import com.bytedance.interaction.game.base.monitor.InteractiveMonitorReport;
import com.bytedance.interaction.game.ext.goldenFinger.predefine.security.GoldenFingerFileValidate;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MetaManager {
    public static final HashMap<String, C1529270pn0> LJIIIIZZ = new HashMap<>();
    public static final ConcurrentHashMap<String, C406030FpG> LJIIIZ = new ConcurrentHashMap<>();
    public final Application LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public String LIZLLL;
    public final HashMap<String, String> LJ;
    public final GoldenFingerFileValidate LJFF;
    public final Lazy LJI;
    public final Forest LJII;

    public final InteractiveMonitorReport LIZIZ() {
        InteractiveMonitorReport interactiveMonitorReport;
        C1529380pnB c1529380pnB = (C1529380pnB) this.LJI.getValue();
        if (c1529380pnB == null || (interactiveMonitorReport = c1529380pnB.LIZLLL) == null) {
            return InteractiveMonitorReport.LIZJ;
        }
        return interactiveMonitorReport;
    }

    public final String LIZ() {
        String str;
        if (this.LIZJ) {
            str = "META_MODEL_DEBUG_KEY";
        } else {
            str = "META_MODEL_ONLINE_KEY";
        }
        C1501000p3P.LJ("interactive_predefine", "getMetaKey", MapsKt__MapsKt.mapOf(TuplesKt.to("metaKey", str), TuplesKt.to("isDebug", Boolean.valueOf(this.LIZJ)), TuplesKt.to("bidService", String.valueOf(this.LJI.getValue())), TuplesKt.to("bid", this.LIZIZ)));
        return str;
    }

    public MetaManager(Application application, String bid, boolean z) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = application;
        this.LIZIZ = bid;
        this.LIZJ = z;
        this.LJ = new HashMap<>();
        this.LJFF = GoldenFingerFileValidate.LIZ;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 228));
        Application application2 = this.LIZ;
        boolean z2 = this.LIZJ;
        Intrinsics.checkNotNullParameter(application2, "application");
        Forest forest = C1529490pnM.LIZ;
        if (forest == null) {
            C1529490pnM.LIZ(application2, z2);
            forest = C1529490pnM.LIZ;
            if (forest == null) {
                Intrinsics.throwUninitializedPropertyAccessException("forest");
                forest = null;
            }
        }
        this.LJII = forest;
    }
}
