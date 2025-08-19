package com.ss.android.ugc.aweme.im.sdk.core;

import X.C1848800y6N;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$getUserList$1", f = "IMUserRepository.kt", i = {}, l = {566}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$getUserList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<List<? extends IMUser>, Unit> $callback;
    public final /* synthetic */ String $currentUid;
    public final /* synthetic */ boolean $isMainThread;
    public final /* synthetic */ UserRequestParam $p;
    public final /* synthetic */ Set<String> $pendingSecUidSet;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMUserRepository$getUserList$1(Set<String> set, UserRequestParam userRequestParam, long j, Function1<? super List<? extends IMUser>, Unit> function1, boolean z, String str, Continuation<? super IMUserRepository$getUserList$1> continuation) {
        super(2, continuation);
        this.$pendingSecUidSet = set;
        this.$p = userRequestParam;
        this.$startTime = j;
        this.$callback = function1;
        this.$isMainThread = z;
        this.$currentUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$getUserList$1(this.$pendingSecUidSet, this.$p, this.$startTime, this.$callback, this.$isMainThread, this.$currentUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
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
            IMUserRepository$getUserList$1$netUsers$1 iMUserRepository$getUserList$1$netUsers$1 = new IMUserRepository$getUserList$1$netUsers$1(this.$pendingSecUidSet, this.$p, this.$currentUid, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineContextLJJIIJ, iMUserRepository$getUserList$1$netUsers$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) obj;
        int size = this.$pendingSecUidSet.size();
        IMUserRepository iMUserRepository = IMUserRepository.LIZ;
        List<? extends IMUser> list = (List) pair.getFirst();
        UserRequestParam userRequestParam = this.$p;
        String str = userRequestParam.LJ;
        UserRequestParam.Scene scene = userRequestParam.LJI;
        int size2 = ((List) pair.getFirst()).size();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
        Function1<List<? extends IMUser>, Unit> function1 = this.$callback;
        boolean z2 = this.$isMainThread;
        if (function1 != null) {
            function1.invoke(list);
        }
        boolean z3 = !list.isEmpty();
        if (function1 == null) {
            z = false;
        }
        C1848800y6N.LLIIIL(z3, str, scene, "net", false, z2, jCurrentTimeMillis, z, size, size2);
        return Unit.INSTANCE;
    }
}
