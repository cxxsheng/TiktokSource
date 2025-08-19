package com.ss.android.ugc.aweme.arch.model;

import X.C08TW;
import X.C23454090v;
import X.InterfaceC1038990d2E;
import X.InterfaceC1045500dCj;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class DataModel<E extends C08TW> implements InterfaceC1038990d2E {
    public final C23454090v<C08TW> a;
    public final C23454090v<E> b;
    public final List<InterfaceC1045500dCj<E>> c;

    public abstract void LIZJ(C08TW c08tw);

    public DataModel() {
        C23454090v<C08TW> c23454090v = new C23454090v<>();
        this.a = c23454090v;
        C23454090v.LIZ(c23454090v, null, null, new AnonymousClass1(this, null), 3);
        this.b = new C23454090v<>();
        this.c = new ArrayList();
    }

    @Override // X.InterfaceC1038990d2E
    public final void tY0(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C23454090v<C08TW> c23454090v = this.a;
        c23454090v.getClass();
        c23454090v.LIZIZ.tryEmit(event);
    }

    @Override // X.InterfaceC1038990d2E
    public final void v6(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZJ(event);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.arch.model.DataModel$1", f = "DataModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.arch.model.DataModel$1, reason: invalid class name */
    /* loaded from: classes13.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C08TW, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ DataModel<E> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DataModel<E> dataModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = dataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C08TW c08tw, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c08tw, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.LIZJ((C08TW) this.L$0);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
