package com.bytedance.android.window.shop.eventcard.handler;

import X.C410210Fw0;
import X.C613790Nva;
import X.C613800Nvb;
import X.InterfaceC610270Npu;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class LynxPreferenceHandler implements InterfaceC610270Npu {
    public static final LynxPreferenceHandler LIZ = new LynxPreferenceHandler();

    @Override // X.InterfaceC610270Npu
    public final void release() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LynxPreferenceOperation {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LynxPreferenceOperation[] $VALUES;
        public static final C613800Nvb Companion;
        public static final LynxPreferenceOperation GET;
        public static final LynxPreferenceOperation REMOVE;
        public static final LynxPreferenceOperation SET;
        public static final Map<String, LynxPreferenceOperation> mapping;
        public final String operation;

        public static EnumEntries<LynxPreferenceOperation> getEntries() {
            return $ENTRIES;
        }

        public final String getOperation() {
            return this.operation;
        }

        public static LynxPreferenceOperation[] values() {
            return (LynxPreferenceOperation[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [X.0Nvb] */
        static {
            LynxPreferenceOperation lynxPreferenceOperation = new LynxPreferenceOperation("GET", 0, FetchV3Method.METHOD_GET);
            GET = lynxPreferenceOperation;
            LynxPreferenceOperation lynxPreferenceOperation2 = new LynxPreferenceOperation("SET", 1, "set");
            SET = lynxPreferenceOperation2;
            LynxPreferenceOperation lynxPreferenceOperation3 = new LynxPreferenceOperation("REMOVE", 2, "remove");
            REMOVE = lynxPreferenceOperation3;
            LynxPreferenceOperation[] lynxPreferenceOperationArr = {lynxPreferenceOperation, lynxPreferenceOperation2, lynxPreferenceOperation3};
            $VALUES = lynxPreferenceOperationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lynxPreferenceOperationArr);
            Companion = new Object() { // from class: X.0Nvb
            };
            LynxPreferenceOperation[] lynxPreferenceOperationArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(lynxPreferenceOperationArrValues.length), 16));
            for (LynxPreferenceOperation lynxPreferenceOperation4 : lynxPreferenceOperationArrValues) {
                linkedHashMap.put(lynxPreferenceOperation4.operation, lynxPreferenceOperation4);
            }
            mapping = linkedHashMap;
        }

        public static LynxPreferenceOperation valueOf(String str) {
            return (LynxPreferenceOperation) Enum.valueOf(LynxPreferenceOperation.class, str);
        }

        public LynxPreferenceOperation(String str, int i, String str2) {
            this.operation = str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC610270Npu
    public final Map<String, Object> LIZ(int i, Map<String, ? extends Object> params) {
        LynxPreferenceOperation lynxPreferenceOperation;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("preference_key");
        if ((obj instanceof String) && obj != null) {
            C613800Nvb c613800Nvb = LynxPreferenceOperation.Companion;
            Object obj2 = params.get("preference_action");
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            c613800Nvb.getClass();
            if (obj2 != null && (lynxPreferenceOperation = LynxPreferenceOperation.mapping.get(obj2)) != null) {
                int i2 = C613790Nva.LIZ[lynxPreferenceOperation.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(obj, C410210Fw0.LIZ.remove(obj)));
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    Object obj3 = params.get("preference_value");
                    if (obj3 == null) {
                        return MapsKt__MapsKt.emptyMap();
                    }
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(obj, C410210Fw0.LIZ.put(obj, obj3)));
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(obj, C410210Fw0.LIZ.get(obj)));
            }
            return MapsKt__MapsKt.emptyMap();
        }
        return MapsKt__MapsKt.emptyMap();
    }
}
