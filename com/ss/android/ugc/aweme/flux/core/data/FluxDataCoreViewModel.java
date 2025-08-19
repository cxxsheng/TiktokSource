package com.ss.android.ugc.aweme.flux.core.data;

import X.C1240920iHv;
import X.C789000UqV;
import X.C789010UqW;
import X.C791740Uuv;
import X.C791750Uuw;
import X.C791900UvB;
import X.C791910UvC;
import X.C791920UvD;
import X.C791930UvE;
import X.C792950Uws;
import X.C795820V3p;
import Y.AComparatorS72S0000000_19;
import Y.AComparatorS802S0100000_19;
import android.os.Build;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.flux.component.FluxComponentGlobalRegister;
import com.ss.android.ugc.aweme.flux.component.FluxComponentWrapper;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister;
import com.ss.android.ugc.aweme.flux.core.data.FluxComponentDataAction;
import com.ss.android.ugc.aweme.flux.core.data.FluxComponentIntent;
import com.ss.android.ugc.aweme.flux.core.strategy.business.BasicModeStrategy;
import com.ss.android.ugc.aweme.flux.exp.FluxFixBasic;
import com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow;
import defpackage.c3;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes13.dex */
public final class FluxDataCoreViewModel extends ViewModel {
    public final C791750Uuw a;
    public final C791900UvB<C791740Uuv> b;
    public final BlockMutableSharedFlow<C791740Uuv> c;
    public final C791920UvD<C791740Uuv> d;
    public final Lazy e;
    public C791910UvC f;
    public final Lazy g;

    public final c3 dl1() {
        return (c3) this.e.getValue();
    }

