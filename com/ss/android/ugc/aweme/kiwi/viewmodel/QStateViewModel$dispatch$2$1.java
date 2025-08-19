package com.ss.android.ugc.aweme.kiwi.viewmodel;

import X.InterfaceC23656098p;
import X.InterfaceC374080Eep;
import X.InterfaceC934040aIx;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel$dispatch$2$1", f = "QStateViewModel.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class QStateViewModel$dispatch$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC23656098p $action;

    /* JADX INFO: Incorrect field signature: TS; */
    public final /* synthetic */ InterfaceC374080Eep $it;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ QStateViewModel<S> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lcom/ss/android/ugc/aweme/kiwi/viewmodel/QStateViewModel<TS;>;TS;LX/098p;Lkotlin/coroutines/Continuation<-Lcom/ss/android/ugc/aweme/kiwi/viewmodel/QStateViewModel$dispatch$2$1;>;)V */
    public QStateViewModel$dispatch$2$1(QStateViewModel qStateViewModel, InterfaceC374080Eep interfaceC374080Eep, InterfaceC23656098p interfaceC23656098p, Continuation continuation) {
        super(2, continuation);
        this.this$0 = qStateViewModel;
        this.$it = interfaceC374080Eep;
        this.$action = interfaceC23656098p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QStateViewModel$dispatch$2$1(this.this$0, this.$it, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        QStateViewModel qStateViewModel;
        InterfaceC374080Eep interfaceC374080Eep;
        InterfaceC23656098p interfaceC23656098p;
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                it = (Iterator) this.L$3;
                interfaceC23656098p = (InterfaceC23656098p) this.L$2;
                interfaceC374080Eep = (InterfaceC374080Eep) this.L$1;
                qStateViewModel = (QStateViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List listYk1 = this.this$0.Yk1();
            qStateViewModel = this.this$0;
            interfaceC374080Eep = this.$it;
            interfaceC23656098p = this.$action;
            it = listYk1.iterator();
        }
        while (it.hasNext()) {
            InterfaceC934040aIx interfaceC934040aIx = (InterfaceC934040aIx) it.next();
            this.L$0 = qStateViewModel;
            this.L$1 = interfaceC374080Eep;
            this.L$2 = interfaceC23656098p;
            this.L$3 = it;
            this.label = 1;
            if (interfaceC934040aIx.LIZ(qStateViewModel, interfaceC374080Eep, interfaceC23656098p, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
