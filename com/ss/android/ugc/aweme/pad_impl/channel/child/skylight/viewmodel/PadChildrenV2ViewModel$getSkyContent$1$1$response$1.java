package com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel;

import X.C0G9H;
import com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.data.api.PadChildrenApiV2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel.PadChildrenV2ViewModel$getSkyContent$1$1$response$1", f = "PadChildrenV2ViewModel.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadChildrenV2ViewModel$getSkyContent$1$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0G9H>, Object> {
    public final /* synthetic */ Integer $userAge;
    public final /* synthetic */ Integer $userGender;
    public int label;
    public final /* synthetic */ PadChildrenV2ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChildrenV2ViewModel$getSkyContent$1$1$response$1(PadChildrenV2ViewModel padChildrenV2ViewModel, Integer num, Integer num2, Continuation<? super PadChildrenV2ViewModel$getSkyContent$1$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = padChildrenV2ViewModel;
        this.$userAge = num;
        this.$userGender = num2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadChildrenV2ViewModel$getSkyContent$1$1$response$1(this.this$0, this.$userAge, this.$userGender, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0G9H> continuation) {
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
            PadChildrenApiV2 padChildrenApiV2 = this.this$0.a;
            Integer num = this.$userAge;
            Integer num2 = this.$userGender;
            this.label = 1;
            obj = padChildrenApiV2.getSkyContent(num, num2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
