package com.ss.android.ugc.tools.mob.bus;

import X.InterfaceC383980Eun;
import io.reactivex.subjects.PublishSubject;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.tools.mob.bus.MobClickBus$subject$1$1$1", f = "MobClickBus.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MobClickBus$subject$1$1$1 extends SuspendLambda implements Function2<InterfaceC383980Eun, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PublishSubject<InterfaceC383980Eun> $sub;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobClickBus$subject$1$1$1(PublishSubject<InterfaceC383980Eun> publishSubject, Continuation<? super MobClickBus$subject$1$1$1> continuation) {
        super(2, continuation);
        this.$sub = publishSubject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MobClickBus$subject$1$1$1 mobClickBus$subject$1$1$1 = new MobClickBus$subject$1$1$1(this.$sub, continuation);
        mobClickBus$subject$1$1$1.L$0 = obj;
        return mobClickBus$subject$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC383980Eun interfaceC383980Eun, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(interfaceC383980Eun, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$sub.onNext(this.L$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
