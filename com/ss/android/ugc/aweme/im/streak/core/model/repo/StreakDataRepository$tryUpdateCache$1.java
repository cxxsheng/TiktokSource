package com.ss.android.ugc.aweme.im.streak.core.model.repo;

import X.C15N6;
import X.C1748600vUl;
import androidx.collection.RenamedLruCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository$tryUpdateCache$1", f = "StreakDataRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class StreakDataRepository$tryUpdateCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public StreakDataRepository$tryUpdateCache$1(Continuation<? super StreakDataRepository$tryUpdateCache$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreakDataRepository$tryUpdateCache$1(continuation);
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
            C1748600vUl.LJFF(C1748600vUl.LIZ, "tryUpdateCache", null, 6);
            HashSet hashSet = new HashSet();
            Map mapSnapshot = ((RenamedLruCache) StreakDataRepository.LIZLLL.getValue()).snapshot();
            ArrayList arrayList = new ArrayList(mapSnapshot.size());
            Iterator it = mapSnapshot.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((C15N6) ((Map.Entry) it.next()).getValue()).LIZ.h);
            }
            hashSet.addAll(arrayList);
            Map mapSnapshot2 = ((RenamedLruCache) StreakDataRepository.LIZJ.getValue()).snapshot();
            ArrayList arrayList2 = new ArrayList(mapSnapshot2.size());
            Iterator it2 = mapSnapshot2.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C15N6) ((Map.Entry) it2.next()).getValue()).LIZ.h);
            }
            hashSet.addAll(arrayList2);
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                StreakDataRepository.LJ((String) it3.next(), null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
