package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.C126X;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.StartContainerTimeoutDetector;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public final class StartContainerTimeoutDetector {
    public final CGCoreProvider LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final C126X LIZLLL;

    /* JADX WARN: Type inference failed for: r0v6, types: [X.126X] */
    public StartContainerTimeoutDetector(CGCoreProvider coreProvider) {
        Intrinsics.checkNotNullParameter(coreProvider, "coreProvider");
        this.LIZ = coreProvider;
        this.LIZIZ = "StartContainerTimeoutDetector";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(252));
        this.LIZLLL = new Runnable() { // from class: X.126X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJJJJZI;
                C197407125i c197407125i;
                CGRuntimeContextProvider cGRuntimeContextProvider;
                StartContainerTimeoutDetector startContainerTimeoutDetector = this.a;
                startContainerTimeoutDetector.getClass();
                C197347123a.LIZLLL(startContainerTimeoutDetector.LIZIZ, "executeTimeoutTask");
                C19758012Bz c19758012Bz = startContainerTimeoutDetector.LIZ.a;
                if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
                    strLJJJJZI = cGRuntimeContextProvider.LJJJJZI();
                } else {
                    strLJJJJZI = null;
                }
                C19758012Bz c19758012Bz2 = startContainerTimeoutDetector.LIZ.a;
                if (c19758012Bz2 != null && (c197407125i = (C197407125i) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
                    c197407125i.LJJII(-105, null, "start game act timeout");
                }
                if (strLJJJJZI != null) {
                    CGInstanceManagerV2.LJFF(strLJJJJZI);
                }
            }
        };
    }
}
