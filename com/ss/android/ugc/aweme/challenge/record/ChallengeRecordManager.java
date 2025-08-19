package com.ss.android.ugc.aweme.challenge.record;

import com.bytedance.ies.ugc.aweme.category.utils.LazySuspend;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;

/* loaded from: classes22.dex */
public final class ChallengeRecordManager {
    public static final ChallengeRecordManager LIZ = new ChallengeRecordManager();
    public static final LazySuspend<IExternalService> LIZIZ = new LazySuspend<>(new ChallengeRecordManager$externalService$1(null));
    public static final LazySuspend<AsyncAVService> LIZJ = new LazySuspend<>(new ChallengeRecordManager$asyncAVService$1(null));

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0078 -> B:11:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1330680kch r11, X.C1331100kdN r12, java.util.List<? extends X.InterfaceC1331040kdH> r13, kotlin.coroutines.Continuation<? super X.C1330680kch> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager$startRecord$1
            if (r0 == 0) goto L7b
            r8 = r14
            com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager$startRecord$1 r8 = (com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager$startRecord$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7b
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r1 = r8.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 1
            if (r0 == 0) goto L3d
            if (r0 != r7) goto L81
            java.lang.Object r6 = r8.L$3
            X.0kdR r6 = (X.C1331140kdR) r6
            java.lang.Object r5 = r8.L$2
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r12 = r8.L$1
            X.0kdN r12 = (X.C1331100kdN) r12
            java.lang.Object r11 = r8.L$0
            X.0kch r11 = (X.C1330680kch) r11
            kotlin.ResultKt.throwOnFailure(r1)
        L32:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L44
            X.0kch r0 = r6.LIZLLL
            return r0
        L3d:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.Iterator r5 = r13.iterator()
        L44:
            boolean r0 = r5.hasNext()
            r4 = 0
            if (r0 == 0) goto L89
            java.lang.Object r3 = r5.next()
            X.0kdH r3 = (X.InterfaceC1331040kdH) r3
            boolean r0 = r11.LIZ
            r11.getClass()
            X.0kch r2 = new X.0kch
            r2.<init>(r0)
            X.0kdR r6 = new X.0kdR
            com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager$createScope$1 r1 = new com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager$createScope$1
            r1.<init>(r4)
            com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager$createScope$2 r0 = new com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager$createScope$2
            r0.<init>(r4)
            r6.<init>(r1, r0, r12, r2)
            r8.L$0 = r11
            r8.L$1 = r12
            r8.L$2 = r5
            r8.L$3 = r6
            r8.label = r7
            java.lang.Object r1 = r3.LIZ(r6, r8)
            if (r1 != r9) goto L32
            return r9
        L7b:
            com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager$startRecord$1 r8 = new com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager$startRecord$1
            r8.<init>(r10, r14)
            goto L12
        L81:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L89:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager.LIZ(X.0kch, X.0kdN, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
