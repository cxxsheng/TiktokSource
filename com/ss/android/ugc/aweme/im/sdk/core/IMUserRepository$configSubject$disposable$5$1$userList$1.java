package com.ss.android.ugc.aweme.im.sdk.core;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$configSubject$disposable$5$1$userList$1", f = "IMUserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$configSubject$disposable$5$1$userList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends IMUser>, ? extends String>>, Object> {
    public final /* synthetic */ String $currentUid;
    public final /* synthetic */ List<UserRequestParam> $params;
    public final /* synthetic */ StringBuilder $sb;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserRepository$configSubject$disposable$5$1$userList$1(List<UserRequestParam> list, StringBuilder sb, String str, Continuation<? super IMUserRepository$configSubject$disposable$5$1$userList$1> continuation) {
        super(2, continuation);
        this.$params = list;
        this.$sb = sb;
        this.$currentUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$configSubject$disposable$5$1$userList$1(this.$params, this.$sb, this.$currentUid, continuation);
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
            List<UserRequestParam> list = this.$params;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String str = ((UserRequestParam) it.next()).LIZIZ;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            ALambdaS130S1100000_4 aLambdaS130S1100000_4 = new ALambdaS130S1100000_4(this.$sb, this.$currentUid, 13);
            iMUserRepository.getClass();
            return IMUserRepository.LJFF(arrayList, "", false, aLambdaS130S1100000_4);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
