package com.bytedance.ies.ugc.aweme.evil;

import X.C1868210ybg;
import android.view.View;
import com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule$loadModule$1$invoke$1$1", f = "TempoScriptMethodModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class TempoScriptMethodModule$loadModule$1$invoke$$inlined$let$lambda$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List $args$inlined;
    public final /* synthetic */ Map $newData;
    public int label;
    public final /* synthetic */ TempoScriptMethodModule.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoScriptMethodModule$loadModule$1$invoke$$inlined$let$lambda$1(Map map, Continuation continuation, TempoScriptMethodModule.AnonymousClass1 anonymousClass1, List list) {
        super(2, continuation);
        this.$newData = map;
        this.this$0 = anonymousClass1;
        this.$args$inlined = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new TempoScriptMethodModule$loadModule$1$invoke$$inlined$let$lambda$1(this.$newData, completion, this.this$0, this.$args$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View view;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1868210ybg c1868210ybg = TempoScriptMethodModule.this.hostInfo;
            View view2 = null;
            if (c1868210ybg != null) {
                view = c1868210ybg.LIZIZ;
            } else {
                view = null;
            }
            if (view instanceof EvilView) {
                view2 = view;
            }
            EvilView evilView = (EvilView) view2;
            if (evilView != null) {
                Map map = this.$newData;
                ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(this, 70);
                if (evilView.d != null) {
                    ALambdaS311S0300000_37 aLambdaS311S0300000_37 = new ALambdaS311S0300000_37(evilView, map, aLambdaS850S0100000_19, 8);
                    synchronized (evilView) {
                        if (!evilView.n) {
                            evilView.n = true;
                            aLambdaS311S0300000_37.invoke();
                        } else {
                            evilView.f7677m.add(aLambdaS311S0300000_37);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
