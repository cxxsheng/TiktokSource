package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule;

import X.C09I5;
import X.C2382509Fc;
import X.C2383509Fm;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$doAppointFake$1$ret$1", f = "HolderRootVM.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HolderRootVM$doAppointFake$1$ret$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C09I5<? extends BaseResponse>>, Object> {
    public final /* synthetic */ C2383509Fm $data;
    public int label;
    public final /* synthetic */ HolderRootVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HolderRootVM$doAppointFake$1$ret$1(HolderRootVM holderRootVM, C2383509Fm c2383509Fm, Continuation<? super HolderRootVM$doAppointFake$1$ret$1> continuation) {
        super(2, continuation);
        this.this$0 = holderRootVM;
        this.$data = c2383509Fm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HolderRootVM$doAppointFake$1$ret$1(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C09I5<? extends BaseResponse>> continuation) {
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
            C2382509Fc c2382509Fc = this.this$0.w;
            C2383509Fm c2383509Fm = this.$data;
            this.label = 1;
            obj = c2382509Fc.LIZIZ(c2383509Fm, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
