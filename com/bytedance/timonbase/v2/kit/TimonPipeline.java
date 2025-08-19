package com.bytedance.timonbase.v2.kit;

import X.AbstractC1242390iKI;
import X.C1242380iKH;
import X.C1242520iKV;
import X.C1242550iKY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.TimonException;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TimonPipeline<T> implements ITimonSystem<T> {
    public List<? extends ITimonSystem<T>> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public Map<String, Set<String>> LIZIZ = new LinkedHashMap();
    public final Map<String, ITimonSystem<T>> LIZJ = new LinkedHashMap();
    public final String LIZLLL;
    public final boolean LJ;

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final void LIZJ() {
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LJ(C1242550iKY<T> c1242550iKY) {
        return true;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final HookType LIZ() {
        return HookType.ALL;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Domain domain() {
        return Domain.Test;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Stage stage() {
        return Stage.NETWORK_BL_REQUEST;
    }

    public final boolean LJIIIIZZ(C1242550iKY<T> c1242550iKY) {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (((ITimonSystem) it.next()).LJ(c1242550iKY)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<T> c1242550iKY) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1242550iKY.LIZIZ) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<? extends ITimonSystem<T>> list = this.LIZ;
            ArrayList arrayList = new ArrayList();
            for (T t2 : list) {
                if (((ITimonSystem) t2).LJ(c1242550iKY)) {
                    arrayList.add(t2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ITimonSystem iTimonSystem = (ITimonSystem) it.next();
                try {
                    c1242550iKY.LIZIZ(iTimonSystem.name(), iTimonSystem.LIZIZ(c1242550iKY));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.timonbase.v2.ki.TimonPipeline", "exe", "java/lang/Exception", ProfileManager.VERSION);
                    String strName = iTimonSystem.name();
                    final Function0<Map<String, ? extends String>> function0 = new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.timonbase.v2.kit.TimonPipeline$execute$2$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error", e.getMessage()));
                        }
                    };
                    c1242550iKY.LIZIZ(strName, new ITimonSystem.ExecuteResult(function0) { // from class: X.0iKU
                    });
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                c1242550iKY.LJII.put(iTimonSystem.name(), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                jCurrentTimeMillis = jCurrentTimeMillis2;
            }
            return new C1242520iKV(new ALambdaS843S0100000_12(linkedHashMap, 34), 2);
        }
        List<? extends ITimonSystem<T>> list2 = this.LIZ;
        ArrayList arrayList2 = new ArrayList();
        for (T t3 : list2) {
            if (((ITimonSystem) t3).LJ(c1242550iKY)) {
                arrayList2.add(t3);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ITimonSystem iTimonSystem2 = (ITimonSystem) it2.next();
            try {
                c1242550iKY.LIZIZ(iTimonSystem2.name(), iTimonSystem2.LIZIZ(c1242550iKY));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.timonbase.v2.ki.TimonPipeline", "exe", "java/lang/Exception", ProfileManager.VERSION);
                String strName2 = iTimonSystem2.name();
                final Function0<Map<String, ? extends String>> function02 = new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.timonbase.v2.kit.TimonPipeline$execute$5$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error", e2.getMessage()));
                    }
                };
                c1242550iKY.LIZIZ(strName2, new ITimonSystem.ExecuteResult(function02) { // from class: X.0iKU
                });
            }
        }
        return new C1242520iKV(null, 3);
    }

    public final void LJFF(ITimonSystem<T> iTimonSystem) {
        ITimonSystem[] iTimonSystemArr = {iTimonSystem};
        ArrayList arrayList = new ArrayList();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, iTimonSystemArr);
        Map<String, Set<String>> mutableMap = MapsKt__MapsKt.toMutableMap(this.LIZIZ);
        Iterator it = arrayList.iterator();
        boolean zLJI = false;
        while (it.hasNext()) {
            ITimonSystem<T> iTimonSystem2 = (ITimonSystem) it.next();
            if (this.LJ && this.LIZJ.containsKey(iTimonSystem2.name())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("system [");
                sb.append(iTimonSystem2.name());
                sb.append("] already exist.");
                throw new TimonException(StringBuilderCache.release(sb));
            }
            this.LIZJ.put(iTimonSystem2.name(), iTimonSystem2);
            zLJI |= LJI(mutableMap, iTimonSystem2);
        }
        if (zLJI) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<Map.Entry<String, Set<String>>> it2 = mutableMap.entrySet().iterator();
            while (it2.hasNext()) {
                if (LJII(it2.next().getKey(), mutableMap, linkedHashMap, new LinkedHashSet())) {
                    if (this.LJ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("添加");
                        sb2.append(ArraysKt___ArraysKt.joinToString$default(iTimonSystemArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                        sb2.append("时，出现环形依赖，请检查其依赖配置");
                        throw new TimonException(StringBuilderCache.release(sb2));
                    }
                    return;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, Set<String>> entry : mutableMap.entrySet()) {
                LJIIIZ(entry.getKey(), linkedHashMap2, mutableMap, entry.getValue());
            }
            for (Map.Entry entry2 : CollectionsKt___CollectionsKt.sortedWith(linkedHashMap2.entrySet(), new Comparator<T>() { // from class: X.02DD
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Number) ((Map.Entry) t2).getValue()).intValue()), Integer.valueOf(((Number) ((Map.Entry) t3).getValue()).intValue()));
                }
            })) {
                String str = (String) entry2.getKey();
                ((Number) entry2.getValue()).intValue();
                Object obj = ((LinkedHashMap) this.LIZJ).get(str);
                if (obj == null) {
                    if (this.LJ) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("system [");
                        sb3.append(str);
                        sb3.append("] not found.");
                        throw new TimonException(StringBuilderCache.release(sb3));
                    }
                } else {
                    arrayList2.add(obj);
                }
            }
            Map<String, ITimonSystem<T>> map = this.LIZJ;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry3 : ((LinkedHashMap) map).entrySet()) {
                if (!linkedHashMap2.containsKey(entry3.getKey())) {
                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                }
            }
            Iterator<T> it3 = linkedHashMap3.values().iterator();
            while (it3.hasNext()) {
                arrayList2.add(it3.next());
            }
            this.LIZ = arrayList2;
            this.LIZIZ = mutableMap;
            return;
        }
        this.LIZ = CollectionsKt___CollectionsKt.plus((Collection) this.LIZ, (Iterable) arrayList);
    }

    public TimonPipeline(String str, boolean z) {
        this.LIZLLL = str;
        this.LJ = z;
    }

    public static boolean LJI(Map map, ITimonSystem iTimonSystem) {
        if (!(iTimonSystem instanceof C1242380iKH)) {
            if (!(iTimonSystem instanceof AbstractC1242390iKI)) {
                return false;
            }
            iTimonSystem.getClass();
            return LJI(map, null);
        }
        iTimonSystem.name();
        iTimonSystem.getClass();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJ(int i, String str, Map<String, Integer> map) {
        if (this.LJ && i < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("system [");
            sb.append(str);
            sb.append("] position is invalid.");
            throw new TimonException(StringBuilderCache.release(sb));
        }
        if (i == map.size()) {
            map.put(str, Integer.valueOf(i));
            return;
        }
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            Object key = entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            if (iIntValue >= i) {
                map.put(key, Integer.valueOf(iIntValue + 1));
            }
        }
        map.put(str, Integer.valueOf(i));
    }

    public static boolean LJII(String str, Map map, Map map2, Set set) {
        if (map2.containsKey(str)) {
            Boolean bool = (Boolean) ((LinkedHashMap) map2).get(str);
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
        if (set.add(str)) {
            Set set2 = (Set) map.get(str);
            if (set2 != null) {
                Iterator<T> it = set2.iterator();
                while (it.hasNext()) {
                    if (LJII((String) it.next(), map, map2, set)) {
                        return true;
                    }
                }
            }
            set.remove(str);
            map2.put(str, Boolean.FALSE);
            return false;
        }
        map2.put(str, Boolean.TRUE);
        return true;
    }

    public final int LJIIIZ(String str, Map map, Map map2, Set set) {
        if (map.containsKey(str)) {
            Object obj = ((LinkedHashMap) map).get(str);
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            return ((Number) obj).intValue();
        }
        Object obj2 = ((LinkedHashMap) this.LIZJ).get(str);
        if (this.LJ && obj2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("system [");
            sb.append(str);
            sb.append("] not found.");
            throw new TimonException(StringBuilderCache.release(sb));
        }
        if (set != null && !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            String str2 = "";
            int iIntValue = -1;
            while (it.hasNext()) {
                String str3 = (String) it.next();
                int iLJIIIZ = LJIIIZ(str3, map, map2, (Set) map2.get(str3));
                if (iLJIIIZ > iIntValue) {
                    str2 = str3;
                    iIntValue = iLJIIIZ;
                }
            }
            Integer num = (Integer) ((LinkedHashMap) map).get(str2);
            if (num != null) {
                iIntValue = num.intValue();
            } else if (this.LJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unexpected error, system[");
                sb2.append(str2);
                sb2.append("]'s pos in systemPos not found.");
                throw new TimonException(StringBuilderCache.release(sb2));
            }
            int i = iIntValue + 1;
            LJIIJ(i, str, map);
            return i;
        }
        int size = map.size();
        LJIIJ(size, str, map);
        return size;
    }
}
