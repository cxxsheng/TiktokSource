package com.ss.android.ugc.aweme.service;

import X.RunnableC1268940j17;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public interface PlayMessageScheduler {
    public static final Companion LIZ = Companion.LIZ;

    boolean LIZ(String str);

    void LIZIZ();

    void LIZJ();

    boolean LIZLLL(String str);

    void LJ(RunnableC1268940j17 runnableC1268940j17);

    boolean isPrepared();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<PlayMessageScheduler> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1364));

        public static PlayMessageScheduler LIZ() {
            PlayMessageScheduler value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-instance>(...)");
            return value;
        }
    }
}
