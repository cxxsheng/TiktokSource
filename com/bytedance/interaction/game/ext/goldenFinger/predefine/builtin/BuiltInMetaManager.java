package com.bytedance.interaction.game.ext.goldenFinger.predefine.builtin;

import X.C1501000p3P;
import X.C1529380pnB;
import X.C1529490pnM;
import android.app.Application;
import com.bytedance.forest.Forest;
import com.bytedance.interaction.game.base.monitor.InteractiveMonitorReport;
import com.bytedance.interaction.game.ext.goldenFinger.predefine.security.GoldenFingerFileValidate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BuiltInMetaManager {
    public final Application LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final GoldenFingerFileValidate LIZLLL;
    public final Forest LJ;
    public final Lazy LJFF;

    public final InteractiveMonitorReport LIZIZ() {
        InteractiveMonitorReport interactiveMonitorReport;
        C1529380pnB c1529380pnB = (C1529380pnB) this.LJFF.getValue();
        if (c1529380pnB == null || (interactiveMonitorReport = c1529380pnB.LIZLLL) == null) {
            InteractiveMonitorReport interactiveMonitorReport2 = InteractiveMonitorReport.LIZJ;
            return InteractiveMonitorReport.LIZJ;
        }
        return interactiveMonitorReport;
    }

    public final String LIZ() {
        String str;
        if (this.LIZJ) {
            str = "META_MODEL_BUILTIN_DEBUG_KEY";
        } else {
            str = "META_MODEL_BUILTIN_ONLINE_KEY";
        }
        C1501000p3P.LJ("interactive_predefine", "BuiltInMetaManager getMetaKey", MapsKt__MapsKt.mapOf(TuplesKt.to("metaKey", str), TuplesKt.to("isDebug", Boolean.valueOf(this.LIZJ)), TuplesKt.to("bid", this.LIZIZ)));
        return str;
    }

    public BuiltInMetaManager(Application application, String bid, boolean z) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = application;
        this.LIZIZ = bid;
        this.LIZJ = z;
        this.LIZLLL = GoldenFingerFileValidate.LIZ;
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
        this.LJ = forest;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 227));
    }
}
