package com.ss.android.ugc.aweme.mate.apply;

import X.InterfaceC391130FFc;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.MateApplyEzPagingSource$requestApplyList$2", f = "MateApplyEzPagingSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MateApplyEzPagingSource$requestApplyList$2 extends SuspendLambda implements Function3<FlowCollector<? super MateApplyListResponse>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<EzPagingResult<Long, InterfaceC391130FFc>> $result;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateApplyEzPagingSource$requestApplyList$2(Ref.ObjectRef<EzPagingResult<Long, InterfaceC391130FFc>> objectRef, Continuation<? super MateApplyEzPagingSource$requestApplyList$2> continuation) {
        super(3, continuation);
        this.$result = objectRef;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super MateApplyListResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        MateApplyEzPagingSource$requestApplyList$2 mateApplyEzPagingSource$requestApplyList$2 = new MateApplyEzPagingSource$requestApplyList$2(this.$result, continuation);
        mateApplyEzPagingSource$requestApplyList$2.L$0 = th;
        return mateApplyEzPagingSource$requestApplyList$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.bytedance.ies.ezlist.paging.EzPagingResult$Error] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = (Throwable) this.L$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestApplyList error: ");
            sb.append(th.getMessage());
            RelationLog.LIZ("Social_Friends_MateApplyEzPagingSource", StringBuilderCache.release(sb));
            this.$result.element = EzPagingResult.Companion.error(th);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
