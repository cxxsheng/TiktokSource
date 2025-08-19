package com.ss.android.ugc.aweme.memories.data;

import X.InterfaceC1386740m57;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter$addData$2", f = "MemoriesDataCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class MemoriesDataCenter$addData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $appendAwemes;
    public final /* synthetic */ List<Memento> $appendMementos;
    public final /* synthetic */ boolean $fromInit;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesDataCenter$addData$2(boolean z, List<Memento> list, List<Aweme> list2, Continuation<? super MemoriesDataCenter$addData$2> continuation) {
        super(2, continuation);
        this.$fromInit = z;
        this.$appendMementos = list;
        this.$appendAwemes = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesDataCenter$addData$2(this.$fromInit, this.$appendMementos, this.$appendAwemes, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$fromInit) {
                ((ArrayList) MemoriesDataCenter.LIZIZ).clear();
                ((ArrayList) MemoriesDataCenter.LIZ).clear();
                ((ArrayList) MemoriesDataCenter.LIZJ).clear();
            }
            List<Memento> list = MemoriesDataCenter.LIZIZ;
            if (((ArrayList) list).isEmpty() && ((ArrayList) MemoriesDataCenter.LIZ).isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ((ArrayList) list).addAll(this.$appendMementos);
            ((ArrayList) MemoriesDataCenter.LIZ).addAll(this.$appendAwemes);
            ConcurrentHashSet<InterfaceC1386740m57> concurrentHashSet = MemoriesDataCenter.LJI;
            List<Aweme> list2 = this.$appendAwemes;
            List<Memento> list3 = this.$appendMementos;
            Iterator<InterfaceC1386740m57> it = concurrentHashSet.iterator();
            while (it.hasNext()) {
                InterfaceC1386740m57 next = it.next();
                if (z) {
                    next.b();
                    next.LLJJJJ(list2, true);
                } else {
                    next.LLLLZ(list3);
                    next.LLJJJJ(list2, false);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
