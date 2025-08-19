package com.bytedance.creativex.recorder.beauty;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.creativex.recorder.beauty.CKRecordEffectOperationApi", f = "CKBeautyRecordCoreComponent.kt", i = {0, 0}, l = {161}, m = "checkComposerNodeExclusionSync", n = {"nodeCKBeauties", "exclusionData"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
public final class CKRecordEffectOperationApi$checkComposerNodeExclusionSync$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CKRecordEffectOperationApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKRecordEffectOperationApi$checkComposerNodeExclusionSync$1(CKRecordEffectOperationApi cKRecordEffectOperationApi, Continuation<? super CKRecordEffectOperationApi$checkComposerNodeExclusionSync$1> continuation) {
        super(continuation);
        this.this$0 = cKRecordEffectOperationApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
