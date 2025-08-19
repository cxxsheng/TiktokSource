package com.ss.android.ugc.aweme.im.sdk.core;

import java.util.ArrayList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS18S2000000_4;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$preloadUserListBySecUid$1", f = "IMUserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$preloadUserListBySecUid$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $currentUid;
    public final /* synthetic */ Set<String> $needRequestSecUid;
    public final /* synthetic */ String $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserRepository$preloadUserListBySecUid$1(Set<String> set, String str, String str2, Continuation<? super IMUserRepository$preloadUserListBySecUid$1> continuation) {
        super(2, continuation);
        this.$needRequestSecUid = set;
        this.$source = str;
        this.$currentUid = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$preloadUserListBySecUid$1(this.$needRequestSecUid, this.$source, this.$currentUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IMUserRepository iMUserRepository = IMUserRepository.LIZ;
            Set<String> set = this.$needRequestSecUid;
            ArrayList arrayList = new ArrayList();
            CollectionsKt.filterNotNullTo(set, arrayList);
            ALambdaS18S2000000_4 aLambdaS18S2000000_4 = new ALambdaS18S2000000_4(this.$source, this.$currentUid, 2);
            iMUserRepository.getClass();
            IMUserRepository.LJFF(arrayList, "", false, aLambdaS18S2000000_4);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
