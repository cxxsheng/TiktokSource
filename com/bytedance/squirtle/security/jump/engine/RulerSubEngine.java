package com.bytedance.squirtle.security.jump.engine;

import X.C1236200iAJ;
import X.C1236350iAY;
import X.C1236380iAb;
import X.C1236410iAe;
import X.C1236490iAm;
import X.InterfaceC1236470iAk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.jump.judge.RulerJudge;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class RulerSubEngine implements InterfaceC1236470iAk {
    public static final /* synthetic */ int LIZIZ = 0;
    public RulerJudge LIZ;

    @Override // X.InterfaceC1236470iAk
    public final int getType() {
        return 4;
    }

    @Override // X.InterfaceC1236470iAk
    public final void LIZ(C1236490iAm c1236490iAm) {
        this.LIZ = new RulerJudge();
    }

    @Override // X.InterfaceC1236470iAk
    public final C1236200iAJ LIZIZ(C1236380iAb c1236380iAb) {
        Map map = (Map) C1236350iAY.LIZIZ("ruler_engine_generate_params", c1236380iAb, new ALambdaS858S0100000_27(c1236380iAb, 60));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scan Params=");
        sb.append(map);
        StringBuilderCache.release(sb);
        C1236410iAe c1236410iAe = (C1236410iAe) C1236350iAY.LIZIZ("ruler_engine_valid_check", null, new ALambdaS552S0200000_27(this, map, 9));
        if (c1236410iAe != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("validCheck: ");
            sb2.append(c1236410iAe);
            StringBuilderCache.release(sb2);
            return new C1236200iAJ(c1236410iAe.LIZIZ, c1236410iAe.LIZJ, CollectionsKt__CollectionsKt.mutableListOf(c1236410iAe), null, 24);
        }
        return new C1236200iAJ(0, null, null, null, 30);
    }
}
