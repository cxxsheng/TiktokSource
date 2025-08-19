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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$videoPart$1", f = "GenerateSmartChapterWithFlowHelper.kt", i = {0, 1, 3, 4, 6, 7}, l = {466, 467, 468, 471, 472, 473, 476, 480, 481}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow", "$this$flow", "$this$flow", "$this$flow"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$videoPart$1 extends SuspendLambda implements Function2<FlowCollector<? super C407880FsF>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LifecycleCoroutineScope $lifecycleScope;
    public final /* synthetic */ long $videoDuration;
    public final /* synthetic */ int $videoHeight;
    public final /* synthetic */ int $videoWidth;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$videoPart$1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, LifecycleCoroutineScope lifecycleCoroutineScope, int i, int i2, long j, Continuation<? super GenerateSmartChapterWithFlowHelper$videoPart$1> continuation) {
        super(2, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
        this.$lifecycleScope = lifecycleCoroutineScope;
        this.$videoWidth = i;
        this.$videoHeight = i2;
        this.$videoDuration = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GenerateSmartChapterWithFlowHelper$videoPart$1 generateSmartChapterWithFlowHelper$videoPart$1 = new GenerateSmartChapterWithFlowHelper$videoPart$1(this.this$0, this.$lifecycleScope, this.$videoWidth, this.$videoHeight, this.$videoDuration, continuation);
        generateSmartChapterWithFlowHelper$videoPart$1.L$0 = obj;
        return generateSmartChapterWithFlowHelper$videoPart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C407880FsF> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$videoPart$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
