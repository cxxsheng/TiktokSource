package com.ss.android.ugc.aweme.mate.matelist.data;

import X.C03WC;
import X.C0G0B;
import X.C19362310iI;
import X.C382920Et5;
import Y.AConsumerS96S0100000_8;
import com.ss.android.ugc.aweme.friends.friendlist.repository.FriendListRepository;
import io.reactivex.disposables.Disposable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$getByLocalAndNetwork$1", f = "MateListDataRepo.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListDataRepo$getByLocalAndNetwork$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateListDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListDataRepo$getByLocalAndNetwork$1(MateListDataRepo mateListDataRepo, Continuation<? super MateListDataRepo$getByLocalAndNetwork$1> continuation) {
        super(2, continuation);
        this.this$0 = mateListDataRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListDataRepo$getByLocalAndNetwork$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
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
            MateListDataRepo mateListDataRepo = this.this$0;
            if (mateListDataRepo.LIZ.LIZLLL.LIZ) {
                MateListDataRepo.LJI("fetchPrivacy");
                C382920Et5 c382920Et5 = (C382920Et5) mateListDataRepo.LIZLLL.getValue();
                ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(mateListDataRepo, 358);
                c382920Et5.getClass();
                Disposable disposable = c382920Et5.LIZIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                FriendListRepository friendListRepository = FriendListRepository.a;
                if (C19362310iI.LIZIZ.LJJII()) {
                    str = "1,2,4,5,6";
                } else {
                    str = "1,2,4";
                }
                friendListRepository.getClass();
                Disposable disposableSubscribe = C0G0B.LIZ(FriendListRepository.LJJI(str)).subscribe(new AConsumerS96S0100000_8(new ALambdaS481S0200000_8(c382920Et5, (C382920Et5) aLambdaS839S0100000_8, (Function0<Unit>) 94), 24), new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(266), 24));
                Intrinsics.checkNotNull(disposableSubscribe);
                C03WC.LIZIZ(disposableSubscribe, c382920Et5.LIZJ);
                c382920Et5.LIZIZ = disposableSubscribe;
            }
            MateListDataRepo mateListDataRepo2 = this.this$0;
            this.label = 1;
            if (mateListDataRepo2.LJFF(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
