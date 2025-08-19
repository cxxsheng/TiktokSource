package com.ss.android.ugc.aweme.memories.serviceimpl;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAwemeModelsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$prepareAwemeSource$2$1", f = "MemoriesPublishServiceImpl.kt", i = {0}, l = {417}, m = "invokeSuspend", n = {"existedSource"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class MemoriesPublishServiceImpl$prepareAwemeSource$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<ArrayList<Memento>> $continuation;
    public final /* synthetic */ ArrayList<Memento> $mementos;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MemoriesPublishServiceImpl$prepareAwemeSource$2$1(ArrayList<Memento> arrayList, CancellableContinuation<? super ArrayList<Memento>> cancellableContinuation, Continuation<? super MemoriesPublishServiceImpl$prepareAwemeSource$2$1> continuation) {
        super(2, continuation);
        this.$mementos = arrayList;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MemoriesPublishServiceImpl$prepareAwemeSource$2$1 memoriesPublishServiceImpl$prepareAwemeSource$2$1 = new MemoriesPublishServiceImpl$prepareAwemeSource$2$1(this.$mementos, this.$continuation, continuation);
        memoriesPublishServiceImpl$prepareAwemeSource$2$1.L$0 = obj;
        return memoriesPublishServiceImpl$prepareAwemeSource$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List listSynchronizedList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                listSynchronizedList = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            listSynchronizedList = Collections.synchronizedList(CollectionsKt___CollectionsKt.toMutableList((Collection) this.$mementos));
            ArrayList<Memento> arrayList = this.$mementos;
            ArrayList arrayList2 = new ArrayList();
            Iterator<Memento> it = arrayList.iterator();
            while (it.hasNext()) {
                Memento next = it.next();
                Aweme playerAweme = next.getPlayerAweme();
                if (playerAweme != null && !MemoriesAwemeModelsKt.isMemoriesFakeAweme(playerAweme)) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new MemoriesPublishServiceImpl$prepareAwemeSource$2$1$downloadTasks$2$1((Memento) it2.next(), listSynchronizedList, null), 3, null));
            }
            Deferred[] deferredArr = (Deferred[]) arrayList3.toArray(new Deferred[0]);
            Deferred[] deferredArr2 = (Deferred[]) Arrays.copyOf(deferredArr, deferredArr.length);
            this.L$0 = listSynchronizedList;
            this.label = 1;
            if (AwaitKt.awaitAll(deferredArr2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CancellableContinuation<ArrayList<Memento>> cancellableContinuation = this.$continuation;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(listSynchronizedList);
        Result.m1866constructorimpl(arrayList4);
        cancellableContinuation.resumeWith(arrayList4);
        return Unit.INSTANCE;
    }
}
