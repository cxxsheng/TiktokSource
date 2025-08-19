package com.ss.android.ugc.aweme.im.streak.fake.process;

import X.C780260UcP;
import java.util.List;

/* loaded from: classes13.dex */
public final class FakeStateGraph {
    public final List<C780260UcP> LIZ;

    /* JADX WARN: Removed duplicated region for block: B:9:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FakeStateGraph() {
        /*
            r18 = this;
            r5 = r18
            r5.<init>()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeStateConfig.LIZIZ
            java.lang.Object r3 = r0.getValue()
            X.0UcN[] r3 = (X.C780240UcN[]) r3
            int r7 = r3.length
            r2 = 0
            r6 = 0
        L15:
            if (r6 >= r7) goto L71
            r10 = r3[r6]
            X.0UcP r1 = new X.0UcP
            X.0UcO r0 = r10.LIZLLL()
            java.lang.String r13 = r0.LIZ()
            X.0UcO r0 = r10.LIZLLL()
            java.lang.String r17 = r0.LJFF()
            boolean r16 = r10.LIZ()
            X.0UcO r0 = r10.LIZLLL()
            int r12 = r0.LJ()
            X.0UcO r0 = r10.LIZLLL()
            int r15 = r0.LIZJ()
            X.0UcO r0 = r10.LIZLLL()
            int r14 = r0.LIZLLL()
            X.15Zb r11 = new X.15Zb
            r11.<init>(r12, r13, r14, r15, r16, r17)
            java.lang.Integer r9 = r10.LIZIZ()
            if (r9 == 0) goto L6f
            com.ss.android.ugc.aweme.im.streak.fake.define.ContinueChatAction r8 = com.ss.android.ugc.aweme.im.streak.fake.define.ContinueChatAction.PLUS_DAYS
            java.lang.Integer r0 = r8.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 == 0) goto L6f
        L5e:
            r1.<init>(r11, r8)
            int r0 = r10.LJ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.put(r0, r1)
            int r6 = r6 + 1
            goto L15
        L6f:
            r8 = 0
            goto L5e
        L71:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r8 = r3.length
        L77:
            if (r2 >= r8) goto La9
            r7 = r3[r2]
            java.lang.Integer r0 = r7.LIZJ()
            java.lang.Object r6 = r4.get(r0)
            X.0UcP r6 = (X.C780260UcP) r6
            java.lang.Integer r0 = r7.LJFF()
            java.lang.Object r1 = r4.get(r0)
            X.0UcP r1 = (X.C780260UcP) r1
            int r0 = r7.LJ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r4.get(r0)
            X.0UcP r0 = (X.C780260UcP) r0
            if (r0 == 0) goto La6
            r0.LIZLLL = r6
            r0.LIZJ = r1
            r9.add(r0)
        La6:
            int r2 = r2 + 1
            goto L77
        La9:
            r5.LIZ = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph.<init>():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C780260UcP r6, kotlin.coroutines.Continuation<? super X.C780260UcP> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$continueAchieve$1
            if (r0 == 0) goto L49
            r4 = r7
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$continueAchieve$1 r4 = (com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$continueAchieve$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L49
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L29
            if (r0 != r2) goto L4f
            java.lang.Object r6 = r4.L$0
            X.0UcP r6 = (X.C780260UcP) r6
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            X.0UcP r0 = r6.LIZLLL
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "FakeStateGraphManager continueAchieve: "
            r1.append(r0)
            X.0UcP r0 = r6.LIZLLL
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.L$0 = r6
            r4.label = r2
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZ(r0, r4)
            if (r0 != r3) goto L26
            return r3
        L49:
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$continueAchieve$1 r4 = new com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$continueAchieve$1
            r4.<init>(r5, r7)
            goto L12
        L4f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph.LIZ(X.0UcP, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C20582415Zb r7, kotlin.coroutines.Continuation<? super X.C780260UcP> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$match$1
            if (r0 == 0) goto L60
            r5 = r8
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$match$1 r5 = (com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$match$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L60
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L25
            if (r0 != r3) goto L66
            java.lang.Object r2 = r5.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L24:
            return r2
        L25:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.List<X.0UcP> r0 = r6.LIZ
            java.util.Iterator r1 = r0.iterator()
        L2e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r2 = r1.next()
            r0 = r2
            X.0UcP r0 = (X.C780260UcP) r0
            X.15Zb r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L2e
        L43:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "FakeStateGraphManager match: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.L$0 = r2
            r5.label = r3
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZ(r0, r5)
            if (r0 != r4) goto L24
            return r4
        L5e:
            r2 = 0
            goto L43
        L60:
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$match$1 r5 = new com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$match$1
            r5.<init>(r6, r8)
            goto L12
        L66:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph.LIZIZ(X.15Zb, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C780260UcP r7, kotlin.coroutines.Continuation<? super java.util.List<X.C780260UcP>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$printStateList$1
            if (r0 == 0) goto L50
            r5 = r8
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$printStateList$1 r5 = (com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$printStateList$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L50
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L25
            if (r0 != r3) goto L56
            java.lang.Object r2 = r5.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L24:
            return r2
        L25:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L2d:
            if (r7 == 0) goto L35
            r2.add(r7)
            X.0UcP r7 = r7.LIZJ
            goto L2d
        L35:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "FakeStateGraphManager printStateList: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.L$0 = r2
            r5.label = r3
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZ(r0, r5)
            if (r0 != r4) goto L24
            return r4
        L50:
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$printStateList$1 r5 = new com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph$printStateList$1
            r5.<init>(r6, r8)
            goto L12
        L56:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph.LIZJ(X.0UcP, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
