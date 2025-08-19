package com.example.nlecomponent.component;

import X.InterfaceC762690TpA;
import com.ss.android.vesdk.VESDK;
import java.util.HashMap;

/* loaded from: classes11.dex */
public final class NLEComponentPipeline {
    public static final /* synthetic */ int LIZJ = 0;
    public final HashMap<String, Object> LIZ;
    public final InterfaceC762690TpA LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super java.util.HashMap<java.lang.String, java.lang.Object>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.example.nlecomponent.component.NLEComponentPipeline$start$1
            if (r0 == 0) goto L44
            r7 = r9
            com.example.nlecomponent.component.NLEComponentPipeline$start$1 r7 = (com.example.nlecomponent.component.NLEComponentPipeline$start$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L44
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r6 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 1
            if (r0 == 0) goto L26
            if (r0 != r4) goto L4a
            kotlin.ResultKt.throwOnFailure(r6)
        L22:
            java.lang.System.currentTimeMillis()
            return r6
        L26:
            kotlin.ResultKt.throwOnFailure(r6)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r8.LIZ
            r6 = 0
            if (r0 != 0) goto L2f
            return r6
        L2f:
            long r2 = java.lang.System.currentTimeMillis()
            X.0TpA r1 = r8.LIZIZ
            if (r1 == 0) goto L22
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r8.LIZ
            r7.J$0 = r2
            r7.label = r4
            java.lang.Object r6 = r1.LIZIZ(r0, r7)
            if (r6 != r5) goto L22
            return r5
        L44:
            com.example.nlecomponent.component.NLEComponentPipeline$start$1 r7 = new com.example.nlecomponent.component.NLEComponentPipeline$start$1
            r7.<init>(r8, r9)
            goto L12
        L4a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.nlecomponent.component.NLEComponentPipeline.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public NLEComponentPipeline(HashMap<String, Object> map, InterfaceC762690TpA interfaceC762690TpA) {
        this.LIZ = map;
        this.LIZIZ = interfaceC762690TpA;
        VESDK.registerLogger(null, true);
        VESDK.setLogLevel((byte) 15);
    }
}
