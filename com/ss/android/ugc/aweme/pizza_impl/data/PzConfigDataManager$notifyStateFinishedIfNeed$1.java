package com.ss.android.ugc.aweme.pizza_impl.data;

import X.C547580LSv;
import X.InterfaceC547590LSw;
import com.ss.android.ugc.aweme.pizza_impl.domain.ApiState;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.data.PzConfigDataManager$notifyStateFinishedIfNeed$1", f = "PzConfigDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PzConfigDataManager$notifyStateFinishedIfNeed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $domainName;
    public final /* synthetic */ int $state;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzConfigDataManager$notifyStateFinishedIfNeed$1(String str, int i, Continuation<? super PzConfigDataManager$notifyStateFinishedIfNeed$1> continuation) {
        super(2, continuation);
        this.$domainName = str;
        this.$state = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzConfigDataManager$notifyStateFinishedIfNeed$1(this.$domainName, this.$state, continuation);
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
            ConcurrentHashMap<String, Boolean> concurrentHashMap = PzConfigDataManager.LJIIIIZZ;
            if (!Intrinsics.areEqual(concurrentHashMap.get(this.$domainName), Boxing.boxBoolean(true))) {
                C547580LSv c547580LSv = ApiState.Companion;
                int i = this.$state;
                c547580LSv.getClass();
                if (i == 1 || i == 5 || i == 6) {
                    concurrentHashMap.put(this.$domainName, Boxing.boxBoolean(true));
                    CopyOnWriteArrayList<InterfaceC547590LSw> copyOnWriteArrayList = PzConfigDataManager.LJIIIZ.get(this.$domainName);
                    if (copyOnWriteArrayList != null) {
                        Iterator<InterfaceC547590LSw> it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().onFinished();
                        }
                    }
                    CopyOnWriteArrayList<InterfaceC547590LSw> copyOnWriteArrayList2 = PzConfigDataManager.LJIIIZ.get(this.$domainName);
                    if (copyOnWriteArrayList2 != null) {
                        copyOnWriteArrayList2.clear();
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
