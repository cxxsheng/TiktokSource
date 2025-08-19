package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy;

import X.C02HL;
import android.content.Context;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.UploadMsgData;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy.HttpUpload$coldStartUpload$1", f = "HttpUpload.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HttpUpload$coldStartUpload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ HttpUpload this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpUpload$coldStartUpload$1(HttpUpload httpUpload, Context context, Continuation<? super HttpUpload$coldStartUpload$1> continuation) {
        super(2, continuation);
        this.this$0 = httpUpload;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HttpUpload$coldStartUpload$1 httpUpload$coldStartUpload$1 = new HttpUpload$coldStartUpload$1(this.this$0, this.$context, continuation);
        httpUpload$coldStartUpload$1.L$0 = obj;
        return httpUpload$coldStartUpload$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<UploadMsgData> listLIZ;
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
            Object obj2 = this.L$0;
            new Ref.ObjectRef();
            synchronized (obj2) {
                listLIZ = C02HL.LIZ.LIZ();
            }
            if (listLIZ != null) {
                HttpUpload httpUpload = this.this$0;
                Context context = this.$context;
                if (!listLIZ.isEmpty()) {
                    this.label = 1;
                    httpUpload.getClass();
                    UploadRequest uploadRequest = new UploadRequest(httpUpload, context, true);
                    httpUpload.c.add(uploadRequest);
                    Object objLIZIZ = uploadRequest.LIZIZ(listLIZ, null, this);
                    if (objLIZIZ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objLIZIZ = Unit.INSTANCE;
                    }
                    if (objLIZIZ == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
