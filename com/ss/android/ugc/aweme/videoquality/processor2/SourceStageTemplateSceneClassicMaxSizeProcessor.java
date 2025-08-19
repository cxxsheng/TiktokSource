package com.ss.android.ugc.aweme.videoquality.processor2;

import X.C1I2A;
import X.C1I2B;
import X.C2382901I9t;
import X.C2382911I9u;
import X.C2382961I9z;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes49.dex */
public final class SourceStageTemplateSceneClassicMaxSizeProcessor {
    public final C2382961I9z LIZ;
    public final String LIZIZ;

    public final Triple<Integer, Integer, Integer> LIZ() {
        final String str = this.LIZIZ;
        C1I2A c1i2a = new C1I2A(new C1I2B<C2382911I9u>(str) { // from class: X.1I9y
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                return new C2382911I9u(this.LIZ, this.LIZIZ);
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                this.LIZ = str;
                this.LIZIZ = "Default";
            }
        });
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 193));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 194));
        C2382911I9u c2382911I9u = (C2382911I9u) c1i2a.LIZ();
        C2382901I9t c2382901I9t = c2382911I9u.LIZJ;
        KProperty<?>[] kPropertyArr = C2382911I9u.LJ;
        return new Triple<>(Integer.valueOf(c2382901I9t.getValue(c2382911I9u, kPropertyArr[0]).getWidth()), Integer.valueOf(c2382911I9u.LIZJ.getValue(c2382911I9u, kPropertyArr[0]).getHeight()), Integer.valueOf(c2382911I9u.LIZLLL.getValue(c2382911I9u, kPropertyArr[1]).intValue()));
    }

    public SourceStageTemplateSceneClassicMaxSizeProcessor(C2382961I9z initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LIZIZ = "SourceStage:TemplateScene:ClassicMaxSize";
    }
}
