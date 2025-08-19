package com.tt.miniapp.preload;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ChainPreloader {
    public static final ChainPreloader INSTANCE = new ChainPreloader();
    public static final AtomicBoolean isPreloaded = new AtomicBoolean(false);

    @JvmStatic
    public static final void preload() {
        AtomicBoolean atomicBoolean = isPreloaded;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        Chain chainCombine = Chain.Companion.create().asMulti().appendJoin(AFLambdaS424S0000000_11.get$arr$(213)).appendJoin(AFLambdaS424S0000000_11.get$arr$(214)).combine(AFLambdaS424S0000000_11.get$arr$(215));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(216);
        chainCombine.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.preload.ChainPreloader$preload$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }
}
