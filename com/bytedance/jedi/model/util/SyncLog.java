package com.bytedance.jedi.model.util;

import X.InterfaceC21731619uZ;
import X.InterfaceC350920DiZ;
import X.InterfaceC350990Dig;
import com.bytedance.jedi.model.traceable.ITracePoint;
import com.bytedance.jedi.model.util.SyncLog;
import com.orhanobut.logger.Logger;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SyncLog implements InterfaceC350990Dig {
    public static final SyncLog LIZ = new SyncLog();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(723));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(725));
    public static final Lazy LIZLLL;

    static {
        InterfaceC21731619uZ interfaceC21731619uZ = new InterfaceC21731619uZ() { // from class: X.0Dii
            @Override // X.InterfaceC21731619uZ
            public final boolean LIZ() {
                C350980Dif.LIZ.getClass();
                return C350980Dif.LIZIZ;
            }

            @Override // X.InterfaceC21731619uZ
            public final void log(int i, String str, String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                SyncLog syncLog = SyncLog.LIZ;
                C351050Dim defaultFormatStrategy = (C351050Dim) SyncLog.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(defaultFormatStrategy, "defaultFormatStrategy");
                defaultFormatStrategy.log(i, str, message);
            }
        };
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(724));
        Logger.addLogAdapter(interfaceC21731619uZ);
    }

    @Override // X.InterfaceC350990Dig
    public void onEvent(final ITracePoint<?> tracePoint, final InterfaceC350920DiZ<?> traceable) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
        Intrinsics.checkNotNullParameter(traceable, "traceable");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Pair<ITracePoint<?>, Long> pairLIZIZ = traceable.LIZIZ();
        if (pairLIZIZ != null) {
            jLongValue = pairLIZIZ.getSecond().longValue();
        } else {
            jLongValue = jCurrentTimeMillis;
        }
        final long j = jCurrentTimeMillis - jLongValue;
        ((Executor) LIZLLL.getValue()).execute(new Runnable() { // from class: X.0Dij
            /* JADX WARN: Removed duplicated region for block: B:15:0x0097  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r9 = this;
                    X.0DiZ r5 = r1
                    long r3 = r2
                    long r1 = r4
                    kotlin.Pair r8 = r6
                    com.bytedance.jedi.model.traceable.ITracePoint r7 = r7
                    java.lang.String r0 = "$traceable"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "$tracePoint"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.Object r5 = r5.LJ()
                    boolean r0 = r5 instanceof kotlin.Pair
                    r6 = 0
                    if (r0 == 0) goto L25
                    kotlin.Pair r5 = (kotlin.Pair) r5
                    if (r5 == 0) goto L25
                    java.lang.Object r6 = r5.getSecond()
                L25:
                    java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "[time："
                    r5.append(r0)
                    r5.append(r3)
                    java.lang.String r0 = "][dur："
                    r5.append(r0)
                    r5.append(r1)
                    java.lang.String r0 = "][from："
                    r5.append(r0)
                    r5.append(r8)
                    java.lang.String r0 = "][to："
                    r5.append(r0)
                    r5.append(r7)
                    java.lang.String r0 = "][size: "
                    r5.append(r0)
                    long[] r1 = X.C2285461EQz.LIZ(r6)
                    r0 = 1
                    r0 = r1[r0]
                    r5.append(r0)
                    r0 = 47
                    r5.append(r0)
                    long[] r0 = X.C2285461EQz.LIZ(r6)
                    r4 = 0
                    r0 = r0[r4]
                    r5.append(r0)
                    java.lang.String r0 = "][content："
                    r5.append(r0)
                    if (r6 == 0) goto L97
                    java.lang.String r3 = r6.toString()
                    if (r3 == 0) goto L97
                    int r1 = r3.length()
                    r0 = 200(0xc8, float:2.8E-43)
                    if (r1 <= r0) goto L99
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r1 = r3.substring(r4, r0)
                    java.lang.String r0 = "this as java.lang.String…ing(startIndex, endIndex)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    r2.append(r1)
                    java.lang.String r0 = "..."
                    r2.append(r0)
                    java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    if (r3 != 0) goto L99
                L97:
                    java.lang.String r3 = "null"
                L99:
                    r5.append(r3)
                    r0 = 93
                    r5.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r5)
                    java.lang.Object[] r0 = new java.lang.Object[r4]
                    com.orhanobut.logger.Logger.d(r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC351020Dij.run():void");
            }
        });
    }
}
