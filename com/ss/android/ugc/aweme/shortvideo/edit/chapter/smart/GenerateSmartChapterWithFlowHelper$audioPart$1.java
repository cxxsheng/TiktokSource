package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C407880FsF;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$audioPart$1", f = "GenerateSmartChapterWithFlowHelper.kt", i = {0, 1, 1, 2}, l = {441, 445, 452, 453}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "startUploadAudioToTosTime", "$this$flow"}, s = {"L$0", "L$0", "J$0", "L$0"})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$audioPart$1 extends SuspendLambda implements Function2<FlowCollector<? super C407880FsF>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $videoDuration;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$audioPart$1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, long j, Continuation<? super GenerateSmartChapterWithFlowHelper$audioPart$1> continuation) {
        super(2, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
        this.$videoDuration = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GenerateSmartChapterWithFlowHelper$audioPart$1 generateSmartChapterWithFlowHelper$audioPart$1 = new GenerateSmartChapterWithFlowHelper$audioPart$1(this.this$0, this.$videoDuration, continuation);
        generateSmartChapterWithFlowHelper$audioPart$1.L$0 = obj;
        return generateSmartChapterWithFlowHelper$audioPart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C407880FsF> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r6 = 4
            r8 = 3
            r7 = 2
            r3 = 1
            if (r0 == 0) goto L1a
            if (r0 == r3) goto L30
            if (r0 == r7) goto L4c
            if (r0 == r8) goto L7f
            if (r0 != r6) goto L92
            kotlin.ResultKt.throwOnFailure(r13)
        L17:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1a:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r4 = r12.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r2 = r12.this$0
            long r0 = r12.$videoDuration
            r12.L$0 = r4
            r12.label = r3
            java.lang.Object r13 = r2.LJIIJ(r0, r12)
            if (r13 != r5) goto L37
            return r5
        L30:
            java.lang.Object r4 = r12.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r13)
        L37:
            java.lang.String r13 = (java.lang.String) r13
            long r2 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r0 = r12.this$0
            r12.L$0 = r4
            r12.J$0 = r2
            r12.label = r7
            java.lang.Object r13 = r0.LJIL(r13, r12)
            if (r13 != r5) goto L55
            return r5
        L4c:
            long r2 = r12.J$0
            java.lang.Object r4 = r12.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r13)
        L55:
            X.0LSu r13 = (X.C547570LSu) r13
            boolean r0 = r13.LIZ
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r1 = r12.this$0
            java.lang.String r0 = r13.LIZIZ
            r1.LJIIIIZZ = r0
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r2
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LJI = r0
        L68:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r0 = r12.this$0
            r12.L$0 = r4
            r12.label = r8
            r0.LJJ = r7
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion r7 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi.LIZ
            java.lang.String r8 = r0.LJII
            java.lang.String r11 = r0.LJIIIIZZ
            long r9 = r0.LJIJJ
            java.lang.Object r13 = r7.LIZJ(r8, r9, r11, r12)
            if (r13 != r5) goto L86
            return r5
        L7f:
            java.lang.Object r4 = r12.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r13)
        L86:
            r0 = 0
            r12.L$0 = r0
            r12.label = r6
            java.lang.Object r0 = r4.emit(r13, r12)
            if (r0 != r5) goto L17
            return r5
        L92:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$audioPart$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
