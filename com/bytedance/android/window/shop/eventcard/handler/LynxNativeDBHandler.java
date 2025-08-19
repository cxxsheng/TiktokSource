package com.bytedance.android.window.shop.eventcard.handler;

import X.C1034650cvE;
import X.C1785960wT1;
import X.C1785990wT4;
import X.C1786000wT5;
import X.C614570Nwq;
import X.InterfaceC1785980wT3;
import X.InterfaceC610270Npu;
import com.bytedance.android.ec.window.base.db.WindowDatabase;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes30.dex */
public final class LynxNativeDBHandler implements InterfaceC610270Npu {
    public static final LynxNativeDBHandler LIZ = new LynxNativeDBHandler();
    public static final Map<String, Object> LIZIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("success", Boolean.FALSE));
    public static final Map<String, Object> LIZJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("success", Boolean.TRUE));

    @Override // X.InterfaceC610270Npu
    public final void release() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LynxDBOperation {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LynxDBOperation[] $VALUES;
        public static final C1785990wT4 Companion;
        public static final LynxDBOperation INSERT;
        public static final LynxDBOperation QUERY;
        public static final LynxDBOperation REMOVE;
        public static final LynxDBOperation UPDATE;
        public static final Map<String, LynxDBOperation> mapping;
        public final String operation;

        public static EnumEntries<LynxDBOperation> getEntries() {
            return $ENTRIES;
        }

        public final String getOperation() {
            return this.operation;
        }

        public static LynxDBOperation[] values() {
            return (LynxDBOperation[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [X.0wT4] */
        static {
            LynxDBOperation lynxDBOperation = new LynxDBOperation("INSERT", 0, "insert");
            INSERT = lynxDBOperation;
            LynxDBOperation lynxDBOperation2 = new LynxDBOperation("REMOVE", 1, "remove");
            REMOVE = lynxDBOperation2;
            LynxDBOperation lynxDBOperation3 = new LynxDBOperation("UPDATE", 2, "update");
            UPDATE = lynxDBOperation3;
            LynxDBOperation lynxDBOperation4 = new LynxDBOperation("QUERY", 3, "query");
            QUERY = lynxDBOperation4;
            LynxDBOperation[] lynxDBOperationArr = {lynxDBOperation, lynxDBOperation2, lynxDBOperation3, lynxDBOperation4};
            $VALUES = lynxDBOperationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lynxDBOperationArr);
            Companion = new Object() { // from class: X.0wT4
            };
            LynxDBOperation[] lynxDBOperationArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(lynxDBOperationArrValues.length), 16));
            for (LynxDBOperation lynxDBOperation5 : lynxDBOperationArrValues) {
                linkedHashMap.put(lynxDBOperation5.operation, lynxDBOperation5);
            }
            mapping = linkedHashMap;
        }

        public static LynxDBOperation valueOf(String str) {
            return (LynxDBOperation) Enum.valueOf(LynxDBOperation.class, str);
        }

        public LynxDBOperation(String str, int i, String str2) {
            this.operation = str2;
        }
    }

    public static Map LIZIZ(Map map) {
        Map map2;
        Object obj = map.get("entity");
        if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
            if (!map2.isEmpty()) {
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    if (!(((Map.Entry) it.next()).getKey() instanceof String)) {
                        return MapsKt__MapsKt.emptyMap();
                    }
                }
                return map2;
            }
            return map2;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC610270Npu
    public final Map<String, Object> LIZ(int i, Map<String, ? extends Object> params) {
        LynxDBOperation lynxDBOperation;
        InterfaceC1785980wT3 interfaceC1785980wT3LJI;
        InterfaceC1785980wT3 interfaceC1785980wT3LJI2;
        InterfaceC1785980wT3 interfaceC1785980wT3LJI3;
        InterfaceC1785980wT3 interfaceC1785980wT3LJI4;
        C1785960wT1 c1785960wT1LIZLLL;
        Intrinsics.checkNotNullParameter(params, "params");
        C1785990wT4 c1785990wT4 = LynxDBOperation.Companion;
        Object obj = params.get("operation");
        if (!(obj instanceof String)) {
            obj = null;
        }
        c1785990wT4.getClass();
        if (obj != null && (lynxDBOperation = LynxDBOperation.mapping.get(obj)) != null) {
            int i2 = C1786000wT5.LIZ[lynxDBOperation.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            Map map = LIZIZ(params);
                            Set<String> set = C1785960wT1.LJIIIIZZ;
                            Intrinsics.checkNotNullParameter(map, "map");
                            if (!C1034650cvE.LIZ(map, C1785960wT1.LJIIJJI)) {
                                return LIZIZ;
                            }
                            C1785960wT1 c1785960wT1LIZIZ = C1034650cvE.LIZIZ(map);
                            WindowDatabase windowDatabaseLIZ = C614570Nwq.LIZ.LIZ();
                            if (windowDatabaseLIZ != null && (interfaceC1785980wT3LJI4 = windowDatabaseLIZ.LJI()) != null && (c1785960wT1LIZLLL = interfaceC1785980wT3LJI4.LIZLLL(c1785960wT1LIZIZ.LIZ, c1785960wT1LIZIZ.LIZIZ, c1785960wT1LIZIZ.LIZJ)) != null) {
                                return MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", c1785960wT1LIZLLL.LIZ), TuplesKt.to("scene_id", c1785960wT1LIZLLL.LIZIZ), TuplesKt.to("business", c1785960wT1LIZLLL.LIZJ), TuplesKt.to("count", Integer.valueOf(c1785960wT1LIZLLL.LIZLLL)), TuplesKt.to("timestamp", Long.valueOf(c1785960wT1LIZLLL.LJ)), TuplesKt.to("data", c1785960wT1LIZLLL.LJFF), TuplesKt.to("reserved_string", c1785960wT1LIZLLL.LJI), TuplesKt.to("reserved_long", Long.valueOf(c1785960wT1LIZLLL.LJII)));
                            }
                            return LIZIZ;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    Map map2 = LIZIZ(params);
                    Set<String> set2 = C1785960wT1.LJIIIIZZ;
                    Intrinsics.checkNotNullParameter(map2, "map");
                    if (!C1034650cvE.LIZ(map2, C1785960wT1.LJIIJ)) {
                        return LIZIZ;
                    }
                    C1785960wT1 c1785960wT1LIZIZ2 = C1034650cvE.LIZIZ(map2);
                    WindowDatabase windowDatabaseLIZ2 = C614570Nwq.LIZ.LIZ();
                    if (windowDatabaseLIZ2 != null && (interfaceC1785980wT3LJI3 = windowDatabaseLIZ2.LJI()) != null) {
                        interfaceC1785980wT3LJI3.LIZ(c1785960wT1LIZIZ2);
                    }
                    return LIZJ;
                }
                Map map3 = LIZIZ(params);
                Set<String> set3 = C1785960wT1.LJIIIIZZ;
                Intrinsics.checkNotNullParameter(map3, "map");
                if (!C1034650cvE.LIZ(map3, C1785960wT1.LJIIIZ)) {
                    return LIZIZ;
                }
                C1785960wT1 c1785960wT1LIZIZ3 = C1034650cvE.LIZIZ(map3);
                WindowDatabase windowDatabaseLIZ3 = C614570Nwq.LIZ.LIZ();
                if (windowDatabaseLIZ3 != null && (interfaceC1785980wT3LJI2 = windowDatabaseLIZ3.LJI()) != null) {
                    interfaceC1785980wT3LJI2.LIZJ(c1785960wT1LIZIZ3);
                }
                return LIZJ;
            }
            Map map4 = LIZIZ(params);
            Set<String> set4 = C1785960wT1.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(map4, "map");
            if (!C1034650cvE.LIZ(map4, C1785960wT1.LJIIIIZZ)) {
                return LIZIZ;
            }
            C1785960wT1 c1785960wT1LIZIZ4 = C1034650cvE.LIZIZ(map4);
            WindowDatabase windowDatabaseLIZ4 = C614570Nwq.LIZ.LIZ();
            if (windowDatabaseLIZ4 != null && (interfaceC1785980wT3LJI = windowDatabaseLIZ4.LJI()) != null) {
                interfaceC1785980wT3LJI.LIZIZ(c1785960wT1LIZIZ4);
            }
            return MapsKt__MapsKt.emptyMap();
        }
        return MapsKt__MapsKt.emptyMap();
    }
}
