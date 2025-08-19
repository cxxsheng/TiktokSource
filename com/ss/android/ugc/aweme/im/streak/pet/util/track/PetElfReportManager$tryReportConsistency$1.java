package com.ss.android.ugc.aweme.im.streak.pet.util.track;

import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager$tryReportConsistency$1", f = "PetElfReportManager.kt", i = {}, l = {56, 57, 58, GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class PetElfReportManager$tryReportConsistency$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetElfReportManager$tryReportConsistency$1(String str, Continuation<? super PetElfReportManager$tryReportConsistency$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PetElfReportManager$tryReportConsistency$1(this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r5 = 4
            r6 = 3
            r7 = 2
            r9 = 1
            if (r0 == 0) goto L1a
            if (r0 == r9) goto L56
            if (r0 == r7) goto L79
            if (r0 == r6) goto L87
            if (r0 != r5) goto L9c
            kotlin.ResultKt.throwOnFailure(r11)
        L17:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1a:
            kotlin.ResultKt.throwOnFailure(r11)
            X.0vUl r2 = X.C1748600vUl.LIZ
            java.lang.String r1 = "PetElfReport tryReportConsistency"
            java.lang.String r0 = r10.$conversationId
            X.C1748600vUl.LJFF(r2, r1, r0, r5)
            java.lang.String r8 = r10.$conversationId
            r10.label = r9
            kotlinx.coroutines.CancellableContinuationImpl r3 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r10)
            r3.<init>(r0, r9)
            r3.initCancellability()
            com.ss.android.ugc.aweme.im.streak.StreakDataFinder r2 = com.ss.android.ugc.aweme.im.streak.StreakDataFinder.LIZ
            kotlin.jvm.internal.ALambdaS907S0100000_23 r1 = new kotlin.jvm.internal.ALambdaS907S0100000_23
            r0 = 431(0x1af, float:6.04E-43)
            r1.<init>(r3, r0)
            r2.getClass()
            r0 = 0
            com.ss.android.ugc.aweme.im.streak.StreakDataFinder.LIZLLL(r8, r1, r0)
            java.lang.Object r11 = r3.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r11 != r0) goto L53
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r10)
        L53:
            if (r11 != r4) goto L59
            return r4
        L56:
            kotlin.ResultKt.throwOnFailure(r11)
        L59:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r0 = r11.booleanValue()
            if (r0 != 0) goto L64
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L64:
            X.0b3x r0 = com.ss.android.ugc.aweme.im.streak.pet.settings.IMPetSLOReportSettings.LIZ()
            long r2 = r0.LIZ()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
            r10.label = r7
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r10)
            if (r0 != r4) goto L7c
            return r4
        L79:
            kotlin.ResultKt.throwOnFailure(r11)
        L7c:
            java.lang.String r0 = r10.$conversationId
            r10.label = r6
            java.lang.Object r11 = com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt.LIZIZ(r0, r10)
            if (r11 != r4) goto L8a
            return r4
        L87:
            kotlin.ResultKt.throwOnFailure(r11)
        L8a:
            com.bytedance.im.core.model.Conversation r11 = (com.bytedance.im.core.model.Conversation) r11
            if (r11 != 0) goto L91
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L91:
            com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager r0 = com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager.LIZ
            r10.label = r5
            java.lang.Object r0 = r0.LJ(r11, r10)
            if (r0 != r4) goto L17
            return r4
        L9c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager$tryReportConsistency$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
