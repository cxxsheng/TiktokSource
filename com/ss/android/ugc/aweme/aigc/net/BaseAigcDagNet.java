package com.ss.android.ugc.aweme.aigc.net;

import X.C0T73;
import X.C0TZW;
import X.C1376360loN;
import X.C1532070prW;
import X.C1I41;
import X.C1ITR;
import X.C2381321I3r;
import com.bytedance.wave.core.WaveInternalException;
import com.bytedance.wave.core.WaveNet;
import kotlin.jvm.internal.ALambdaS577S0200000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class BaseAigcDagNet<T> {
    public abstract WaveNet LIZ(C1376360loN c1376360loN);

    public abstract C0TZW LIZIZ(C1376360loN c1376360loN, C1ITR<T> c1itr);

    public abstract C0T73 LIZJ(C1376360loN c1376360loN, C1ITR<T> c1itr);

    public abstract String LIZLLL();

    public BaseAigcDagNet() {
        C2381321I3r.LIZ = new C1I41() { // from class: com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet.1
            @Override // X.C1I41
            public final void log(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C1I41
            public final void LIZ(WaveInternalException e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1532070prW.LIZIZ(new ALambdaS577S0200000_52(e, this, 6));
            }
        };
    }
}
