package com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel;

import X.C407860FsD;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel.PadChildrenV2ViewModel$setChildInfo$1$1$response$1", f = "PadChildrenV2ViewModel.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadChildrenV2ViewModel$setChildInfo$1$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C407860FsD>, Object> {
    public final /* synthetic */ String $birthday;
    public final /* synthetic */ Integer $gender;
    public int label;
    public final /* synthetic */ PadChildrenV2ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChildrenV2ViewModel$setChildInfo$1$1$response$1(PadChildrenV2ViewModel padChildrenV2ViewModel, String str, Integer num, Continuation<? super PadChildrenV2ViewModel$setChildInfo$1$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = padChildrenV2ViewModel;
        this.$birthday = str;
        this.$gender = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadChildrenV2ViewModel$setChildInfo$1$1$response$1(this.this$0, this.$birthday, this.$gender, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C407860FsD> continuation) {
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
            String str = this.$birthday;
            Integer num = this.$gender;
            this.label = 1;
            obj = padChildrenApiV2.setChildInfo(str, num, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
