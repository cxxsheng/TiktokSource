package com.ss.android.ugc.aweme.commercialize.pitaya.utils;

import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAb;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PitayaPipelineThread {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(249));

    public static void LIZ(final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (AdPitayaReRankClientAb.LIZ().LJIJ()) {
            ((ExecutorService) LIZ.getValue()).execute(new Runnable(block) { // from class: X.0xcH
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(block, "function");
                    this.a = block;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        } else {
            block.invoke();
        }
    }
}
