package com.bytedance.ies.popviewmanager;

import X.C112J;
import X.C19527511Li;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.PopViewManagerDelegate$triggerNext$1", f = "PopViewManagerDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PopViewManagerDelegate$triggerNext$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public PopViewManagerDelegate$triggerNext$1(Continuation<? super PopViewManagerDelegate$triggerNext$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PopViewManagerDelegate$triggerNext$1 popViewManagerDelegate$triggerNext$1 = new PopViewManagerDelegate$triggerNext$1(continuation);
        popViewManagerDelegate$triggerNext$1.L$0 = obj;
        return popViewManagerDelegate$triggerNext$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Map.Entry<Trigger, C112J> entry : PopViewManagerDelegate.LJIIIIZZ.entrySet()) {
                Job job = (Job) coroutineScope.getCoroutineContext().get(Job.Key);
                if (job != null && job.isCancelled()) {
                    return Unit.INSTANCE;
                }
                PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
                Trigger key = entry.getKey();
                popViewManagerDelegate.getClass();
                if (PopViewManagerDelegate.LJIIIZ(key)) {
                    C19527511Li.LIZ(new ALambdaS844S0100000_13(key, 34));
                } else {
                    C19527511Li.LIZ(new ALambdaS844S0100000_13(key, 35));
                    linkedHashSet.add(entry.getKey());
                }
            }
            PopViewManagerDelegate.LIZ.getClass();
            BuildersKt__Builders_commonKt.launch$default(PopViewManagerDelegate.LJIIJJI, Dispatchers.getMain(), null, new PopViewManagerDelegate$trigger$8(linkedHashSet, null), 2, null);
            PopViewManagerDelegate.LJIILIIL = null;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
