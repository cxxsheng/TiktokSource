package com.bytedance.locallife.tempo2.utils;

import X.C1869810yeG;
import X.C1870400yfD;
import X.C996100bv3;
import X.RunnableC1869780yeD;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ThreadUtils {
    public static final Companion LIZ = new Companion();

    /* loaded from: classes32.dex */
    public static final class Companion {
        public static boolean LIZ() {
            return Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
        }

        public static void LIZLLL(C1869810yeG c1869810yeG, C996100bv3 c996100bv3, Function1 action) {
            boolean z;
            Intrinsics.checkNotNullParameter(action, "action");
            if (LIZ()) {
                action.invoke("directly_called_by_main_thread");
                return;
            }
            if (c1869810yeG != null) {
                c1869810yeG.LIZ();
            }
            C1870400yfD c1870400yfD = C1870400yfD.LIZ;
            RunnableC1869780yeD runnableC1869780yeD = new RunnableC1869780yeD(c1869810yeG, action);
            if (c996100bv3 != null) {
                z = c996100bv3.LJIIIIZZ;
            } else {
                z = false;
            }
            C1870400yfD.LIZJ(runnableC1869780yeD, z);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final <R> java.lang.Object LIZJ(X.C1869810yeG r7, kotlin.jvm.functions.Function0<? extends R> r8, kotlin.coroutines.Continuation<? super R> r9) {
            /*
                r6 = this;
                boolean r0 = r9 instanceof com.bytedance.locallife.tempo2.utils.ThreadUtils$Companion$switchIO$1
                if (r0 == 0) goto L54
                r5 = r9
                com.bytedance.locallife.tempo2.utils.ThreadUtils$Companion$switchIO$1 r5 = (com.bytedance.locallife.tempo2.utils.ThreadUtils$Companion$switchIO$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L54
                int r2 = r2 - r1
                r5.label = r2
            L12:
                java.lang.Object r1 = r5.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r3 = 1
                if (r0 == 0) goto L2c
                if (r0 != r3) goto L5a
                java.lang.Object r7 = r5.L$0
                X.0yeG r7 = (X.C1869810yeG) r7
                kotlin.ResultKt.throwOnFailure(r1)
            L26:
                if (r7 == 0) goto L2b
                r7.LIZIZ()
            L2b:
                return r1
            L2c:
                kotlin.ResultKt.throwOnFailure(r1)
                boolean r0 = LIZ()
                if (r0 != 0) goto L3a
                java.lang.Object r0 = r8.invoke()
                return r0
            L3a:
                if (r7 == 0) goto L3f
                r7.LIZ()
            L3f:
                kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                com.bytedance.locallife.tempo2.utils.ThreadUtils$Companion$switchIO$result$1 r1 = new com.bytedance.locallife.tempo2.utils.ThreadUtils$Companion$switchIO$result$1
                r0 = 0
                r1.<init>(r8, r0)
                r5.L$0 = r7
                r5.label = r3
                java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
                if (r1 != r4) goto L26
                return r4
            L54:
                com.bytedance.locallife.tempo2.utils.ThreadUtils$Companion$switchIO$1 r5 = new com.bytedance.locallife.tempo2.utils.ThreadUtils$Companion$switchIO$1
                r5.<init>(r6, r9)
                goto L12
            L5a:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.utils.ThreadUtils.Companion.LIZJ(X.0yeG, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static void LIZIZ(boolean z, C1869810yeG c1869810yeG, C996100bv3 c996100bv3, Function1 action) {
            boolean z2;
            Intrinsics.checkNotNullParameter(action, "action");
            if (z) {
                action.invoke("directly_called_by_main_or_other_thread");
                return;
            }
            if (LIZ()) {
                action.invoke("directly_called_by_main_thread");
                return;
            }
            if (c1869810yeG != null) {
                c1869810yeG.LIZ();
            }
            C1870400yfD c1870400yfD = C1870400yfD.LIZ;
            RunnableC1869780yeD runnableC1869780yeD = new RunnableC1869780yeD(c1869810yeG, action);
            if (c996100bv3 != null) {
                z2 = c996100bv3.LJIIIIZZ;
            } else {
                z2 = false;
            }
            C1870400yfD.LIZJ(runnableC1869780yeD, z2);
        }
    }
}
