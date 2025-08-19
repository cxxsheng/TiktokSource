package com.ss.android.ugc.aweme.data;

import X.C761870Tnq;
import X.C761890Tns;
import X.C761920Tnv;
import X.C761930Tnw;
import X.InterfaceC673080QLn;
import com.ss.android.ugc.aweme.data.CreationModel;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.data.CreationModelManager$updateScope$1", f = "CreationModelManager.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class CreationModelManager$updateScope$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ InterfaceC673080QLn $scope;
    public final /* synthetic */ Function2<C761920Tnv, Continuation<? super Unit>, Object> $transformation;
    public Object L$0;
    public int label;
    public final /* synthetic */ C761870Tnq this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreationModelManager$updateScope$1(C761870Tnq c761870Tnq, String str, InterfaceC673080QLn interfaceC673080QLn, Function2<? super C761920Tnv, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super CreationModelManager$updateScope$1> continuation) {
        super(2, continuation);
        this.this$0 = c761870Tnq;
        this.$creationId = str;
        this.$scope = interfaceC673080QLn;
        this.$transformation = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreationModelManager$updateScope$1(this.this$0, this.$creationId, this.$scope, this.$transformation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C761920Tnv c761920Tnv;
        C761890Tns c761890Tns;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c761920Tnv = (C761920Tnv) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            c761920Tnv = new C761920Tnv();
            Function2<C761920Tnv, Continuation<? super Unit>, Object> function2 = this.$transformation;
            this.L$0 = c761920Tnv;
            this.label = 1;
            if (function2.invoke(c761920Tnv, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C761870Tnq c761870Tnq = this.this$0;
        String str = this.$creationId;
        synchronized (c761870Tnq.LIZIZ) {
            c761890Tns = c761870Tnq.LIZIZ.get(str);
            if (c761890Tns == null) {
                c761890Tns = new C761890Tns();
                c761870Tnq.LIZIZ.put(str, c761890Tns);
            }
        }
        CreationModel model = c761890Tns.LIZ(this.$scope);
        c761920Tnv.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        if (!c761920Tnv.LIZ.getAndSet(true)) {
            for (Map.Entry<Class<?>, CreationModel.Holder<?>> entry : c761920Tnv.LIZIZ.entrySet()) {
                Class<?> key = entry.getKey();
                CreationModel.Holder<?> value = entry.getValue();
                CreationModel.Holder holderLIZ = C761930Tnw.LIZ(model.LIZ, key);
                Intrinsics.checkNotNull(holderLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.data.CreationModel.Holder<kotlin.Any>");
                Object obj2 = value.LIZ.get();
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Any");
                holderLIZ.LIZ(obj2);
            }
            return Unit.INSTANCE;
        }
        "builder already build".toString();
        throw new IllegalStateException("builder already build");
    }
}
