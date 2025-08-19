package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;

/* loaded from: classes17.dex */
public final class ParametrizedCacheEntry<T> {
    public final ConcurrentHashMap<List<KTypeWrapper>, Result<KSerializer<T>>> serializers = new ConcurrentHashMap<>();

    /* renamed from: computeIfAbsent-gIAlu-s, reason: not valid java name */
    public final Object m3559computeIfAbsentgIAlus(List<? extends KType> types, Function0<? extends KSerializer<T>> producer) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(producer, "producer");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(types, 10));
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(new KTypeWrapper((KType) it.next()));
        }
        ConcurrentHashMap<List<KTypeWrapper>, Result<KSerializer<T>>> concurrentHashMap = this.serializers;
        Result<KSerializer<T>> resultM1865boximpl = concurrentHashMap.get(arrayList);
        if (resultM1865boximpl == null) {
            try {
                objCreateFailure = (KSerializer) producer.invoke();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            resultM1865boximpl = Result.m1865boximpl(objCreateFailure);
            Result<KSerializer<T>> resultPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList, resultM1865boximpl);
            if (resultPutIfAbsent != null) {
                resultM1865boximpl = resultPutIfAbsent;
            }
        }
        Intrinsics.checkNotNullExpressionValue(resultM1865boximpl, "getOrPut(...)");
        return resultM1865boximpl.m1875unboximpl();
    }
}
