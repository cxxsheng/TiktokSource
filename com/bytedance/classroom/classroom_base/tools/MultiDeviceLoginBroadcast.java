package com.bytedance.classroom.classroom_base.tools;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes45.dex */
public final class MultiDeviceLoginBroadcast {
    public static final MultiDeviceLoginBroadcast LIZ = new MultiDeviceLoginBroadcast();
    public static final MutableSharedFlow<Boolean> LIZIZ = SharedFlowKt.MutableSharedFlow(0, 1, BufferOverflow.DROP_OLDEST);

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(final kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.bytedance.classroom.classroom_base.tools.MultiDeviceLoginBroadcast$register$1
            if (r0 == 0) goto L27
            r4 = r7
            com.bytedance.classroom.classroom_base.tools.MultiDeviceLoginBroadcast$register$1 r4 = (com.bytedance.classroom.classroom_base.tools.MultiDeviceLoginBroadcast$register$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L27
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L2d
            if (r0 == r2) goto L40
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L27:
            com.bytedance.classroom.classroom_base.tools.MultiDeviceLoginBroadcast$register$1 r4 = new com.bytedance.classroom.classroom_base.tools.MultiDeviceLoginBroadcast$register$1
            r4.<init>(r5, r7)
            goto L12
        L2d:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.flow.MutableSharedFlow<java.lang.Boolean> r1 = com.bytedance.classroom.classroom_base.tools.MultiDeviceLoginBroadcast.LIZIZ
            X.08w8 r0 = new X.08w8
            r0.<init>()
            r4.label = r2
            java.lang.Object r0 = r1.collect(r0, r4)
            if (r0 != r3) goto L43
            return r3
        L40:
            kotlin.ResultKt.throwOnFailure(r1)
        L43:
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.classroom.classroom_base.tools.MultiDeviceLoginBroadcast.LIZ(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
