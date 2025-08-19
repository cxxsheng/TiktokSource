package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C407880FsF;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$uploadAudioFlow$1", f = "GenerateSmartChapterWithFlowHelper.kt", i = {0, 0, 1, 2}, l = {306, 312, 313, 314}, m = "invokeSuspend", n = {"$this$flow", "uploadAudioToTosStart", "$this$flow", "$this$flow"}, s = {"L$0", "J$0", "L$0", "L$0"})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$uploadAudioFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super C407880FsF>, Continuation<? super Unit>, Object> {
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$uploadAudioFlow$1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, Continuation<? super GenerateSmartChapterWithFlowHelper$uploadAudioFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GenerateSmartChapterWithFlowHelper$uploadAudioFlow$1 generateSmartChapterWithFlowHelper$uploadAudioFlow$1 = new GenerateSmartChapterWithFlowHelper$uploadAudioFlow$1(this.this$0, continuation);
        generateSmartChapterWithFlowHelper$uploadAudioFlow$1.L$0 = obj;
        return generateSmartChapterWithFlowHelper$uploadAudioFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C407880FsF> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            r9 = r16
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r13 = r15
            int r0 = r13.label
            r3 = 4
            r8 = 3
            r14 = 2
            r7 = 1
            if (r0 == 0) goto L1d
            if (r0 == r7) goto L39
            if (r0 == r14) goto L69
            if (r0 == r8) goto L87
            if (r0 != r3) goto L9a
            kotlin.ResultKt.throwOnFailure(r9)
        L1a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r1 = r13.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            long r4 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r6 = r13.this$0
            java.lang.String r0 = r6.LJIIJJI
            r13.L$0 = r1
            r13.J$0 = r4
            r13.label = r7
            java.lang.Object r9 = r6.LJIL(r0, r13)
            if (r9 != r2) goto L42
            return r2
        L39:
            long r4 = r13.J$0
            java.lang.Object r1 = r13.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r9)
        L42:
            X.0LSu r9 = (X.C547570LSu) r9
            boolean r0 = r9.LIZ
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r6 = r13.this$0
            java.lang.String r0 = r9.LIZIZ
            r6.LJIIIIZZ = r0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LIZ
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r4
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LJI = r6
        L57:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r9 = r13.this$0
            r10 = 30
            r11 = 0
            int r12 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJJIIJZLJL
            r13.L$0 = r1
            r13.label = r14
            java.lang.Object r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJIILJJIL(r9, r10, r11, r12, r13, r14)
            if (r0 != r2) goto L70
            return r2
        L69:
            java.lang.Object r1 = r13.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r9)
        L70:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r0 = r13.this$0
            r13.L$0 = r1
            r13.label = r8
            r0.LJJ = r14
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion r8 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi.LIZ
            java.lang.String r9 = r0.LJII
            java.lang.String r12 = r0.LJIIIIZZ
            long r10 = r0.LJIJJ
            java.lang.Object r9 = r8.LIZJ(r9, r10, r12, r13)
            if (r9 != r2) goto L8e
            return r2
        L87:
            java.lang.Object r1 = r13.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r9)
        L8e:
            r0 = 0
            r13.L$0 = r0
            r13.label = r3
            java.lang.Object r0 = r1.emit(r9, r13)
            if (r0 != r2) goto L1a
            return r2
        L9a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$uploadAudioFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
