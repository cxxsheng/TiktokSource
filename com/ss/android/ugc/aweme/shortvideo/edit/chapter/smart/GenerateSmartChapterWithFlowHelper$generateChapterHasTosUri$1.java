package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C407880FsF;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$generateChapterHasTosUri$1", f = "GenerateSmartChapterWithFlowHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class GenerateSmartChapterWithFlowHelper$generateChapterHasTosUri$1 extends SuspendLambda implements Function2<Flow<? extends C407880FsF>, Continuation<? super Flow<? extends C407880FsF>>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public GenerateSmartChapterWithFlowHelper$generateChapterHasTosUri$1(Continuation<? super GenerateSmartChapterWithFlowHelper$generateChapterHasTosUri$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GenerateSmartChapterWithFlowHelper$generateChapterHasTosUri$1 generateSmartChapterWithFlowHelper$generateChapterHasTosUri$1 = new GenerateSmartChapterWithFlowHelper$generateChapterHasTosUri$1(continuation);
        generateSmartChapterWithFlowHelper$generateChapterHasTosUri$1.L$0 = obj;
        return generateSmartChapterWithFlowHelper$generateChapterHasTosUri$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Flow<? extends C407880FsF> flow, Continuation<? super Flow<? extends C407880FsF>> continuation) {
        return invoke2((Flow<C407880FsF>) flow, (Continuation<? super Flow<C407880FsF>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Flow<C407880FsF> flow, Continuation<? super Flow<C407880FsF>> continuation) {
        return ((BaseContinuationImpl) create(flow, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.L$0;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
