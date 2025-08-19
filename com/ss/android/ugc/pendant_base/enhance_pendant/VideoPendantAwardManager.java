package com.ss.android.ugc.pendant_base.enhance_pendant;

import X.InterfaceC1132130fSS;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class VideoPendantAwardManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(593));
    public static volatile int LIZIZ;
    public static volatile int LIZJ;

    static {
        new ArrayList();
    }

    public static void LIZ(int i, boolean z) {
        LIZIZ = i;
        InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) GoldPendantService.INSTANCE.query(InterfaceC1132130fSS.class);
        if (interfaceC1132130fSS != null) {
            interfaceC1132130fSS.LJLLLL(i, z);
        }
    }
}
