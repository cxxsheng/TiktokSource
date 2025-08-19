package com.ss.android.ugc.aweme.shortvideo.ckbeauty;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyEffectOperationApi$checkComposerNodeExclusionSync$exclusionResult$1", f = "CKRecordBeautyEffectOperationApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class CKRecordBeautyEffectOperationApi$checkComposerNodeExclusionSync$exclusionResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super int[][]>, Object> {
    public final /* synthetic */ String[] $nodeKeys;
    public final /* synthetic */ String[] $nodePaths;
    public int label;
    public final /* synthetic */ CKRecordBeautyEffectOperationApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKRecordBeautyEffectOperationApi$checkComposerNodeExclusionSync$exclusionResult$1(CKRecordBeautyEffectOperationApi cKRecordBeautyEffectOperationApi, String[] strArr, String[] strArr2, Continuation<? super CKRecordBeautyEffectOperationApi$checkComposerNodeExclusionSync$exclusionResult$1> continuation) {
        super(2, continuation);
        this.this$0 = cKRecordBeautyEffectOperationApi;
        this.$nodePaths = strArr;
        this.$nodeKeys = strArr2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CKRecordBeautyEffectOperationApi$checkComposerNodeExclusionSync$exclusionResult$1(this.this$0, this.$nodePaths, this.$nodeKeys, continuation);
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
