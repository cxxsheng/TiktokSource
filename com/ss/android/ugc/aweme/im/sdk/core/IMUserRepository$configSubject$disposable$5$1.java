package com.ss.android.ugc.aweme.im.sdk.core;

import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$configSubject$disposable$5$1", f = "IMUserRepository.kt", i = {}, l = {1767}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$configSubject$disposable$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $currentUid;
    public final /* synthetic */ List<UserRequestParam> $params;
    public final /* synthetic */ StringBuilder $sb;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserRepository$configSubject$disposable$5$1(List<UserRequestParam> list, StringBuilder sb, String str, Continuation<? super IMUserRepository$configSubject$disposable$5$1> continuation) {
        super(2, continuation);
        this.$params = list;
        this.$sb = sb;
        this.$currentUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$configSubject$disposable$5$1(this.$params, this.$sb, this.$currentUid, continuation);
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
            IMUserRepository.LIZ.getClass();
            CoroutineContext coroutineContextLJJIIJ = IMUserRepository.LJJIIJ(false);
            IMUserRepository$configSubject$disposable$5$1$userList$1 iMUserRepository$configSubject$disposable$5$1$userList$1 = new IMUserRepository$configSubject$disposable$5$1$userList$1(this.$params, this.$sb, this.$currentUid, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineContextLJJIIJ, iMUserRepository$configSubject$disposable$5$1$userList$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((List) ((Pair) obj).getFirst()).isEmpty()) {
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
