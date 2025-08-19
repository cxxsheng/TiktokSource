package com.bytedance.creativex.recorder.beauty;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.creativex.recorder.beauty.CKRecordEffectOperationApi$checkComposerNodeExclusionSync$exclusionResult$1", f = "CKBeautyRecordCoreComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class CKRecordEffectOperationApi$checkComposerNodeExclusionSync$exclusionResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super int[][]>, Object> {
    public final /* synthetic */ String[] $nodeKeys;
    public final /* synthetic */ String[] $nodePaths;
    public int label;
    public final /* synthetic */ CKRecordEffectOperationApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKRecordEffectOperationApi$checkComposerNodeExclusionSync$exclusionResult$1(CKRecordEffectOperationApi cKRecordEffectOperationApi, String[] strArr, String[] strArr2, Continuation<? super CKRecordEffectOperationApi$checkComposerNodeExclusionSync$exclusionResult$1> continuation) {
        super(2, continuation);
        this.this$0 = cKRecordEffectOperationApi;
        this.$nodePaths = strArr;
        this.$nodeKeys = strArr2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CKRecordEffectOperationApi$checkComposerNodeExclusionSync$exclusionResult$1(this.this$0, this.$nodePaths, this.$nodeKeys, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super int[][]> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.LIZ.LJJJLIIL(this.$nodePaths, this.$nodeKeys);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
