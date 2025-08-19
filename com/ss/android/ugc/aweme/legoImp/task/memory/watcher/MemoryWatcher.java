package com.ss.android.ugc.aweme.legoImp.task.memory.watcher;

import X.C1261340ior;
import X.C1282220jMX;
import X.C13BA;
import X.C20166513oi;
import X.InterfaceC1261290iom;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.MemoryWatcher;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.MemoryWatcherAB;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MemoryWatcher {
    public static final LinkedList<Double> LIZ = new LinkedList<>();
    public static final LinkedList<Double> LIZIZ = new LinkedList<>();
    public static LoadLevel LIZJ;
    public static LoadLevel LIZLLL;
    public static LoadLevel LJ;
    public static LoadLevel LJFF;
    public static C13BA LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LoadLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadLevel[] $VALUES;
        public static final LoadLevel EXTREME;
        public static final LoadLevel HIGH;
        public static final LoadLevel LOW;
        public static final LoadLevel MEDIUM;
        public static final LoadLevel UNKNOWN;

        public static EnumEntries<LoadLevel> getEntries() {
            return $ENTRIES;
        }

        public static LoadLevel[] values() {
            return (LoadLevel[]) $VALUES.clone();
        }

        static {
            LoadLevel loadLevel = new LoadLevel("UNKNOWN", 0);
            UNKNOWN = loadLevel;
            LoadLevel loadLevel2 = new LoadLevel("LOW", 1);
            LOW = loadLevel2;
            LoadLevel loadLevel3 = new LoadLevel("MEDIUM", 2);
            MEDIUM = loadLevel3;
            LoadLevel loadLevel4 = new LoadLevel("HIGH", 3);
            HIGH = loadLevel4;
            LoadLevel loadLevel5 = new LoadLevel("EXTREME", 4);
            EXTREME = loadLevel5;
            LoadLevel[] loadLevelArr = {loadLevel, loadLevel2, loadLevel3, loadLevel4, loadLevel5};
            $VALUES = loadLevelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadLevelArr);
        }

        public static LoadLevel valueOf(String str) {
            return (LoadLevel) Enum.valueOf(LoadLevel.class, str);
        }

        public LoadLevel(String str, int i) {
        }
    }

    static {
        LoadLevel loadLevel = LoadLevel.UNKNOWN;
        LIZJ = loadLevel;
        LIZLLL = loadLevel;
        LJ = loadLevel;
        LJFF = loadLevel;
        C1261340ior.LJIIJ.LJ(C1282220jMX.LJ, new InterfaceC1261290iom() { // from class: X.13oh
            @Override // X.InterfaceC1261290iom
            public final void onEventTriggered(C1261580ipF event) {
                C1262340iqT c1262340iqT;
                MemoryWatcher.LoadLevel loadLevelLIZ;
                MemoryWatcher.LoadLevel loadLevel2;
                Intrinsics.checkNotNullParameter(event, "event");
                Object objLIZIZ = event.LIZIZ();
                if ((objLIZIZ instanceof C1262340iqT) && (c1262340iqT = (C1262340iqT) objLIZIZ) != null) {
                    LinkedList<Double> linkedList = MemoryWatcher.LIZ;
                    double d = (c1262340iqT.LIZIZ - c1262340iqT.LIZJ) / c1262340iqT.LIZLLL;
                    Lazy lazy = MemoryWatcherAB.LIZIZ;
                    C20166513oi c20166513oiLIZ = ((C20166613oj) lazy.getValue()).LIZ();
                    if (c20166513oiLIZ != null && c20166513oiLIZ.LJI() && (loadLevelLIZ = MemoryWatcher.LIZ(MemoryWatcher.LIZ, d, c20166513oiLIZ)) != (loadLevel2 = MemoryWatcher.LIZJ)) {
                        MemoryWatcher.LJ = loadLevel2;
                        MemoryWatcher.LIZJ = loadLevelLIZ;
                        C13BA c13ba = MemoryWatcher.LJI;
                        if (c13ba != null) {
                            c13ba.LIZ(loadLevelLIZ);
                        }
                    }
                    double d2 = c1262340iqT.LJFF - c1262340iqT.LJI;
                    C20166513oi c20166513oiLIZIZ = ((C20166613oj) lazy.getValue()).LIZIZ();
                    if (c20166513oiLIZIZ != null && c20166513oiLIZIZ.LJI()) {
                        double d3 = 1024;
                        MemoryWatcher.LoadLevel loadLevelLIZ2 = MemoryWatcher.LIZ(MemoryWatcher.LIZIZ, (d2 / d3) / d3, c20166513oiLIZIZ);
                        MemoryWatcher.LoadLevel loadLevel3 = MemoryWatcher.LIZLLL;
                        if (loadLevelLIZ2 != loadLevel3) {
                            MemoryWatcher.LJFF = loadLevel3;
                            MemoryWatcher.LIZLLL = loadLevelLIZ2;
                            C13BA c13ba2 = MemoryWatcher.LJI;
                            if (c13ba2 != null) {
                                c13ba2.LIZIZ(loadLevelLIZ2);
                            }
                        }
                    }
                }
            }
        });
    }

    public static LoadLevel LIZ(LinkedList linkedList, double d, C20166513oi c20166513oi) {
        if (linkedList.size() >= c20166513oi.LJFF()) {
            linkedList.pollFirst();
        }
        linkedList.offerLast(Double.valueOf(d));
        double dDoubleValue = ((Number) CollectionsKt___CollectionsKt.first((List) linkedList)).doubleValue();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            dDoubleValue = (c20166513oi.LIZ() * ((Number) it.next()).doubleValue()) + ((1 - c20166513oi.LIZ()) * dDoubleValue);
        }
        double dLIZIZ = (dDoubleValue * c20166513oi.LIZIZ()) + ((1 - c20166513oi.LIZIZ()) * d);
        if (dLIZIZ < c20166513oi.LIZLLL()) {
            return LoadLevel.LOW;
        }
        if (dLIZIZ < c20166513oi.LJ()) {
            return LoadLevel.MEDIUM;
        }
        if (dLIZIZ < c20166513oi.LIZJ()) {
            return LoadLevel.HIGH;
        }
        return LoadLevel.EXTREME;
    }
}
