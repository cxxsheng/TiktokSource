package com.ss.android.ugc.aweme.storytab.data;

import X.C972660bJF;
import com.ss.android.ugc.aweme.useritem.bean.UserItemResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.storytab.data.Story24NetRepo$getFeedsWhenRefresh$2$userItemAsync$1", f = "Story24Api.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class Story24NetRepo$getFeedsWhenRefresh$2$userItemAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends UserItemResponse>>, Object> {
    public final /* synthetic */ C972660bJF $param;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story24NetRepo$getFeedsWhenRefresh$2$userItemAsync$1(C972660bJF c972660bJF, Continuation<? super Story24NetRepo$getFeedsWhenRefresh$2$userItemAsync$1> continuation) {
        super(2, continuation);
        this.$param = c972660bJF;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Story24NetRepo$getFeedsWhenRefresh$2$userItemAsync$1(this.$param, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends UserItemResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<UserItemResponse>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<UserItemResponse>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZJ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objLIZJ = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Story24NetRepo story24NetRepo = Story24NetRepo.LIZ;
            String strLIZLLL = this.$param.LIZLLL();
            this.label = 1;
            objLIZJ = story24NetRepo.LIZJ(strLIZLLL, this);
            if (objLIZJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1865boximpl(objLIZJ);
    }
}
