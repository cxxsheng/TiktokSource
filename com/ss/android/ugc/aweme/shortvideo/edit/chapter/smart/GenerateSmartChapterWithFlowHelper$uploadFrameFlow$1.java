package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C407880FsF;
import androidx.lifecycle.LifecycleCoroutineScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$uploadFrameFlow$1", f = "GenerateSmartChapterWithFlowHelper.kt", i = {0, 1}, l = {353, 354, 355}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$uploadFrameFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super C407880FsF>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LifecycleCoroutineScope $lifecycleScope;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$uploadFrameFlow$1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, LifecycleCoroutineScope lifecycleCoroutineScope, Continuation<? super GenerateSmartChapterWithFlowHelper$uploadFrameFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
        this.$lifecycleScope = lifecycleCoroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GenerateSmartChapterWithFlowHelper$uploadFrameFlow$1 generateSmartChapterWithFlowHelper$uploadFrameFlow$1 = new GenerateSmartChapterWithFlowHelper$uploadFrameFlow$1(this.this$0, this.$lifecycleScope, continuation);
        generateSmartChapterWithFlowHelper$uploadFrameFlow$1.L$0 = obj;
        return generateSmartChapterWithFlowHelper$uploadFrameFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C407880FsF> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 3
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L17
            if (r0 == r3) goto L2d
            if (r0 == r4) goto L41
            if (r0 != r5) goto L54
            kotlin.ResultKt.throwOnFailure(r8)
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r1 = r7.this$0
            androidx.lifecycle.LifecycleCoroutineScope r0 = r7.$lifecycleScope
            r7.L$0 = r2
            r7.label = r3
            java.lang.Object r0 = r1.LJIJJ(r0, r7)
            if (r0 != r6) goto L34
            return r6
        L2d:
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r8)
        L34:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r0 = r7.this$0
            r7.L$0 = r2
            r7.label = r4
            java.lang.Object r8 = r0.LJIJJLI(r7)
            if (r8 != r6) goto L48
            return r6
        L41:
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r8)
        L48:
            r0 = 0
            r7.L$0 = r0
            r7.label = r5
            java.lang.Object r0 = r2.emit(r8, r7)
            if (r0 != r6) goto L14
            return r6
        L54:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$uploadFrameFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
