package com.ss.android.ugc.aweme.socialrelation.read.biz.friend;

import X.C377860Ekv;
import X.C378090ElI;
import X.C378170ElQ;
import com.ss.android.ugc.aweme.localize.biz.friend.LocalizeFriendEntity;
import com.ss.android.ugc.aweme.socialrelation.relation.friend.SRFriendHelper;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.socialrelation.read.biz.friend.FriendCountObservable$observeNewArch$1$1", f = "FriendCountDataProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FriendCountObservable$observeNewArch$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C378090ElI<Integer>>, Object> {
    public int label;

    public FriendCountObservable$observeNewArch$1$1(Continuation<? super FriendCountObservable$observeNewArch$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FriendCountObservable$observeNewArch$1$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C378090ElI<Integer>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = SRFriendHelper.LIZ;
            return C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFriendEntity.class)).LJII((C377860Ekv) SRFriendHelper.LIZ.getValue());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
