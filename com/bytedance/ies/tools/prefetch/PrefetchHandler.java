package com.bytedance.ies.tools.prefetch;

import X.C02L5;
import X.C02LB;
import X.C02N3;
import X.C02N9;
import X.C02NB;
import X.C617602Mh;
import X.InterfaceC1161400gDf;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes.dex */
public final class PrefetchHandler implements InterfaceC1161400gDf {
    public final C02N9 LIZ;
    public final C02LB LIZIZ;
    public final IMonitor LIZJ;
    public final Map<String, Function0<Boolean>> LIZLLL;
    public final List<C02NB> LJ;

    /* renamed from: com.bytedance.ies.tools.prefetch.PrefetchHandler$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        public final /* synthetic */ WeakReference $initCallbackRef;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WeakReference weakReference) {
            super(0);
            this.$initCallbackRef = weakReference;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [X.02NA] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            PrefetchHandler.this.LIZ.LJ(new Function0<Unit>() { // from class: X.02NA
                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    Function0 function0;
                    WeakReference weakReference = this.a.$initCallbackRef;
                    if (weakReference != null && (function0 = (Function0) weakReference.get()) != null) {
                        function0.invoke();
                    }
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC1161400gDf
    public final void prefetch(String str) {
        prefetchWithVariables(str, null);
    }

    @Override // X.InterfaceC1161400gDf
    public final List<PrefetchProcess> getCacheByScheme(String str) {
        System.currentTimeMillis();
        return this.LIZ.LJFF(str, this.LIZJ);
    }

    @Override // X.InterfaceC1161400gDf
    public final PrefetchProcess LIZIZ(PrefetchRequest prefetchRequest) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        PrefetchProcess prefetchProcessLIZIZ = this.LIZ.LIZIZ(prefetchRequest);
        prefetchProcessLIZIZ.setBusinessGetDataStartTimeStamp(jCurrentTimeMillis);
        prefetchProcessLIZIZ.setMonitor(this.LIZJ);
        return prefetchProcessLIZIZ;
    }

    @Override // X.InterfaceC1161400gDf
    public final PrefetchProcess LIZJ(PrefetchRequest prefetchRequest) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        PrefetchProcess prefetchProcessLIZJ = this.LIZ.LIZJ(prefetchRequest);
        prefetchProcessLIZJ.setBusinessGetDataStartTimeStamp(jCurrentTimeMillis);
        prefetchProcessLIZJ.setMonitor(this.LIZJ);
        return prefetchProcessLIZJ;
    }

    @Override // X.InterfaceC1161400gDf
    public final void prefetchWithScheme(String str, SortedMap<String, String> sortedMap) {
        prefetchWithVariables(str, sortedMap);
    }

    @Override // X.InterfaceC1161400gDf
    public final void prefetchWithOccasion(String str, SortedMap<String, String> sortedMap) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start prefetch,occasion :");
        sb.append(str);
        C617602Mh.LIZIZ(StringBuilderCache.release(sb));
        Pair<Collection<C02N3>, SortedMap<String, String>> pairLIZ = this.LIZIZ.LIZ(str);
        if (pairLIZ != null) {
            LIZ(str, pairLIZ.getFirst(), pairLIZ.getSecond(), null, sortedMap);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("No config found for occasion ");
        sb2.append(str);
        sb2.append(", skipping...");
        C617602Mh.LIZJ(StringBuilderCache.release(sb2), null);
    }

    @Override // X.InterfaceC1161400gDf
    public final void prefetchWithVariables(String str, SortedMap<String, ? extends Object> sortedMap) {
        Sequence sequenceAsSequence;
        Sequence sequenceFilter;
        final String str2 = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start prefetch, page scheme: ");
        sb.append(str2);
        C617602Mh.LIZIZ(StringBuilderCache.release(sb));
        List<C02NB> list = this.LJ;
        if (list != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(list)) != null && (sequenceFilter = SequencesKt___SequencesKt.filter(sequenceAsSequence, new Function1<C02NB, Boolean>() { // from class: com.bytedance.ies.tools.prefetch.PrefetchHandler.prefetchWithVariables.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C02NB c02nb) {
                return Boolean.valueOf(c02nb.LIZ());
            }
        })) != null) {
            Iterator it = sequenceFilter.iterator();
            String strConvert = str2;
            while (it.hasNext()) {
                strConvert = ((C02NB) it.next()).convert();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Scheme convert to [schema:");
                sb2.append(strConvert);
                sb2.append("], origin_scheme:");
                sb2.append(str2);
                C617602Mh.LIZ(StringBuilderCache.release(sb2));
            }
            str2 = strConvert;
        }
        UriWrapper uriWrapper = new UriWrapper(str2);
        Pair<Collection<C02N3>, SortedMap<String, String>> pairLIZIZ = this.LIZIZ.LIZIZ(uriWrapper);
        if (pairLIZIZ != null) {
            LIZ(str2, pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), uriWrapper.LIZ(), sortedMap);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("No config found for page ");
        sb3.append(str2);
        sb3.append(", skipping...");
        C617602Mh.LIZJ(StringBuilderCache.release(sb3), null);
    }

    @Override // X.InterfaceC1161400gDf
    public final void prefetchWithSchemeAndConfig(String str, SortedMap<String, String> sortedMap, Collection<C02N3> collection) {
        prefetchWithVariablesAndConfig(str, sortedMap, collection);
    }

    @Override // X.InterfaceC1161400gDf
    public final void prefetchWithOccasionAndConfig(String str, SortedMap<String, String> sortedMap, Collection<C02N3> collection) {
        LIZ(str, collection, null, null, sortedMap);
    }

    @Override // X.InterfaceC1161400gDf
    public final void prefetchWithVariablesAndConfig(String str, SortedMap<String, ? extends Object> sortedMap, Collection<C02N3> collection) {
        Sequence sequenceAsSequence;
        Sequence sequenceFilter;
        final String str2 = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start prefetch, page scheme: ");
        sb.append(str2);
        C617602Mh.LIZIZ(StringBuilderCache.release(sb));
        List<C02NB> list = this.LJ;
        if (list != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(list)) != null && (sequenceFilter = SequencesKt___SequencesKt.filter(sequenceAsSequence, new Function1<C02NB, Boolean>() { // from class: com.bytedance.ies.tools.prefetch.PrefetchHandler.prefetchWithVariablesAndConfig.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C02NB c02nb) {
                return Boolean.valueOf(c02nb.LIZ());
            }
        })) != null) {
            Iterator it = sequenceFilter.iterator();
            String strConvert = str2;
            while (it.hasNext()) {
                strConvert = ((C02NB) it.next()).convert();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Scheme convert to [schema:");
                sb2.append(strConvert);
                sb2.append("], origin_scheme:");
                sb2.append(str2);
                C617602Mh.LIZ(StringBuilderCache.release(sb2));
            }
            str2 = strConvert;
        }
        LIZ(str2, collection, null, new UriWrapper(str2).LIZ(), sortedMap);
    }

    public final void LIZ(String str, Collection<C02N3> collection, SortedMap<String, String> sortedMap, SortedMap<String, String> sortedMap2, SortedMap<String, ? extends Object> sortedMap3) {
        List<String> list;
        this.LIZ.LIZ();
        for (C02N3 c02n3 : collection) {
            if (this.LIZLLL != null && (list = c02n3.LIZJ) != null) {
                for (String str2 : list) {
                    Function0<Boolean> function0 = this.LIZLLL.get(str2);
                    if (function0 == null || !function0.invoke().booleanValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Condition ");
                        sb.append(str2);
                        sb.append(" returned false, skipping this page.");
                        C617602Mh.LIZIZ(StringBuilderCache.release(sb));
                        break;
                    }
                }
            }
            this.LIZ.LIZLLL(str, sortedMap, sortedMap2, sortedMap3, c02n3);
        }
    }

    public PrefetchHandler(ProcessManager processManager, C02L5 c02l5, IMonitor iMonitor, Map map, List list, WeakReference weakReference) {
        this.LIZ = processManager;
        this.LIZIZ = c02l5;
        this.LIZJ = iMonitor;
        this.LIZLLL = map;
        this.LJ = list;
        c02l5.LIZJ(new AnonymousClass1(weakReference));
    }
}
