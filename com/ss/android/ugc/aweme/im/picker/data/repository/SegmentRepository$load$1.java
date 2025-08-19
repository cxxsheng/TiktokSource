package com.ss.android.ugc.aweme.im.picker.data.repository;

import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository", f = "SegmentRepository.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "load-BWLJW6A", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SegmentRepository$load$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SegmentRepository<DataType> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentRepository$load$1(SegmentRepository<DataType> segmentRepository, Continuation<? super SegmentRepository$load$1> continuation) {
        super(continuation);
        this.this$0 = segmentRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLJFF = this.this$0.LJFF(false, false, 0, this);
        return objLJFF == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLJFF : Result.m1865boximpl(objLJFF);
    }
}
