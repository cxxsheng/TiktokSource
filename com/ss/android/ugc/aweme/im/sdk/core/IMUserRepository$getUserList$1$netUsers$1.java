package com.ss.android.ugc.aweme.im.sdk.core;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$getUserList$1$netUsers$1", f = "IMUserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$getUserList$1$netUsers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends IMUser>, ? extends String>>, Object> {
    public final /* synthetic */ String $currentUid;
    public final /* synthetic */ UserRequestParam $p;
    public final /* synthetic */ Set<String> $pendingSecUidSet;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserRepository$getUserList$1$netUsers$1(Set<String> set, UserRequestParam userRequestParam, String str, Continuation<? super IMUserRepository$getUserList$1$netUsers$1> continuation) {
        super(2, continuation);
        this.$pendingSecUidSet = set;
        this.$p = userRequestParam;
        this.$currentUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$getUserList$1$netUsers$1(this.$pendingSecUidSet, this.$p, this.$currentUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends IMUser>, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<? extends List<? extends IMUser>, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends IMUser>, String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IMUserRepository iMUserRepository = IMUserRepository.LIZ;
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.$pendingSecUidSet);
            UserRequestParam userRequestParam = this.$p;
            String str = userRequestParam.LJ;
            boolean z = userRequestParam.LJFF;
            ALambdaS130S1100000_4 aLambdaS130S1100000_4 = new ALambdaS130S1100000_4(userRequestParam, this.$currentUid, 16);
            iMUserRepository.getClass();
            return IMUserRepository.LJFF(mutableList, str, z, aLambdaS130S1100000_4);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
