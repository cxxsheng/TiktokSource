package com.ss.android.mannor.component.ugen;

import X.C1573900qwz;
import X.InterfaceC1565110qio;
import X.InterfaceC1573890qwy;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.mannor.component.ugen.MannorUgenDelegate$render$1", f = "MannorUgenDelegate.kt", i = {0, 0}, l = {82}, m = "invokeSuspend", n = {"$this$launch", "hasUgenShown"}, s = {"L$0", "L$1"})
/* loaded from: classes26.dex */
public final class MannorUgenDelegate$render$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1573900qwz $getVideoProgressTimeMethod;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ MannorUgenDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MannorUgenDelegate$render$1(C1573900qwz c1573900qwz, MannorUgenDelegate mannorUgenDelegate, Continuation<? super MannorUgenDelegate$render$1> continuation) {
        super(2, continuation);
        this.$getVideoProgressTimeMethod = c1573900qwz;
        this.this$0 = mannorUgenDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MannorUgenDelegate$render$1 mannorUgenDelegate$render$1 = new MannorUgenDelegate$render$1(this.$getVideoProgressTimeMethod, this.this$0, continuation);
        mannorUgenDelegate$render$1.L$0 = obj;
        return mannorUgenDelegate$render$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Ref.BooleanRef booleanRef;
        InterfaceC1573890qwy interfaceC1573890qwy;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                booleanRef = (Ref.BooleanRef) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            booleanRef = new Ref.BooleanRef();
        }
        while (CoroutineScopeKt.isActive(coroutineScope)) {
            C1573900qwz c1573900qwz = this.$getVideoProgressTimeMethod;
            final ALambdaS267S0300000_44 aLambdaS267S0300000_44 = new ALambdaS267S0300000_44(booleanRef, this.this$0, coroutineScope, 3);
            c1573900qwz.getClass();
            MannorContextProviderFactory mannorContextProviderFactory = c1573900qwz.LIZ;
            if (mannorContextProviderFactory != null && (interfaceC1573890qwy = (InterfaceC1573890qwy) mannorContextProviderFactory.LIZIZ(InterfaceC1573890qwy.class)) != null) {
                interfaceC1573890qwy.LIZ(new InterfaceC1565110qio() { // from class: X.0pDC
                    @Override // X.InterfaceC1565110qio
                    public final void onFailed(int i2, String str) {
                    }

                    @Override // X.InterfaceC1565110qio
                    public final void onFailed(int i2, String str, Object obj2) {
                    }

                    @Override // X.InterfaceC1565110qio
                    public final void onRawSuccess(JSONObject jSONObject) {
                    }

                    @Override // X.InterfaceC1565110qio
                    public final void onSuccess(Object obj2, int i2, String str) {
                    }

                    @Override // X.InterfaceC1565110qio
                    public final void onSuccess(Object obj2) {
                        JSONObject jSONObject;
                        if ((obj2 instanceof JSONObject) && (jSONObject = (JSONObject) obj2) != null) {
                            Long lValueOf = Long.valueOf(jSONObject.optLong("progress_time", 0L));
                            if (lValueOf.longValue() != 0) {
                                aLambdaS267S0300000_44.invoke(Long.valueOf(lValueOf.longValue()));
                            }
                        }
                    }
                });
            }
            this.L$0 = coroutineScope;
            this.L$1 = booleanRef;
            this.label = 1;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
