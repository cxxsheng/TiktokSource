package com.bytedance.pythia.predict;

import X.C134M;
import X.C137A;
import X.C137H;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PowerSubScorePredictManager {
    public C137H LIZ;
    public C137A LIZIZ;
    public boolean LIZJ;
    public C134M LIZLLL;
    public float LJFF;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public int LJIIJJI;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(92));
    public final LinkedList<Float> LJI = new LinkedList<>();

    public final Keva LIZ() {
        return (Keva) this.LJ.getValue();
    }

    public final void LIZIZ() {
        if (this.LIZJ) {
            return;
        }
        this.LJFF = LIZ().getFloat("power_instant_value", 0.0f);
        this.LJI.clear();
        String[] stringArray = LIZ().getStringArray("power_recently_pool", null);
        if (stringArray != null) {
            for (String it : stringArray) {
                try {
                    LinkedList<Float> linkedList = this.LJI;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    linkedList.add(Float.valueOf(Float.parseFloat(it)));
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pyt.pre11.PowerSubScorePredictManager", "lo", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            }
        }
        this.LJII = LIZ().getFloat("power_recently_value", 0.0f);
        float f = LIZ().getFloat("power_stable_value_v2", 0.0f);
        this.LJIIIIZZ = f;
        this.LJIIIZ = f;
        this.LJIIJ = LIZ().getFloat("power_old_stable_value_v2", 0.0f);
        this.LJIIJJI = LIZ().getInt("power_stable_combined_count_v2", 0);
        this.LIZLLL = new C134M(this.LJFF, this.LJII, this.LJIIIZ);
        this.LIZJ = true;
    }

    public final void LIZJ(Map<String, ? extends Object> features) {
        Intrinsics.checkNotNullParameter(features, "features");
        C137A c137a = this.LIZIZ;
        if (c137a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        c137a.LIZ.LIZ(features, new ALambdaS924S0100000_40(this, 19));
    }
}
