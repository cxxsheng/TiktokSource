package com.ss.android.ugc.aweme.tools.draft.security.fragment;

/* loaded from: classes43.dex */
public final class UtilsKt {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004d -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(int r6, long r7, kotlin.jvm.functions.Function0<java.lang.Boolean> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.tools.draft.security.fragment.UtilsKt$loopRun$1
            if (r0 == 0) goto L55
            r5 = r10
            com.ss.android.ugc.aweme.tools.draft.security.fragment.UtilsKt$loopRun$1 r5 = (com.ss.android.ugc.aweme.tools.draft.security.fragment.UtilsKt$loopRun$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L55
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L50
            if (r0 != r2) goto L5e
            int r1 = r5.I$1
            long r7 = r5.J$0
            int r6 = r5.I$0
            java.lang.Object r9 = r5.L$0
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            kotlin.ResultKt.throwOnFailure(r4)
        L2c:
            int r1 = r1 + 1
        L2e:
            if (r1 >= r6) goto L5b
            java.lang.Object r0 = r9.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3f
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3f:
            r5.L$0 = r9
            r5.I$0 = r6
            r5.J$0 = r7
            r5.I$1 = r1
            r5.label = r2
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r7, r5)
            if (r0 != r3) goto L2c
            return r3
        L50:
            kotlin.ResultKt.throwOnFailure(r4)
            r1 = 0
            goto L2e
        L55:
            com.ss.android.ugc.aweme.tools.draft.security.fragment.UtilsKt$loopRun$1 r5 = new com.ss.android.ugc.aweme.tools.draft.security.fragment.UtilsKt$loopRun$1
            r5.<init>(r10)
            goto L12
        L5b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.security.fragment.UtilsKt.LIZ(int, long, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
