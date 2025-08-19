package com.ss.android.ugc.aweme.challenge.record.actions;

import X.InterfaceC1331040kdH;

/* loaded from: classes22.dex */
public final class ChallengeRecordLiveRecord$action$1 implements InterfaceC1331040kdH {
    public static final ChallengeRecordLiveRecord$action$1 LIZ = new ChallengeRecordLiveRecord$action$1();

    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    @Override // X.InterfaceC1331040kdH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1331140kdR r9, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordLiveRecord$action$1$tryAction$1
            if (r0 == 0) goto L7a
            r5 = r10
            com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordLiveRecord$action$1$tryAction$1 r5 = (com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordLiveRecord$action$1$tryAction$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7a
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L38
            if (r0 != r3) goto L80
            java.lang.Object r9 = r5.L$0
            X.0kdR r9 = (X.C1331140kdR) r9
            kotlin.ResultKt.throwOnFailure(r1)
        L27:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L33
            X.0kch r0 = r9.LIZLLL
            r0.LIZ = r4
        L33:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion r2 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.LIZ
            X.0kdN r0 = r9.LIZJ
            com.ss.android.ugc.aweme.discover.model.Challenge r7 = r0.LIZIZ
            r2.getClass()
            r1 = 0
            if (r7 == 0) goto L88
            com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask r0 = r7.getCommerceChallengeTask()
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask r0 = r7.getCommerceChallengeTask()
            if (r0 == 0) goto L57
            java.lang.String r1 = r0.getId()
        L57:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L88
            com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask r0 = r7.getCommerceChallengeTask()
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.discover.model.LiveRecord r0 = r0.getLiveRecord()
            if (r0 == 0) goto L88
            X.0kdN r0 = r9.LIZJ
            android.app.Activity r1 = r0.LIZ
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r0.LIZIZ
            r5.L$0 = r9
            r5.label = r3
            java.lang.Object r1 = r2.LIZ(r1, r0, r5)
            if (r1 != r6) goto L27
            return r6
        L7a:
            com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordLiveRecord$action$1$tryAction$1 r5 = new com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordLiveRecord$action$1$tryAction$1
            r5.<init>(r8, r10)
            goto L12
        L80:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L88:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordLiveRecord$action$1.LIZ(X.0kdR, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
