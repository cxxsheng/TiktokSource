package com.bytedance.wave.kit;

import X.AbstractC745160T4t;
import X.AbstractC745520T6d;
import X.C0T42;
import X.C0T5O;
import X.C0T5U;
import X.C0T6T;
import X.C0T6W;
import X.C0T6Y;
import X.C0T6Z;
import X.C0T74;
import X.C744960T3z;
import X.C745170T4u;
import X.C745180T4v;
import X.C745510T6c;
import X.C745530T6e;
import X.InterfaceC620502Nk;
import com.bytedance.wave.core.WaveException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS175S0400000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS4S0402000_18;
import kotlin.jvm.internal.ALambdaS73S0500000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PerformanceMonitor extends C0T6T {
    public final Set<Object> LJ;
    public final Map<Object, C0T5O> LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final List<C745530T6e> LJIIIZ;

    @Override // X.C0T6T, X.C0T73
    public void onEvent(AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event);
        if ((event instanceof C0T6Z) || (event instanceof C0T6W)) {
            this.LJFF.put(event.LIZ, event.LIZIZ);
        }
        Iterator<T> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            ((C745530T6e) it.next()).LIZIZ(new ALambdaS902S0100000_18(event, 1));
        }
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Map<String, String> mapLJFF = LJFF(sourceTag, "start");
        Iterator<T> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            ((C745530T6e) it.next()).LIZ(sourceTag, mapLJFF, this.LJIIIIZZ, this.LIZIZ, new ALambdaS175S0400000_18(this, sourceTag, mapLJFF, args, 0));
        }
    }

    public final Map LJFF(Object obj, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("net_name", this.LJI);
        linkedHashMap.put("net_id", this.LJII);
        linkedHashMap.put("node_name", obj.toString());
        linkedHashMap.put("is_net", C744960T3z.LIZ(Intrinsics.areEqual(this.LJI, obj.toString())));
        linkedHashMap.put("event_type", str);
        return linkedHashMap;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerformanceMonitor(String netName, String netId, InterfaceC620502Nk... reporters) {
        this(netName, netId, "wave_publish", CollectionsKt__CollectionsJVMKt.listOf(new C745530T6e(CollectionsKt__CollectionsKt.emptyList(), ArraysKt___ArraysJvmKt.asList(reporters))));
        Intrinsics.checkNotNullParameter(netName, "netName");
        Intrinsics.checkNotNullParameter(netId, "netId");
        Intrinsics.checkNotNullParameter(reporters, "reporters");
    }

    @Override // X.C0T6T
    public void onCustomEvent(Object sourceTag, C0T5O happenTime, Object info) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        Intrinsics.checkNotNullParameter(info, "info");
        Iterator<T> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            ((C745530T6e) it.next()).LIZIZ(new ALambdaS241S0300000_18(sourceTag, happenTime, info, 0));
        }
    }

    @Override // X.C0T6T
    public void onOtherEvent(Object sourceTag, C0T5O happenTime, AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof C0T6Y) && !(event instanceof C745510T6c)) {
            Iterator<T> it = this.LJIIIZ.iterator();
            while (it.hasNext()) {
                ((C745530T6e) it.next()).LIZIZ(new ALambdaS241S0300000_18(sourceTag, happenTime, event, 1));
            }
            return;
        }
        Map<String, String> mapLJFF = LJFF(sourceTag, "after_cancel");
        Object obj = ((LinkedHashMap) this.LJFF).get(sourceTag);
        Intrinsics.checkNotNull(obj);
        C0T5O c0t5oLIZJ = event.LIZIZ.LIZJ((C0T5O) obj);
        long j = c0t5oLIZJ.LIZ;
        long j2 = c0t5oLIZJ.LIZIZ;
        mapLJFF.put("cpu_dur_ms", String.valueOf(j));
        mapLJFF.put("absolute_dur_ms", String.valueOf(j2));
        Iterator<T> it2 = this.LJIIIZ.iterator();
        while (it2.hasNext()) {
            ((C745530T6e) it2.next()).LIZ(sourceTag, mapLJFF, this.LJIIIIZZ, this.LIZIZ, new ALambdaS73S0500000_18(this, sourceTag, mapLJFF, happenTime, event, 0));
        }
    }

    public PerformanceMonitor(String netName, String netId, String spaceName, List<C745530T6e> processes) {
        Intrinsics.checkNotNullParameter(netName, "netName");
        Intrinsics.checkNotNullParameter(netId, "netId");
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(processes, "processes");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = processes.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((C745530T6e) it.next()).LIZ);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            List<Object> listEmptyList = ((C0T5U) it2.next()).LIZJ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listEmptyList);
        }
        super(arrayList2, null, 1);
        this.LJI = netName;
        this.LJII = netId;
        this.LJIIIIZZ = spaceName;
        this.LJIIIZ = processes;
        this.LJ = new LinkedHashSet();
        this.LJFF = new LinkedHashMap();
    }

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Map<String, String> mapLJFF;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
        boolean z = cause instanceof C745180T4v;
        if (z) {
            mapLJFF = LJFF(sourceTag, "cancel_out");
            mapLJFF.put("cpu_dur_ms", String.valueOf(i));
            mapLJFF.put("absolute_dur_ms", String.valueOf(i2));
        } else if (cause instanceof C745170T4u) {
            mapLJFF = LJFF(sourceTag, "cancel_inner");
            mapLJFF.put("cpu_dur_ms", String.valueOf(i));
            mapLJFF.put("absolute_dur_ms", String.valueOf(i2));
            C745170T4u c745170T4u = (C745170T4u) cause;
            mapLJFF.put("error_code", String.valueOf(c745170T4u.LIZ.getCode()));
            mapLJFF.put("error_msg", C0T74.LIZ(400, c745170T4u.LIZ.getT()));
            mapLJFF.put("cancel_node_name", c745170T4u.LIZ.getNodeTag().toString());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Iterator<T> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            ((C745530T6e) it.next()).LIZ(sourceTag, mapLJFF, this.LJIIIIZZ, this.LIZIZ, new ALambdaS4S0402000_18(this, sourceTag, (Map) mapLJFF, cause, i, i2, 0));
        }
        if (z && !this.LJ.isEmpty()) {
            for (Object obj : this.LJ) {
                Map<String, String> mapLJFF2 = LJFF(obj, "cancel_after_success");
                Iterator<T> it2 = this.LJIIIZ.iterator();
                while (it2.hasNext()) {
                    ((C745530T6e) it2.next()).LIZ(obj, mapLJFF2, this.LJIIIIZZ, this.LIZIZ, new ALambdaS175S0400000_18(obj, mapLJFF2, this, cause, 1));
                }
            }
            this.LJ.clear();
        }
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        Map<String, String> mapLJFF = LJFF(sourceTag, "failed");
        mapLJFF.put("cpu_dur_ms", String.valueOf(i));
        mapLJFF.put("absolute_dur_ms", String.valueOf(i2));
        mapLJFF.put("error_code", String.valueOf(error.getCode()));
        mapLJFF.put("error_msg", C0T74.LIZ(400, error.getT()));
        mapLJFF.put("error_node_name", error.getNodeTag().toString());
        Iterator<T> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            ((C745530T6e) it.next()).LIZ(sourceTag, mapLJFF, this.LJIIIIZZ, this.LIZIZ, new ALambdaS4S0402000_18(this, sourceTag, (Map) mapLJFF, error, i, i2, 1));
        }
        if (!this.LJ.isEmpty()) {
            for (Object obj : this.LJ) {
                Map<String, String> mapLJFF2 = LJFF(obj, "failed_after_success");
                Iterator<T> it2 = this.LJIIIZ.iterator();
                while (it2.hasNext()) {
                    ((C745530T6e) it2.next()).LIZ(obj, mapLJFF2, this.LJIIIIZZ, this.LIZIZ, new ALambdaS175S0400000_18(obj, mapLJFF2, this, error, 2));
                }
            }
            this.LJ.clear();
        }
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        this.LJ.add(sourceTag);
        Map<String, String> mapLJFF = LJFF(sourceTag, "success");
        mapLJFF.put("cpu_dur_ms", String.valueOf(i));
        mapLJFF.put("absolute_dur_ms", String.valueOf(i2));
        mapLJFF.put("is_skip_success", C744960T3z.LIZ(z));
        Iterator<T> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            ((C745530T6e) it.next()).LIZ(sourceTag, mapLJFF, this.LJIIIIZZ, this.LIZIZ, new ALambdaS4S0402000_18(this, sourceTag, mapLJFF, obj, i, i2, 2));
        }
    }
}
