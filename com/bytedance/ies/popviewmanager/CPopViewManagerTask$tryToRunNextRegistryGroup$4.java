package com.bytedance.ies.popviewmanager;

import X.C112J;
import X.C19820912a4;
import com.GlobalProxyLancet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.CPopViewManagerTask$tryToRunNextRegistryGroup$4", f = "CPopViewManagerTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CPopViewManagerTask$tryToRunNextRegistryGroup$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CPopViewManagerTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CPopViewManagerTask$tryToRunNextRegistryGroup$4(CPopViewManagerTask cPopViewManagerTask, Continuation<? super CPopViewManagerTask$tryToRunNextRegistryGroup$4> continuation) {
        super(2, continuation);
        this.this$0 = cPopViewManagerTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CPopViewManagerTask$tryToRunNextRegistryGroup$4(this.this$0, continuation);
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
            Queue<List<C19820912a4>> queue = this.this$0.h;
            if (queue == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPendingRegistryGroup");
                queue = null;
            }
            List<C19820912a4> listPoll = queue.poll();
            if (listPoll != null) {
                CPopViewManagerTask cPopViewManagerTask = this.this$0;
                C112J c112j = cPopViewManagerTask.a;
                cPopViewManagerTask.g.set(listPoll.size());
                Iterator<T> it = listPoll.iterator();
                while (it.hasNext()) {
                    BuildersKt__Builders_commonKt.launch$default(cPopViewManagerTask.i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CPopViewManagerTask$execute$1$1(cPopViewManagerTask, (C19820912a4) it.next(), c112j, null), 2, null);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
