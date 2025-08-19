package com.ss.android.ugc.aweme.im.sdk.core;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$getUserList$4$dbUsers$1", f = "IMUserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$getUserList$4$dbUsers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<IMUser>>, Object> {
    public final /* synthetic */ UserRequestParam $p;
    public final /* synthetic */ Set<String> $pendingSecUidSet;
    public final /* synthetic */ Set<String> $pendingUidSet;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserRepository$getUserList$4$dbUsers$1(Set<String> set, Set<String> set2, UserRequestParam userRequestParam, Continuation<? super IMUserRepository$getUserList$4$dbUsers$1> continuation) {
        super(2, continuation);
        this.$pendingUidSet = set;
        this.$pendingSecUidSet = set2;
        this.$p = userRequestParam;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$getUserList$4$dbUsers$1(this.$pendingUidSet, this.$pendingSecUidSet, this.$p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<IMUser>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IMUserRepository iMUserRepository = IMUserRepository.LIZ;
            Set<String> set = this.$pendingUidSet;
            Set<String> set2 = this.$pendingSecUidSet;
            UserRequestParam userRequestParam = this.$p;
            iMUserRepository.getClass();
            return IMUserRepository.LJJIJIIJI(set, set2, userRequestParam);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
