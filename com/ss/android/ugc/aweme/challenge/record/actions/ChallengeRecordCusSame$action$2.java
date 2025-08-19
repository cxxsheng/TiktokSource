package com.ss.android.ugc.aweme.challenge.record.actions;

import X.InterfaceC1331040kdH;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes22.dex */
public final class ChallengeRecordCusSame$action$2 implements InterfaceC1331040kdH {
    public final /* synthetic */ Function0<Bundle> LIZ;
    public final /* synthetic */ Function2<Integer, String, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public ChallengeRecordCusSame$action$2(Function0<Bundle> function0, Function2<? super Integer, ? super String, Unit> function2) {
        this.LIZ = function0;
        this.LIZIZ = function2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    @Override // X.InterfaceC1331040kdH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1331140kdR r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordCusSame$action$2$tryAction$1
            if (r0 == 0) goto L73
            r10 = r13
            com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordCusSame$action$2$tryAction$1 r10 = (com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordCusSame$action$2$tryAction$1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L73
            int r2 = r2 - r1
            r10.label = r2
        L12:
            java.lang.Object r3 = r10.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r1 = 1
            if (r0 == 0) goto L27
            if (r0 != r1) goto L79
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r0
        L27:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion r5 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.LIZ
            X.0kdN r0 = r12.LIZJ
            com.ss.android.ugc.aweme.discover.model.Challenge r4 = r0.LIZIZ
            r5.getClass()
            r3 = 0
            if (r4 == 0) goto L86
            java.lang.Integer r0 = r4.getMvType()
            if (r0 == 0) goto L86
            int r0 = r0.intValue()
            if (r0 != r1) goto L86
            java.lang.String r0 = r4.getMvId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L86
            X.0kdN r0 = r12.LIZJ
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r0.LIZIZ
            java.lang.String r6 = r0.getMvId()
            if (r6 == 0) goto L81
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)
            if (r0 != 0) goto L81
            X.0kdN r0 = r12.LIZJ
            android.app.Activity r7 = r0.LIZ
            kotlin.jvm.functions.Function0<android.os.Bundle> r0 = r11.LIZ
            java.lang.Object r8 = r0.invoke()
            android.os.Bundle r8 = (android.os.Bundle) r8
            kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit> r9 = r11.LIZIZ
            r10.label = r1
            java.lang.Object r0 = r5.LJ(r6, r7, r8, r9, r10)
            if (r0 != r2) goto L22
            return r2
        L73:
            com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordCusSame$action$2$tryAction$1 r10 = new com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordCusSame$action$2$tryAction$1
            r10.<init>(r11, r13)
            goto L12
        L79:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L81:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        L86:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.record.actions.ChallengeRecordCusSame$action$2.LIZ(X.0kdR, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
