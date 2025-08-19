package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.InterfaceC419650GQu;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$2$presetCreateObjectDeferred$1", f = "AIGCUgcFusionToolsDataComponent.kt", i = {}, l = {562}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$2$presetCreateObjectDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AIGCUgcFusionToolsPageCreateObjectAlbumData>, Object> {
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$2$presetCreateObjectDeferred$1(AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent, Continuation<? super AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$2$presetCreateObjectDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToolsDataComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsDataComponent$handleCachedAlbumAndRefImage$2$presetCreateObjectDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AIGCUgcFusionToolsPageCreateObjectAlbumData> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AIGCUgcFusionToolsPageCreateObjectAlbumData aIGCUgcFusionToolsPageCreateObjectAlbumData;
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
            AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent = this.this$0;
            InterfaceC419650GQu interfaceC419650GQu = aIGCUgcFusionToolsDataComponent.b.LJI;
            if (interfaceC419650GQu instanceof AIGCUgcFusionToolsPageCreateObjectAlbumData) {
                aIGCUgcFusionToolsPageCreateObjectAlbumData = (AIGCUgcFusionToolsPageCreateObjectAlbumData) interfaceC419650GQu;
            } else {
                aIGCUgcFusionToolsPageCreateObjectAlbumData = null;
            }
            this.label = 1;
            obj = aIGCUgcFusionToolsDataComponent.s0(aIGCUgcFusionToolsPageCreateObjectAlbumData, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
