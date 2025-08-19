package com.ss.android.ugc.aweme.lego.condition;

/* loaded from: classes21.dex */
public final class DynamicConditionHelper {
    public static final DynamicConditionHelper INSTANCE = new DynamicConditionHelper();
    public static int[] codes;

    public final int[] getCurrentCodes() {
        return codes;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008e A[Catch: all -> 0x00c6, TryCatch #0 {, blocks: (B:18:0x0029, B:21:0x0031, B:23:0x0039, B:26:0x003f, B:40:0x007c, B:41:0x0087, B:43:0x008e, B:44:0x0094, B:46:0x00af, B:47:0x00bc, B:33:0x004d, B:35:0x0054, B:36:0x005f, B:38:0x0071), top: B:53:0x0029 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateCode(com.ss.android.ugc.aweme.lego.condition.ConditionGroup r13, int r14) {
        /*
            r12 = this;
            java.lang.String r0 = "group"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            if (r14 >= 0) goto L8
            return
        L8:
            int[] r2 = com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper.codes
            if (r2 != 0) goto Lf
            if (r14 != 0) goto L28
            return
        Lf:
            int r1 = r13.ordinal()
            int r0 = r2.length
            if (r1 >= r0) goto L1e
            int r0 = r13.ordinal()
            r0 = r2[r0]
            if (r0 == r14) goto L27
        L1e:
            int r1 = r13.ordinal()
            int r0 = r2.length
            if (r1 < r0) goto L28
            if (r14 != 0) goto L28
        L27:
            return
        L28:
            monitor-enter(r12)
            int[] r4 = com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper.codes     // Catch: java.lang.Throwable -> Lc6
            r5 = 0
            r2 = 1
            if (r4 == 0) goto L6f
            if (r14 != 0) goto L4d
            int r1 = r13.ordinal()     // Catch: java.lang.Throwable -> Lc6
            int r0 = r4.length     // Catch: java.lang.Throwable -> Lc6
            int r0 = r0 - r2
            if (r1 != r0) goto L4d
            int r0 = r4.length     // Catch: java.lang.Throwable -> Lc6
            int r3 = r0 + (-1)
            if (r3 < 0) goto L7a
            r2 = 0
        L3f:
            int r1 = r3 + (-1)
            r0 = r4[r3]     // Catch: java.lang.Throwable -> Lc6
            if (r2 == 0) goto L48
            if (r0 == 0) goto L49
            goto L7c
        L48:
            r2 = 1
        L49:
            if (r1 < 0) goto L7a
            r3 = r1
            goto L3f
        L4d:
            int r1 = r13.ordinal()     // Catch: java.lang.Throwable -> Lc6
            int r0 = r4.length     // Catch: java.lang.Throwable -> Lc6
            if (r1 >= r0) goto L5f
            int r0 = r4.length     // Catch: java.lang.Throwable -> Lc6
            int[] r3 = java.util.Arrays.copyOf(r4, r0)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> Lc6
            goto L87
        L5f:
            int r0 = r13.ordinal()     // Catch: java.lang.Throwable -> Lc6
            int r0 = r0 + 1
            int[] r3 = java.util.Arrays.copyOf(r4, r0)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> Lc6
            goto L87
        L6f:
            if (r14 == 0) goto L7a
            int r0 = r13.ordinal()     // Catch: java.lang.Throwable -> Lc6
            int r0 = r0 + 1
            int[] r3 = new int[r0]     // Catch: java.lang.Throwable -> Lc6
            goto L87
        L7a:
            r3 = r5
            goto L94
        L7c:
            int r0 = r3 + 1
            int[] r3 = java.util.Arrays.copyOf(r4, r0)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> Lc6
        L87:
            int r1 = r13.ordinal()     // Catch: java.lang.Throwable -> Lc6
            int r0 = r3.length     // Catch: java.lang.Throwable -> Lc6
            if (r1 >= r0) goto L94
            int r0 = r13.ordinal()     // Catch: java.lang.Throwable -> Lc6
            r3[r0] = r14     // Catch: java.lang.Throwable -> Lc6
        L94:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r0 = "updateCode: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc6
            r1.append(r13)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r0 = ", "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc6
            r1.append(r14)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r0 = ", "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc6
            if (r3 == 0) goto Lbc
            java.lang.String r4 = "_"
            r7 = 0
            r10 = 62
            r6 = r5
            r8 = r5
            r9 = r5
            r11 = r5
            java.lang.String r5 = kotlin.collections.ArraysKt.joinToString$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lc6
        Lbc:
            r1.append(r5)     // Catch: java.lang.Throwable -> Lc6
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc6
            com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper.codes = r3     // Catch: java.lang.Throwable -> Lc6
            monitor-exit(r12)
            return
        Lc6:
            r0 = move-exception
            monitor-exit(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper.updateCode(com.ss.android.ugc.aweme.lego.condition.ConditionGroup, int):void");
    }
}
