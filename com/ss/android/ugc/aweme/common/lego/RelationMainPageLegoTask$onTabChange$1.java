package com.ss.android.ugc.aweme.common.lego;

import X.C19362310iI;
import X.C381700Er7;
import Y.AConsumerS96S0100000_8;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.common.lego.RelationMainPageLegoTask$onTabChange$1", f = "RelationMainPageLegoTask.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RelationMainPageLegoTask$onTabChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public RelationMainPageLegoTask$onTabChange$1(Continuation<? super RelationMainPageLegoTask$onTabChange$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RelationMainPageLegoTask$onTabChange$1(continuation);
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
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CloseFriendsDataService.INSTANCE.ensureCacheLoaded().subscribe(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(187), 3), new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(188), 3));
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            C381700Er7.LIZIZ.LJIIZILJ(ApiTable.Mate, PageSessionHandleDelay.DEFAULT);
        }
        return Unit.INSTANCE;
    }
}
