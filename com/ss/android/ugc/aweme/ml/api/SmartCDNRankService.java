package com.ss.android.ugc.aweme.ml.api;

import X.C1276820jDp;
import X.C13B3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public interface SmartCDNRankService {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SmartCDNRankService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1302));
    }

    C1276820jDp acquireCdnScores();

    void appendCdnInfo(C13B3 c13b3);
}
