package com.ss.android.ugc.aweme.feed.quick.uimodule.avoid;

import X.C1790480waJ;
import X.C1790750wak;
import X.C1790920wb1;
import X.InterfaceC1790800wap;
import X.InterfaceC1790950wb4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FeedAvoidM2NStrategy implements InterfaceC1790800wap {
    public int LIZ = -1;
    public int LIZIZ = -1;
    public String LIZJ = "null";
    public final Lazy LIZLLL = FeedDescExternalKt.LIZLLL(AFLambdaS333S0000000_35.get$arr$(155));

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Object obj;
        int iIntValue;
        Intrinsics.checkNotNullParameter(model, "model");
        String strLIZJ = model.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "null";
        }
        this.LIZJ = strLIZJ;
        Map<Object, Object> mapLIZ = model.LIZ();
        Object obj2 = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("max_component_num");
        } else {
            obj = null;
        }
        int iIntValue2 = -1;
        if (obj instanceof Number) {
            iIntValue = ((Number) obj).intValue();
        } else {
            iIntValue = -1;
        }
        this.LIZ = iIntValue;
        Map<Object, Object> mapLIZ2 = model.LIZ();
        if (mapLIZ2 != null) {
            obj2 = mapLIZ2.get("component_avoid_priority_threshold");
        }
        if (obj2 instanceof Number) {
            iIntValue2 = ((Number) obj2).intValue();
        }
        this.LIZIZ = iIntValue2;
    }

    @Override // X.InterfaceC1790800wap
    public final List<C1790750wak> LIZ(List<? extends InterfaceC1790950wb4> mComponents) {
        Object obj;
        int iIntValue;
        Intrinsics.checkNotNullParameter(mComponents, "mComponents");
        if (this.LIZ > 0 && this.LIZIZ > 0 && mComponents.size() > this.LIZ) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (InterfaceC1790950wb4 interfaceC1790950wb4 : mComponents) {
                Map<Object, Object> mapLJIIJ = interfaceC1790950wb4.LJIIJ();
                if (mapLJIIJ != null) {
                    obj = mapLJIIJ.get("priority");
                } else {
                    obj = null;
                }
                if ((obj instanceof Number) && (iIntValue = ((Number) obj).intValue()) > 0) {
                    if (iIntValue >= this.LIZIZ) {
                        arrayList.add(interfaceC1790950wb4);
                    } else {
                        arrayList2.add(new C1790920wb1(interfaceC1790950wb4, iIntValue));
                    }
                }
            }
            int size = this.LIZ - arrayList.size();
            if (!arrayList2.isEmpty() && arrayList2.size() > size) {
                if (size <= 0) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        InterfaceC1790950wb4 interfaceC1790950wb42 = ((C1790920wb1) it.next()).LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("strategy id:");
                        sb.append(this.LIZJ);
                        arrayList3.add(new C1790750wak(2, interfaceC1790950wb42, StringBuilderCache.release(sb)));
                    }
                    return arrayList3;
                }
                int size2 = arrayList2.size() - size;
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, (Comparator) this.LIZLLL.getValue());
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < size2; i++) {
                    InterfaceC1790950wb4 interfaceC1790950wb43 = ((C1790920wb1) listSortedWith.get(i)).LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("strategy id:");
                    sb2.append(this.LIZJ);
                    arrayList4.add(new C1790750wak(2, interfaceC1790950wb43, StringBuilderCache.release(sb2)));
                }
                return arrayList4;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