    public final void Zk1(FluxComponentIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), C795820V3p.LIZ, null, new FluxDataCoreViewModel$dispatchOuterIntent$1(this, intent, null), 2, null);
    }

    public final void al1(FluxComponentIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        BuildersKt.launch(ViewModelKt.getViewModelScope(this), Dispatchers.getUnconfined(), CoroutineStart.UNDISPATCHED, new FluxDataCoreViewModel$dispatchOuterIntentImmediate$1(this, intent, null));
    }

    public final String fl1(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.a.LIZ.hashCode());
        sb.append("]: ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public FluxDataCoreViewModel(C791750Uuw pageParams) {
        C791740Uuv c791740Uuv;
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        this.a = pageParams;
        C791900UvB<C791740Uuv> c791900UvB = new C791900UvB<>();
        ((ArrayList) c791900UvB.LIZ).add(new BasicModeStrategy());
        this.b = c791900UvB;
        if (FluxFixBasic.LIZ()) {
            c791740Uuv = new C791740Uuv(pageParams, 14);
        } else {
            c791740Uuv = new C791740Uuv(null, 15);
        }
        BlockMutableSharedFlow<C791740Uuv> blockMutableSharedFlow = new BlockMutableSharedFlow<>(c791740Uuv);
        ((ArrayList) blockMutableSharedFlow.LIZ).add(new FluxDataCoreViewModel$_businessDataFlow$1$1(this, null));
        this.c = blockMutableSharedFlow;
        this.d = new C791920UvD<>(blockMutableSharedFlow);
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<C789000UqV>() { // from class: com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$componentComposer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C789000UqV invoke() {
                List<FluxComponentWrapper> second;
                int iIntValue;
                List listEmptyList;
                Set setLIZ = FluxComponentGlobalRegister.LIZ(this.this$0.a);
                FluxDataCoreViewModel fluxDataCoreViewModel = this.this$0;
                ArrayList arrayList = new ArrayList();
                for (Object obj : setLIZ) {
                    if (((IFluxComponentRegister) obj).LJIIIZ(fluxDataCoreViewModel.a)) {
                        arrayList.add(obj);
                    }
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                if (mutableList.isEmpty()) {
                    C1240920iHv.LIZJ(this.this$0.fl1("FluxComponentComposer: init but empty, pageParams is null = false"), null);
                }
                C789000UqV c789000UqV = new C789000UqV();
                FluxDataCoreViewModel fluxDataCoreViewModel2 = this.this$0;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it = mutableList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new FluxComponentWrapper((IFluxComponentRegister) it.next()));
                }
                StringBuilder sb = new StringBuilder("FluxComponentComposer: init = ");
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((FluxComponentWrapper) it2.next()).LIZIZ);
                }
                sb.append(arrayList3);
                C1240920iHv.LIZ(fluxDataCoreViewModel2.fl1(sb.toString()));
                c789000UqV.LIZ.LIZ();
                c789000UqV.LIZIZ.LIZ();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    FluxComponentWrapper fluxComponentWrapper = (FluxComponentWrapper) it3.next();
                    String str = fluxComponentWrapper.LIZIZ;
                    if (!c789000UqV.LIZIZ.LIZ.containsKey(str)) {
                        c789000UqV.LIZIZ.LIZ.put(str, fluxComponentWrapper);
                        String str2 = fluxComponentWrapper.LIZJ;
                        if (!Intrinsics.areEqual(str2, str)) {
                            if (str2 != null) {
                                Map<String, Pair<Set<String>, List<FluxComponentWrapper>>> map = c789000UqV.LIZIZ.LIZIZ;
                                Pair<Set<String>, List<FluxComponentWrapper>> pair = map.get(str2);
                                if (pair == null) {
                                    pair = TuplesKt.to(new LinkedHashSet(), new ArrayList());
                                    map.put(str2, pair);
                                }
                                Pair<Set<String>, List<FluxComponentWrapper>> pair2 = pair;
                                Set<String> first = pair2.getFirst();
                                List<FluxComponentWrapper> second2 = pair2.getSecond();
                                if (first.add(str)) {
                                    Integer num = fluxComponentWrapper.LIZLLL;
                                    if (num != null) {
                                        num.intValue();
                                        int iBinarySearch$default = CollectionsKt__CollectionsKt.binarySearch$default(second2, fluxComponentWrapper, new AComparatorS72S0000000_19(74), 0, 0, 12, null);
                                        if (iBinarySearch$default < 0) {
                                            iBinarySearch$default = (-iBinarySearch$default) - 1;
                                        }
                                        second2.add(iBinarySearch$default, fluxComponentWrapper);
                                    } else {
                                        second2.add(fluxComponentWrapper);
                                    }
                                    Map<String, Integer> map2 = c789000UqV.LIZIZ.LIZJ;
                                    map2.put(str, Integer.valueOf(((Number) C792950Uws.LIZ(map2, str, 0)).intValue() + 1));
                                }
                            } else {
                                c789000UqV.LIZIZ.LIZJ.put(str, 0);
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Component ");
                            sb2.append(str);
                            sb2.append(" cannot depend on itself");
                            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                        }
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (FluxComponentWrapper fluxComponentWrapper2 : c789000UqV.LIZIZ.LIZ.values()) {
                    String str3 = fluxComponentWrapper2.LIZJ;
                    if (str3 != null && !c789000UqV.LIZIZ.LIZ.containsKey(str3)) {
                        linkedHashSet.add(fluxComponentWrapper2.LIZIZ);
                    }
                }
                Collection<FluxComponentWrapper> collectionValues = c789000UqV.LIZIZ.LIZ.values();
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10)), 16));
                for (FluxComponentWrapper fluxComponentWrapper3 : collectionValues) {
                    String str4 = fluxComponentWrapper3.LIZIZ;
                    String str5 = fluxComponentWrapper3.LIZJ;
                    if (str5 == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(str5)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Pair pair3 = TuplesKt.to(str4, listEmptyList);
                    linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                for (String str6 : linkedHashMap.keySet()) {
                    if (!linkedHashSet2.contains(str6)) {
                        C789000UqV.LJII(linkedHashSet3, linkedHashSet4, linkedHashSet2, linkedHashMap, str6);
                    }
                }
                if (!linkedHashSet4.isEmpty()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Cycle detected: ");
                    sb3.append(linkedHashSet4);
                    String msg = StringBuilderCache.release(sb3);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("FluxComponentComposer");
                    sb4.append('|');
                    sb4.append(msg);
                    C1240920iHv.LJ(StringBuilderCache.release(sb4));
                }
                linkedHashSet.addAll(linkedHashSet4);
                for (String str7 : c789000UqV.LJIIIIZZ(linkedHashSet)) {
                    if (c789000UqV.LIZIZ.LIZ.remove(str7) != null) {
                        Iterator<T> it4 = c789000UqV.LIZIZ.LIZIZ.values().iterator();
                        while (it4.hasNext()) {
                            Pair pair4 = (Pair) it4.next();
                            Set set = (Set) pair4.getFirst();
                            List list = (List) pair4.getSecond();
                            if (set.contains(str7)) {
                                set.remove(str7);
                                if (Build.VERSION.SDK_INT >= 24) {
                                    list.removeIf(new C789010UqW(new ALambdaS70S1000000_19(str7, 1)));
                                } else {
                                    Iterator it5 = list.iterator();
                                    while (it5.hasNext()) {
                                        if (Intrinsics.areEqual(((FluxComponentWrapper) it5.next()).LIZIZ, str7)) {
                                            it5.remove();
                                        }
                                    }
                                }
                            }
                        }
                        c789000UqV.LIZIZ.LIZIZ.remove(str7);
                        c789000UqV.LIZIZ.LIZJ.remove(str7);
                        synchronized (c789000UqV.LIZIZ.LIZLLL) {
                            List<FluxComponentWrapper> list2 = c789000UqV.LIZIZ.LIZLLL;
                            if (Build.VERSION.SDK_INT >= 24) {
                                list2.removeIf(new C789010UqW(new ALambdaS70S1000000_19(str7, 0)));
                            } else {
                                Iterator<FluxComponentWrapper> it6 = list2.iterator();
                                while (it6.hasNext()) {
                                    if (Intrinsics.areEqual(it6.next().LIZIZ, str7)) {
                                        it6.remove();
                                    }
                                }
                            }
                        }
                        c789000UqV.LIZJ.remove(str7);
                    }
                }
                c789000UqV.LIZIZ.LIZLLL.clear();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(c789000UqV.LIZIZ.LIZJ);
                ArrayDeque arrayDeque = new ArrayDeque();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getValue();
                    if (num2 != null && num2.intValue() == 0) {
                        linkedHashMap3.put(entry.getKey(), entry.getValue());
                    }
                }
                arrayDeque.addAll(CollectionsKt___CollectionsKt.sortedWith(linkedHashMap3.keySet(), new AComparatorS802S0100000_19(new AComparatorS802S0100000_19(c789000UqV, 7), 8)));
                while (!arrayDeque.isEmpty()) {
                    Object objRemoveFirst = arrayDeque.removeFirst();
                    FluxComponentWrapper fluxComponentWrapper4 = c789000UqV.LIZIZ.LIZ.get(objRemoveFirst);
                    if (fluxComponentWrapper4 != null) {
                        c789000UqV.LIZIZ.LIZLLL.add(fluxComponentWrapper4);
                    }
                    Pair<Set<String>, List<FluxComponentWrapper>> pair5 = c789000UqV.LIZIZ.LIZIZ.get(objRemoveFirst);
                    if (pair5 != null && (second = pair5.getSecond()) != null) {
                        Iterator<T> it7 = second.iterator();
                        while (it7.hasNext()) {
                            String str8 = ((FluxComponentWrapper) it7.next()).LIZIZ;
                            Integer num3 = (Integer) linkedHashMap2.get(str8);
                            if (num3 != null) {
                                iIntValue = num3.intValue() - 1;
                            } else {
                                iIntValue = 0;
                            }
                            linkedHashMap2.put(str8, Integer.valueOf(iIntValue));
                            Integer num4 = (Integer) linkedHashMap2.get(str8);
                            if (num4 != null && num4.intValue() == 0) {
                                arrayDeque.add(str8);
                            }
                        }
                    }
                }
                c789000UqV.LIZ.LIZIZ(c789000UqV.LIZIZ);
                StringBuilder sb5 = new StringBuilder("FluxComponentComposer: result = ");
                List<FluxComponentWrapper> list3 = c789000UqV.LIZIZ.LIZLLL;
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it8 = list3.iterator();
                while (it8.hasNext()) {
                    arrayList4.add(((FluxComponentWrapper) it8.next()).LIZIZ);
                }
                sb5.append(arrayList4);
                C1240920iHv.LIZ(fluxDataCoreViewModel2.fl1(sb5.toString()));
                return c789000UqV;
            }
        });
        this.f = new C791910UvC(0);
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(626));
    }

    public final BlockMutableSharedFlow<FluxComponentDataAction> el1(KClass<? extends FluxComponentDataAction> kClass) {
        Object destroyComponentsData;
        String qualifiedName = kClass.getQualifiedName();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.g.getValue();
        Object blockMutableSharedFlow = concurrentHashMap.get(qualifiedName);
        if (blockMutableSharedFlow == null) {
            FluxComponentDataAction.Companion.getClass();
            if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(FluxComponentDataAction.CreateComponentsData.class))) {
                destroyComponentsData = new FluxComponentDataAction.CreateComponentsData(SetsKt__SetsKt.emptySet());
            } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(FluxComponentDataAction.BindComponentsData.class))) {
                destroyComponentsData = new FluxComponentDataAction.BindComponentsData(SetsKt__SetsKt.emptySet());
            } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(FluxComponentDataAction.DisplayComponentsData.class))) {
                destroyComponentsData = new FluxComponentDataAction.DisplayComponentsData(SetsKt__SetsKt.emptySet());
            } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(FluxComponentDataAction.HideComponentsData.class))) {
                destroyComponentsData = new FluxComponentDataAction.HideComponentsData(SetsKt__SetsKt.emptySet());
            } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(FluxComponentDataAction.UnbindComponentsData.class))) {
                destroyComponentsData = new FluxComponentDataAction.UnbindComponentsData(SetsKt__SetsKt.emptySet());
            } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(FluxComponentDataAction.DestroyComponentsData.class))) {
                destroyComponentsData = new FluxComponentDataAction.DestroyComponentsData(SetsKt__SetsKt.emptySet());
            } else {
                throw new IllegalArgumentException("actionClass must be one of FluxComponentDataAction's subclass");
            }
            blockMutableSharedFlow = new BlockMutableSharedFlow(destroyComponentsData);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(qualifiedName, blockMutableSharedFlow);
            if (objPutIfAbsent != null) {
                blockMutableSharedFlow = objPutIfAbsent;
            }
        }
        return (BlockMutableSharedFlow) blockMutableSharedFlow;
    }

    public final Object cl1(FluxComponentDataAction fluxComponentDataAction, Continuation<? super Unit> continuation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event was emit: name = ");
        sb.append(fluxComponentDataAction.getClass().getSimpleName());
        sb.append(' ');
        sb.append(fluxComponentDataAction.getSet());
        C1240920iHv.LIZ(fl1(StringBuilderCache.release(sb)));
        Object objLIZ = el1(Reflection.getOrCreateKotlinClass(fluxComponentDataAction.getClass())).LIZ(new FluxDataCoreViewModel$emitEvent$2(fluxComponentDataAction, null), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    public final Object gl1(IFluxIntent iFluxIntent, Continuation<? super Unit> continuation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iFluxIntent.getClass().getSimpleName());
        sb.append(" is processing");
        C1240920iHv.LJ(fl1(StringBuilderCache.release(sb)));
        if (iFluxIntent instanceof FluxComponentIntent.ViewHolderInit) {
            if (!FluxFixBasic.LIZ()) {
                Object objLIZ = this.c.LIZ(new FluxDataCoreViewModel$processIntentInner$2(iFluxIntent, null), continuation);
                if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZ;
                }
                return Unit.INSTANCE;
            }
        } else {
            if (iFluxIntent instanceof C791930UvE) {
                Object objBl1 = bl1(this.f, new ALambdaS903S0100000_19(iFluxIntent, 470), continuation);
                if (objBl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objBl1;
                }
                return Unit.INSTANCE;
            }
            if (!(iFluxIntent instanceof FluxComponentIntent.CleanMode) && !(iFluxIntent instanceof FluxComponentIntent.DiggToDestroySomeComponents)) {
                if (iFluxIntent instanceof FluxComponentIntent.ViewHolderBind) {
                    Object objLIZ2 = this.c.LIZ(new FluxDataCoreViewModel$processIntentInner$4(this, iFluxIntent, null), continuation);
                    if (objLIZ2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objLIZ2;
                    }
                    return Unit.INSTANCE;
                }
                if (iFluxIntent instanceof FluxComponentIntent.ViewHolderSelect) {
                    Object objLIZ3 = this.c.LIZ(new FluxDataCoreViewModel$processIntentInner$5(null), continuation);
                    if (objLIZ3 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objLIZ3;
                    }
                    return Unit.INSTANCE;
                }
                if (iFluxIntent instanceof FluxComponentIntent.ViewHolderUnBind) {
                    Object objLIZ4 = this.c.LIZ(new FluxDataCoreViewModel$processIntentInner$6(null), continuation);
                    if (objLIZ4 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objLIZ4;
                    }
                    return Unit.INSTANCE;
                }
                if (iFluxIntent instanceof FluxComponentIntent.ViewHolderUnSelect) {
                    Object objLIZ5 = this.c.LIZ(new FluxDataCoreViewModel$processIntentInner$7(null), continuation);
                    if (objLIZ5 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objLIZ5;
                    }
                    return Unit.INSTANCE;
                }
                if (iFluxIntent instanceof FluxComponentIntent.VideoViewHolderDestroy) {
                    Object objBl12 = bl1(this.f, AFLambdaS377S0000000_19.get$arr$(345), continuation);
                    if (objBl12 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objBl12;
                    }
                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object bl1(X.C791910UvC r7, kotlin.jvm.functions.Function1<? super X.C791910UvC, X.C791910UvC> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$emit$1
            if (r0 == 0) goto L49
            r5 = r9
            com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$emit$1 r5 = (com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$emit$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L49
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L2f
            if (r0 != r2) goto L4f
            java.lang.Object r1 = r5.L$1
            X.0UvC r1 = (X.C791910UvC) r1
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel r0 = (com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel) r0
            kotlin.ResultKt.throwOnFailure(r4)
        L2a:
            r0.f = r1
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.Object r1 = r8.invoke(r7)
            X.0UvC r1 = (X.C791910UvC) r1
            X.0UvC r0 = r6.f
            r5.L$0 = r6
            r5.L$1 = r1
            r5.label = r2
            java.lang.Object r0 = r6.Yk1(r0, r1, r5)
            if (r0 != r3) goto L47
            return r3
        L47:
            r0 = r6
            goto L2a
        L49:
            com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$emit$1 r5 = new com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$emit$1
            r5.<init>(r6, r9)
            goto L12
        L4f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel.bl1(X.0UvC, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Yk1(X.C791910UvC r11, X.C791910UvC r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel.Yk1(X.0UvC, X.0UvC, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
