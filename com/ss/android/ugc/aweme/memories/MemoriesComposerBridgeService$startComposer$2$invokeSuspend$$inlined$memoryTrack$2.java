package com.ss.android.ugc.aweme.memories;

import com.ss.android.ugc.aweme.port.BridgeCallback;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS4S1300100_12;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.MemoriesComposerBridgeService$startComposer$2$invokeSuspend$$inlined$memoryTrack$2", f = "MemoriesComposerBridgeService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoriesComposerBridgeService$startComposer$2$invokeSuspend$$inlined$memoryTrack$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BridgeCallback $bridgeCallback$inlined;
    public final /* synthetic */ long $duration;
    public final /* synthetic */ Ref.ObjectRef $editorRef$inlined;
    public final /* synthetic */ Ref.ObjectRef $infiniEditorRef$inlined;
    public final /* synthetic */ String $stage;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesComposerBridgeService$startComposer$2$invokeSuspend$$inlined$memoryTrack$2(String str, long j, Continuation continuation, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, BridgeCallback bridgeCallback) {
        super(2, continuation);
        this.$stage = str;
        this.$duration = j;
        this.$editorRef$inlined = objectRef;
        this.$infiniEditorRef$inlined = objectRef2;
        this.$bridgeCallback$inlined = bridgeCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesComposerBridgeService$startComposer$2$invokeSuspend$$inlined$memoryTrack$2(this.$stage, this.$duration, continuation, this.$editorRef$inlined, this.$infiniEditorRef$inlined, this.$bridgeCallback$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CreativeMonitorExperiment.LJII("memory_aggregate_track", new ALambdaS4S1300100_12(this.$stage, this.$duration, this.$editorRef$inlined, this.$infiniEditorRef$inlined, this.$bridgeCallback$inlined, 0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
