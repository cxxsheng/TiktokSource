package io.github.alexzhirkevich.compottie;

import X.C0EVB;
import X.C0FAT;
import X.C0FOV;
import io.github.alexzhirkevich.compottie.internal.assets.FontList;
import io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottieComposition$loadFontsInternal$2", f = "LottieComposition.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LottieComposition$loadFontsInternal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends C0FOV>>, Object> {
    public final /* synthetic */ C0EVB $fontManager;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LottieComposition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieComposition$loadFontsInternal$2(LottieComposition lottieComposition, C0EVB c0evb, Continuation<? super LottieComposition$loadFontsInternal$2> continuation) {
        super(2, continuation);
        this.this$0 = lottieComposition;
        this.$fontManager = c0evb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LottieComposition$loadFontsInternal$2 lottieComposition$loadFontsInternal$2 = new LottieComposition$loadFontsInternal$2(this.this$0, this.$fontManager, continuation);
        lottieComposition$loadFontsInternal$2.L$0 = obj;
        return lottieComposition$loadFontsInternal$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends C0FOV>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.HashMap, java.util.LinkedHashMap] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map<String, C0FOV> map;
        List<LottieFontAsset> list;
        ?? EmptyMap;
        List listFilterNotNull;
        List listFlatten;
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                map = (Map) this.L$0;
                ResultKt.throwOnFailure(objAwaitAll);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            LottieComposition lottieComposition = this.this$0;
            map = lottieComposition.LJIIIZ;
            FontList fontList = lottieComposition.LIZ.LJIIIIZZ;
            if (fontList != null && (list = fontList.LIZ) != null) {
                C0EVB c0evb = this.$fontManager;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new LottieComposition$loadFontsInternal$2$1$1(list.get(i2), c0evb, null), 3, null));
                }
                this.L$0 = map;
                this.label = 1;
                objAwaitAll = AwaitKt.awaitAll(arrayList, this);
                if (objAwaitAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            EmptyMap = MapsKt__MapsKt.emptyMap();
            return MapsKt__MapsKt.plus(map, (Map) EmptyMap);
        }
        List list2 = (List) objAwaitAll;
        if (list2 != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list2)) != null && (listFlatten = CollectionsKt__IterablesKt.flatten(listFilterNotNull)) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : listFlatten) {
                Object first = ((Pair) obj2).getFirst();
                Object arrayList2 = linkedHashMap.get(first);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(first, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (!((List) entry.getValue()).isEmpty()) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                Object key = entry2.getKey();
                Iterable iterable = (Iterable) entry2.getValue();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((Pair) it.next()).getSecond());
                }
                EmptyMap.put(key, new C0FAT(arrayList3));
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        return MapsKt__MapsKt.plus(map, (Map) EmptyMap);
    }
}
