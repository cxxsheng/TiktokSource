package com.ss.android.ugc.aweme.ml.train;

import com.ss.android.ugc.aweme.ml.api.SmartTrainService;
import com.ss.ugc.clientai.train.AITrainManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class SmartTrainServiceImpl implements SmartTrainService {
    public static volatile SmartTrainServiceImpl LJFF;
    public final AITrainManager LIZ = new AITrainManager();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(650));
    public long LIZJ = 86400;
    public int LIZLLL;
    public volatile boolean LJ;

    public static SmartTrainServiceImpl LIZ() {
        if (LJFF == null) {
            synchronized (SmartTrainServiceImpl.class) {
                if (LJFF == null) {
                    LJFF = new SmartTrainServiceImpl();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartTrainService
    public final boolean getEnabled() {
        return ((Boolean) this.LIZIZ.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01c4  */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.13AB] */
    @Override // com.ss.android.ugc.aweme.ml.api.SmartTrainService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addTrainTask(final java.lang.String r24, final java.util.List<X.C500510JdG> r25, final java.util.List<X.C500510JdG> r26, final X.C13A5 r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.train.SmartTrainServiceImpl.addTrainTask(java.lang.String, java.util.List, java.util.List, X.13A5):void");
    }
}
