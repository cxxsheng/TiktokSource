package com.bytedance.ies.ugc.aweme.book.book.optimize;

import X.AnonymousClass1040;
import X.C09I5;
import X.InterfaceC192256103f;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.model.LearningBookDetailApiFetcher;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.book.book.optimize.NetDataSource$getResponse$3", f = "NetDataSource.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class NetDataSource$getResponse$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BookDetailParams $param;
    public final /* synthetic */ InterfaceC192256103f<AnonymousClass1040> $response;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetDataSource$getResponse$3(BookDetailParams bookDetailParams, InterfaceC192256103f<AnonymousClass1040> interfaceC192256103f, Continuation<? super NetDataSource$getResponse$3> continuation) {
        super(2, continuation);
        this.$param = bookDetailParams;
        this.$response = interfaceC192256103f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetDataSource$getResponse$3(this.$param, this.$response, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            String bookId = this.$param.getBookId();
            String defaultTab = this.$param.getDefaultTab();
            String cid = this.$param.getCid();
            this.label = 1;
            obj = LearningBookDetailApiFetcher.LIZ(bookId, defaultTab, cid, 0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C09I5 c09i5 = (C09I5) obj;
        Object objLIZJ = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(c09i5);
        if (com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJ(c09i5) && objLIZJ != null) {
            this.$response.onNext(objLIZJ);
        } else {
            InterfaceC192256103f<AnonymousClass1040> interfaceC192256103f = this.$response;
            Exception excLIZLLL = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZLLL(c09i5);
            if (excLIZLLL == null) {
                excLIZLLL = new Exception("data error");
            }
            interfaceC192256103f.onError(excLIZLLL);
        }
        return Unit.INSTANCE;
    }
}
