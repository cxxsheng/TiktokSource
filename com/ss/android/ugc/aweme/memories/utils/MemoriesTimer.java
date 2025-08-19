package com.ss.android.ugc.aweme.memories.utils;

import X.C1386710m54;
import X.C1388370m7k;
import X.InterfaceC1386740m57;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MementoExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesTimer {
    public static final Map<String, C1386710m54> LIZ = new LinkedHashMap();
    public static final Map<String, C1386710m54> LIZIZ = new LinkedHashMap();
    public static C1388370m7k LIZJ;
    public static boolean LIZLLL;

    public static void LIZIZ() {
        C1388370m7k c1388370m7k = new C1388370m7k(true);
        LIZJ = c1388370m7k;
        c1388370m7k.LIZ((MemoriesTimer$init$1) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesTimer$init$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (MemoriesTimer.LIZLLL) {
                    List<Aweme> list = MemoriesDataCenter.LIZ;
                    List<Memento> list2 = MemoriesDataCenter.LIZIZ;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((ArrayList) list2).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Memento memento = (Memento) next;
                        if (MementoExtKt.isLocal(memento) && !MementoExtKt.checkExist(memento)) {
                            arrayList.add(next);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Memento memento2 = (Memento) it2.next();
                            Aweme playerAweme = memento2.getPlayerAweme();
                            if (playerAweme != null) {
                                ((ArrayList) MemoriesDataCenter.LIZ).remove(playerAweme);
                                Iterator<InterfaceC1386740m57> it3 = MemoriesDataCenter.LJI.iterator();
                                while (it3.hasNext()) {
                                    InterfaceC1386740m57 next2 = it3.next();
                                    next2.LLLLIIIILLL(playerAweme.getAid());
                                    next2.LJJJJJL(memento2);
                                }
                            }
                        }
                        ((ArrayList) MemoriesDataCenter.LIZIZ).removeAll(arrayList);
                        Iterator<InterfaceC1386740m57> it4 = MemoriesDataCenter.LJI.iterator();
                        while (it4.hasNext()) {
                            it4.next().LLFII();
                        }
                    }
                    MemoriesTimer.LIZLLL = false;
                }
                Iterator it5 = ((LinkedHashMap) MemoriesTimer.LIZ).entrySet().iterator();
                while (it5.hasNext()) {
                    ((C1386710m54) ((Map.Entry) it5.next()).getValue()).LIZJ();
                }
                return Unit.INSTANCE;
            }
        }, (MemoriesTimer$init$2) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesTimer$init$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                MemoriesTimer.LIZLLL = true;
                Iterator it = ((LinkedHashMap) MemoriesTimer.LIZ).entrySet().iterator();
                while (it.hasNext()) {
                    ((C1386710m54) ((Map.Entry) it.next()).getValue()).LIZIZ();
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static C1386710m54 LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, C1386710m54> map = LIZ;
        C1386710m54 c1386710m54 = (C1386710m54) ((LinkedHashMap) map).get(id);
        if (c1386710m54 == null) {
            c1386710m54 = new C1386710m54(id, true);
        }
        map.put(id, c1386710m54);
        return c1386710m54;
    }
}
