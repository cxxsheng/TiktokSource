package com.bytedance.unisus.unicorn;

/* loaded from: classes4.dex */
public final class LoadScriptSampleKt {
    /* JADX WARN: Removed duplicated region for block: B:12:0x008c A[LOOP:0: B:5:0x0033->B:12:0x008c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0096 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LoadScriptSample(java.nio.ByteBuffer r25, kotlin.jvm.functions.Function1<? super com.bytedance.unisus.unicorn.LoadScriptSample, kotlin.Unit> r26) {
        /*
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            r1 = r25
            r1.order(r0)
            java.nio.CharBuffer r4 = r1.asCharBuffer()
            java.lang.String r0 = "buffer.asCharBuffer()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r0)
            r0 = 128(0x80, float:1.794E-43)
            char[] r5 = new char[r0]
            int r0 = r1.capacity()
            r3 = 0
            kotlin.ranges.IntRange r2 = kotlin.ranges.RangesKt.until(r3, r0)
            r0 = 304(0x130, float:4.26E-43)
            kotlin.ranges.IntProgression r6 = kotlin.ranges.RangesKt.step(r2, r0)
            int r0 = r6.getFirst()
            int r2 = r6.getLast()
            int r9 = r6.getStep()
            if (r9 < 0) goto L93
            if (r0 > r2) goto L96
        L33:
            int r8 = r1.getInt(r0)
            int r6 = r0 >> 1
            int r6 = r6 + 2
            r4.position(r6)
            r4.get(r5, r3, r8)
            int r6 = r0 + 300
            int r7 = r1.getInt(r6)
            java.lang.String r11 = new java.lang.String
            r11.<init>(r5, r3, r8)
            int r6 = r0 + 256
            long r12 = r1.getLong(r6)
            int r6 = r0 + 264
            long r14 = r1.getLong(r6)
            int r6 = r0 + 272
            long r16 = r1.getLong(r6)
            int r6 = r0 + 280
            long r18 = r1.getLong(r6)
            int r6 = r0 + 288
            long r20 = r1.getLong(r6)
            int r6 = r0 + 296
            int r22 = r1.getInt(r6)
            r6 = 268435455(0xfffffff, float:2.5243547E-29)
            r23 = r7 & r6
            if (r7 == 0) goto L8e
            r24 = 1
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 & r6
            if (r7 == 0) goto L90
            r25 = 0
        L80:
            com.bytedance.unisus.unicorn.LoadScriptSample r10 = new com.bytedance.unisus.unicorn.LoadScriptSample
            r10.<init>(r11, r12, r14, r16, r18, r20, r22, r23, r24, r25)
            r6 = r26
            r6.invoke(r10)
            if (r0 == r2) goto L96
            int r0 = r0 + r9
            goto L33
        L8e:
            r24 = 0
        L90:
            r25 = 1
            goto L80
        L93:
            if (r0 < r2) goto L96
            goto L33
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.unisus.unicorn.LoadScriptSampleKt.LoadScriptSample(java.nio.ByteBuffer, kotlin.jvm.functions.Function1):void");
    }
}
