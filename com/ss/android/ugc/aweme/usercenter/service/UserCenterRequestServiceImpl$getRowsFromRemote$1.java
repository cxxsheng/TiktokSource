package com.ss.android.ugc.aweme.usercenter.service;

import X.C379630Enm;
import com.ss.android.ugc.aweme.usercenter.internal.logic.query.UCDataGetter;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.service.UserCenterRequestServiceImpl$getRowsFromRemote$1", f = "UserCenterRequestServiceImpl.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UserCenterRequestServiceImpl$getRowsFromRemote$1 extends SuspendLambda implements Function1<Continuation<? super UserCenterResponse<List<? extends C379630Enm>>>, Object> {
    public final /* synthetic */ List<String> $ids;
    public final /* synthetic */ UCTable $table;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserCenterRequestServiceImpl$getRowsFromRemote$1(UCTable uCTable, List<String> list, Continuation<? super UserCenterRequestServiceImpl$getRowsFromRemote$1> continuation) {
        super(1, continuation);
        this.$table = uCTable;
        this.$ids = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserCenterRequestServiceImpl$getRowsFromRemote$1(this.$table, this.$ids, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super UserCenterResponse<List<? extends C379630Enm>>> continuation) {
        return invoke2((Continuation<? super UserCenterResponse<List<C379630Enm>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super UserCenterResponse<List<C379630Enm>>> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            UCDataGetter uCDataGetter = UCDataGetter.LIZ;
            UCTable uCTable = this.$table;
            List<String> list = this.$ids;
            this.label = 1;
            obj = uCDataGetter.LIZIZ(uCTable, list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
