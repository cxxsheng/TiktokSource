package com.ss.android.ugc.aweme;

import X.C698360RKt;
import com.ss.android.ugc.aweme.api.FetchDataState;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.DefaultBeautyDataApiImpl$fetchData$fetchCallback$1$onSuccess$1", f = "DefaultBeautyDataApiImpl.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class DefaultBeautyDataApiImpl$fetchData$fetchCallback$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C698360RKt $data;
    public int label;
    public final /* synthetic */ DefaultBeautyDataApiImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultBeautyDataApiImpl$fetchData$fetchCallback$1$onSuccess$1(DefaultBeautyDataApiImpl defaultBeautyDataApiImpl, C698360RKt c698360RKt, Continuation<? super DefaultBeautyDataApiImpl$fetchData$fetchCallback$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = defaultBeautyDataApiImpl;
        this.$data = c698360RKt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultBeautyDataApiImpl$fetchData$fetchCallback$1$onSuccess$1(this.this$0, this.$data, continuation);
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
            DefaultBeautyDataApiImpl defaultBeautyDataApiImpl = this.this$0;
            C698360RKt c698360RKt = this.$data;
            defaultBeautyDataApiImpl.LJFF = c698360RKt;
            if (defaultBeautyDataApiImpl.LIZLLL) {
                defaultBeautyDataApiImpl.LIZIZ.g0(c698360RKt);
            }
            this.this$0.LIZIZ.h0(this.$data);
            this.this$0.LIZ(this.$data);
            CKBeautyContextImpl cKBeautyContextImpl = this.this$0.LIZ;
            C698360RKt c698360RKt2 = this.$data;
            this.label = 1;
            if (cKBeautyContextImpl.LIZJ(c698360RKt2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        DefaultBeautyDataApiImpl defaultBeautyDataApiImpl2 = this.this$0;
        defaultBeautyDataApiImpl2.LJI = FetchDataState.FETCH_SUCCESS;
        defaultBeautyDataApiImpl2.LJII.postValue(TuplesKt.to(Boxing.boxLong(System.currentTimeMillis()), Boxing.boxBoolean(true)));
        return Unit.INSTANCE;
    }
}
