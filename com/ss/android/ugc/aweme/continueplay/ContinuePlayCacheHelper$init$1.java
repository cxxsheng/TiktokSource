package com.ss.android.ugc.aweme.continueplay;

import X.C0KKE;
import X.C526080KdP;
import Y.AComparatorS66S0000000_12;
import com.bytedance.keva.Keva;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.continueplay.ContinuePlayCacheHelper$init$1", f = "ContinuePlayCacheHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ContinuePlayCacheHelper$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public ContinuePlayCacheHelper$init$1(Continuation<? super ContinuePlayCacheHelper$init$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContinuePlayCacheHelper$init$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iLIZJ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = ContinuePlayCacheHelper.LIZ;
            if (!ContinuePlayCacheHelper.LJ.get()) {
                Set<Map.Entry<String, ?>> setEntrySet = ((Keva) ContinuePlayCacheHelper.LIZJ.getValue()).getAll().entrySet();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
                Iterator<T> it = setEntrySet.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    Lazy lazy2 = ContinuePlayCacheHelper.LIZ;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    arrayList.add(TuplesKt.to(entry.getKey(), ContinuePlayCacheHelper.LJIIIIZZ(String.valueOf(entry.getValue()))));
                }
                List<Pair> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS66S0000000_12(3));
                C0KKE c0kke = ContinuePlayLocalCacheExp.LIZ;
                if (ContinuePlayDiskCacheExp.LIZ()) {
                    iLIZJ = ContinuePlayDiskCacheExp.LIZIZ().LIZJ();
                } else {
                    iLIZJ = ((C0KKE) ContinuePlayLocalCacheExp.LIZIZ.getValue()).LIZJ();
                }
                Iterator it2 = CollectionsKt___CollectionsKt.drop(listSortedWith, iLIZJ).iterator();
                while (it2.hasNext()) {
                    ((Keva) ContinuePlayCacheHelper.LIZJ.getValue()).erase((String) ((Pair) it2.next()).getFirst());
                }
                for (Pair pair : listSortedWith) {
                    if (pair.getSecond() != null) {
                        C526080KdP c526080KdPLIZJ = ContinuePlayCacheHelper.LIZJ();
                        Object first = pair.getFirst();
                        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
                        Object second = pair.getSecond();
                        Intrinsics.checkNotNull(second);
                        c526080KdPLIZJ.put(first, second);
                    }
                }
                ContinuePlayCacheHelper.LJ.set(true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
