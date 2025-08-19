package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C407880FsF;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$generateChapter$4", f = "GenerateSmartChapterWithFlowHelper.kt", i = {}, l = {531}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$generateChapter$4 extends SuspendLambda implements Function3<FlowCollector<? super C407880FsF>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$generateChapter$4(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, Continuation<? super GenerateSmartChapterWithFlowHelper$generateChapter$4> continuation) {
        super(3, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super C407880FsF> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        GenerateSmartChapterWithFlowHelper$generateChapter$4 generateSmartChapterWithFlowHelper$generateChapter$4 = new GenerateSmartChapterWithFlowHelper$generateChapter$4(this.this$0, continuation);
        generateSmartChapterWithFlowHelper$generateChapter$4.L$0 = th;
        return generateSmartChapterWithFlowHelper$generateChapter$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = this.this$0;
            this.label = 1;
            if (generateSmartChapterWithFlowHelper.LJIILL(SmartChapterMobUtil.ResultType.FAIL, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
