package com.ss.android.ugc.aweme.im.streak.fake.process;

import X.C15NO;
import X.C20582515Zc;
import X.C793010Uwy;
import X.InterfaceC20582815Zf;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore;
import com.ss.android.ugc.aweme.im.streak.fake.config.StreakFakeOptSettings;
import com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt;
import com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FakeStreakDataHandler {
    public final C20582515Zc LIZ = new CommonFakeStore<FakeStreakInfo>() { // from class: X.15Zc
        public final String LIZIZ = "im_consecutive_chat_fake_streak_store";
        public final C20582615Zd LIZJ = new TypeToken<FakeStreakInfo>() { // from class: X.15Zd
        };

        @Override // com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore
        public final String LIZIZ() {
            return this.LIZIZ;
        }

        @Override // com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore
        public final TypeToken<FakeStreakInfo> LIZJ() {
            return this.LIZJ;
        }

        @Override // com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore
        public final Object LIZLLL(Object obj, Object obj2) {
            boolean z;
            Long lLJII;
            C15NO c15no;
            C15NO c15no2;
            FakeStreakInfo fakeStreakInfo = (FakeStreakInfo) obj;
            FakeStreakInfo fakeStreakInfo2 = (FakeStreakInfo) obj2;
            C20582415Zb c20582415ZbLIZJ = FakeExtKt.LIZJ(fakeStreakInfo.LIZJ());
            C20582415Zb c20582415ZbLIZJ2 = FakeExtKt.LIZJ(fakeStreakInfo2.LIZJ());
            if (c20582415ZbLIZJ.compareTo(c20582415ZbLIZJ2) >= 0) {
                if (Intrinsics.areEqual(c20582415ZbLIZJ, c20582415ZbLIZJ2)) {
                    if (!((Boolean) StreakFakeOptSettings.LIZ.getValue()).booleanValue()) {
                        List<C15NO> listLIZJ = fakeStreakInfo2.LIZJ();
                        Long lLJII2 = null;
                        if (listLIZJ != null && (c15no2 = (C15NO) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) != null) {
                            lLJII = c15no2.LJII();
                        } else {
                            lLJII = null;
                        }
                        long jLIZJ = C1749990vX0.LIZJ(lLJII);
                        List<C15NO> listLIZJ2 = fakeStreakInfo.LIZJ();
                        if (listLIZJ2 != null && (c15no = (C15NO) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ2)) != null) {
                            lLJII2 = c15no.LJII();
                        }
                        if (jLIZJ >= C1749990vX0.LIZJ(lLJII2)) {
                        }
                    }
                    z = true;
                }
                z = false;
            } else {
                z = true;
            }
            return Boxing.boxBoolean(z);
        }
    };
    public final List<InterfaceC20582815Zf> LIZIZ = new ArrayList();
    public final C793010Uwy LIZJ = new CommonFakeStore<List<? extends C15NO>>() { // from class: X.0Uwy
        public final String LIZIZ = "im_consecutive_chat_fake_disruption_store";
        public final C793000Uwx LIZJ = new TypeToken<List<? extends C15NO>>() { // from class: X.0Uwx
        };

        @Override // com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore
        public final String LIZIZ() {
            return this.LIZIZ;
        }

        @Override // com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore
        public final TypeToken<List<? extends C15NO>> LIZJ() {
            return this.LIZJ;
        }
    };
    public final LRUCache<String, Long> LIZLLL = new LRUCache<>(100);

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r8, kotlin.coroutines.Continuation<? super java.util.List<X.C15NO>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$fetchExternalFakeData$1
            if (r0 == 0) goto L62
            r6 = r9
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$fetchExternalFakeData$1 r6 = (com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$fetchExternalFakeData$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L62
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r3 = 2
            r0 = 1
            if (r1 == 0) goto L28
            if (r1 == r0) goto L34
            if (r1 != r3) goto L68
            java.lang.Object r2 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r5)
        L27:
            return r2
        L28:
            kotlin.ResultKt.throwOnFailure(r5)
            r6.label = r0
            java.lang.Object r5 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZIZ(r8, r6)
            if (r5 != r4) goto L37
            return r4
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
        L37:
            com.bytedance.im.core.model.Conversation r5 = (com.bytedance.im.core.model.Conversation) r5
            r2 = 0
            if (r5 != 0) goto L3d
            return r2
        L3d:
            X.15NP r0 = X.C15NQ.LIZ(r5)
            if (r0 == 0) goto L47
            java.util.List r2 = r0.LIZLLL()
        L47:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fetchExternalFakeData: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.L$0 = r2
            r6.label = r3
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZ(r0, r6)
            if (r0 != r4) goto L27
            return r4
        L62:
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$fetchExternalFakeData$1 r6 = new com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$fetchExternalFakeData$1
            r6.<init>(r7, r9)
            goto L12
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.InterfaceC20582815Zf r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$registerFakeDataUpdateListener$1
            if (r0 == 0) goto L62
            r5 = r8
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$registerFakeDataUpdateListener$1 r5 = (com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$registerFakeDataUpdateListener$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L62
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L3c
            if (r0 != r2) goto L68
            java.lang.Object r7 = r5.L$1
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler r1 = (com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler) r1
            kotlin.ResultKt.throwOnFailure(r4)
        L28:
            java.util.List<X.15Zf> r0 = r1.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.contains(r7)
            if (r0 != 0) goto L39
            java.util.List<X.15Zf> r0 = r1.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r7)
        L39:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3c:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "registerFakeDataUpdateListener: "
            r1.append(r0)
            int r0 = r7.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.L$0 = r6
            r5.L$1 = r7
            r5.label = r2
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZ(r0, r5)
            if (r0 != r3) goto L60
            return r3
        L60:
            r1 = r6
            goto L28
        L62:
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$registerFakeDataUpdateListener$1 r5 = new com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$registerFakeDataUpdateListener$1
            r5.<init>(r6, r8)
            goto L12
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler.LIZLLL(X.15Zf, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0167 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0205 A[LOOP:0: B:85:0x01ff->B:87:0x0205, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r23, kotlin.coroutines.Continuation<? super java.util.List<X.C15NO>> r24) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler.LIZJ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0217 A[LOOP:0: B:66:0x0211->B:68:0x0217, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r12, java.util.List<X.C15NO> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler.LJ(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0295 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b5 A[LOOP:0: B:108:0x02af->B:110:0x02b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0309 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x032a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x033e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034a A[LOOP:1: B:126:0x0344->B:128:0x034a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026b  */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$FakeCleanSource] */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$FakeCleanSource] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$FakeCleanSource] */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$FakeCleanSource] */
    /* JADX WARN: Type inference failed for: r0v66, types: [T, com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter$FakeCleanSource] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r24, com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakInfo r25, X.C15NP r26, kotlin.coroutines.Continuation<? super java.lang.Boolean> r27) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler.LIZ(java.lang.String, com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakInfo, X.15NP, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
