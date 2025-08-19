package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C933140aHV;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent$observeData$6", f = "KMPRevisitComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class KMPRevisitComponent$observeData$6 extends SuspendLambda implements Function2<C933140aHV, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ KMPRevisitComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KMPRevisitComponent$observeData$6(KMPRevisitComponent kMPRevisitComponent, Continuation<? super KMPRevisitComponent$observeData$6> continuation) {
        super(2, continuation);
        this.this$0 = kMPRevisitComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        KMPRevisitComponent$observeData$6 kMPRevisitComponent$observeData$6 = new KMPRevisitComponent$observeData$6(this.this$0, continuation);
        kMPRevisitComponent$observeData$6.L$0 = obj;
        return kMPRevisitComponent$observeData$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C933140aHV c933140aHV, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c933140aHV, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            RefreshType refreshType = ((C933140aHV) this.L$0).LIZIZ;
            KMPRevisitComponent kMPRevisitComponent = this.this$0;
            if (refreshType != kMPRevisitComponent.A) {
                kMPRevisitComponent.A = refreshType;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
