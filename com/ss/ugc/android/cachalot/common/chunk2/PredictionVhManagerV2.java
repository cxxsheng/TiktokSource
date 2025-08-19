package com.ss.ugc.android.cachalot.common.chunk2;

import X.C0Z73;
import X.C2295601EmZ;
import X.InterfaceC2295471EmM;
import X.InterfaceC898860Z7x;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.common.async.controller.IndividualBindConfig;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PredictionVhManagerV2 {
    public final InterfaceC898860Z7x LIZ;
    public final InterfaceC2295471EmM<FeedStructModel> LIZIZ;
    public final List<FeedStructModel> LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(boolean z) {
        if (!this.LIZLLL && !((ArrayList) this.LIZJ).isEmpty()) {
            this.LIZLLL = true;
            this.LIZ.LIZIZ(this.LIZIZ.LLJJJ(CollectionsKt__MutableCollectionsKt.removeFirst(this.LIZJ)), new IndividualBindConfig(true, false, z, false, new ALambdaS880S0100000_49(this, 281), new ALambdaS880S0100000_49(this, 282), null, null, null, 970), Trigger.PREDICTION);
        }
    }

    public PredictionVhManagerV2(C2295601EmZ preloader, C0Z73 dataProvider) {
        Intrinsics.checkNotNullParameter(preloader, "preloader");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZ = preloader;
        this.LIZIZ = dataProvider;
        this.LIZJ = new ArrayList();
    }
}
