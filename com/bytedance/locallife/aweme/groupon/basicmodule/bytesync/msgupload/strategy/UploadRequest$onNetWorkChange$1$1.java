package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy;

import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.UploadMsgData;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy.UploadRequest$onNetWorkChange$1$1", f = "UploadRequest.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class UploadRequest$onNetWorkChange$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<UploadMsgData> $it;
    public int label;
    public final /* synthetic */ UploadRequest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadRequest$onNetWorkChange$1$1(UploadRequest uploadRequest, List<UploadMsgData> list, Continuation<? super UploadRequest$onNetWorkChange$1$1> continuation) {
        super(2, continuation);
        this.this$0 = uploadRequest;
        this.$it = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadRequest$onNetWorkChange$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            this.this$0.LIZJ(this.$it);
            UploadRequest uploadRequest = this.this$0;
            List<UploadMsgData> list = this.$it;
            Map<String, ? extends Object> map = uploadRequest.LJFF;
            this.label = 1;
            if (uploadRequest.LIZIZ(list, map, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
