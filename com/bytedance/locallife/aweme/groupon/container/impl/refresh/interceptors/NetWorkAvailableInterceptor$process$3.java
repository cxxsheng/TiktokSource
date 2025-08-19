package com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors;

import X.C976490bPQ;
import X.InterfaceC973680bKt;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.NetWorkAvailableInterceptor$process$3", f = "NetWorkAvailableInterceptor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NetWorkAvailableInterceptor$process$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NetWorkAvailableInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetWorkAvailableInterceptor$process$3(NetWorkAvailableInterceptor netWorkAvailableInterceptor, Continuation<? super NetWorkAvailableInterceptor$process$3> continuation) {
        super(2, continuation);
        this.this$0 = netWorkAvailableInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetWorkAvailableInterceptor$process$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NearbyPageType pageType;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC973680bKt interfaceC973680bKt = this.this$0.LIZ;
            if (interfaceC973680bKt != null && (pageType = interfaceC973680bKt.getPageType()) != null) {
                C976490bPQ.LIZIZ(pageType, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
