package com.ss.android.ugc.aweme.xiaoyi;

import X.C084T;
import X.C0LTI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer$getRequestParams$job$1", f = "DonationCenterForServer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DonationCenterForServer$getRequestParams$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HashMap<String, C084T> $clientInfoMap;
    public final /* synthetic */ CopyOnWriteArrayList<C0LTI> $donationProviders;
    public final /* synthetic */ Ref.BooleanRef $isForceUpdate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DonationCenterForServer$getRequestParams$job$1(CopyOnWriteArrayList<C0LTI> copyOnWriteArrayList, HashMap<String, C084T> map, Ref.BooleanRef booleanRef, Continuation<? super DonationCenterForServer$getRequestParams$job$1> continuation) {
        super(2, continuation);
        this.$donationProviders = copyOnWriteArrayList;
        this.$clientInfoMap = map;
        this.$isForceUpdate = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonationCenterForServer$getRequestParams$job$1(this.$donationProviders, this.$clientInfoMap, this.$isForceUpdate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CopyOnWriteArrayList<C0LTI> copyOnWriteArrayList = this.$donationProviders;
            HashMap<String, C084T> map = this.$clientInfoMap;
            Ref.BooleanRef booleanRef = this.$isForceUpdate;
            Iterator<C0LTI> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C0LTI next = it.next();
                C084T requestParams = next.getRequestParams();
                if (requestParams != null && (str = DonationCenterForServer.LIZJ.get(next.LIZLLL().getTypeKey())) != null) {
                    map.put(str, requestParams);
                    if (Intrinsics.areEqual(requestParams.LIZ(), Boxing.boxBoolean(true)) || Intrinsics.areEqual(requestParams.LIZIZ(), Boxing.boxBoolean(true))) {
                        booleanRef.element = true;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
