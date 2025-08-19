package com.ss.android.ugc.aweme.im.sdk.core;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchIMUserList$1$1$1$newList$1", f = "IMUserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$fetchIMUserList$1$1$1$newList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends IMUser>, ? extends String>>, Object> {
    public final /* synthetic */ List<String> $secUidList;
    public final /* synthetic */ String $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserRepository$fetchIMUserList$1$1$1$newList$1(List<String> list, String str, Continuation<? super IMUserRepository$fetchIMUserList$1$1$1$newList$1> continuation) {
        super(2, continuation);
        this.$secUidList = list;
        this.$source = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$fetchIMUserList$1$1$1$newList$1(this.$secUidList, this.$source, continuation);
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
            List<String> list = this.$secUidList;
            String str = this.$source;
            iMUserRepository.getClass();
            return IMUserRepository.LJJIZ(str, list);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
