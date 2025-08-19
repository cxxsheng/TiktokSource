package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$2", f = "AIGCUgcFusionToolsDataComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$2 extends SuspendLambda implements Function2<AIGCUgcFusionToolsPageCreateObjectAlbumData, Continuation<? super Unit>, Object> {
    public int label;

    public AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$2(Continuation<? super AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AIGCUgcFusionToolsPageCreateObjectAlbumData aIGCUgcFusionToolsPageCreateObjectAlbumData, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(aIGCUgcFusionToolsPageCreateObjectAlbumData, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
