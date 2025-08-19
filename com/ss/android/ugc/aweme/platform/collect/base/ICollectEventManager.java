package com.ss.android.ugc.aweme.platform.collect.base;

import X.C1341200ktf;
import X.InterfaceC1340790kt0;
import X.InterfaceC1341310ktq;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public interface ICollectEventManager<T extends InterfaceC1340790kt0> {
    Function0<Unit> LIZ(String str, InterfaceC1341310ktq<T> interfaceC1341310ktq, LifecycleOwner lifecycleOwner);

    void LIZIZ(T t2, CollectEventReason collectEventReason, String str);

    Function0 LIZJ(String str, C1341200ktf c1341200ktf, LifecycleOwner lifecycleOwner);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CollectEventReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CollectEventReason[] $VALUES;
        public static final CollectEventReason COLLECT;
        public static final CollectEventReason COLLECT_FAIL;
        public static final CollectEventReason COLLECT_SUCCESS;
        public static final CollectEventReason UN_COLLECT;
        public static final CollectEventReason UN_COLLECT_FAIL;
        public static final CollectEventReason UN_COLLECT_SUCCESS;

        public static EnumEntries<CollectEventReason> getEntries() {
            return $ENTRIES;
        }

        public static CollectEventReason[] values() {
            return (CollectEventReason[]) $VALUES.clone();
        }

        static {
            CollectEventReason collectEventReason = new CollectEventReason("COLLECT", 0);
            COLLECT = collectEventReason;
            CollectEventReason collectEventReason2 = new CollectEventReason("UN_COLLECT", 1);
            UN_COLLECT = collectEventReason2;
            CollectEventReason collectEventReason3 = new CollectEventReason("COLLECT_SUCCESS", 2);
            COLLECT_SUCCESS = collectEventReason3;
            CollectEventReason collectEventReason4 = new CollectEventReason("UN_COLLECT_SUCCESS", 3);
            UN_COLLECT_SUCCESS = collectEventReason4;
            CollectEventReason collectEventReason5 = new CollectEventReason("COLLECT_FAIL", 4);
            COLLECT_FAIL = collectEventReason5;
            CollectEventReason collectEventReason6 = new CollectEventReason("UN_COLLECT_FAIL", 5);
            UN_COLLECT_FAIL = collectEventReason6;
            CollectEventReason[] collectEventReasonArr = {collectEventReason, collectEventReason2, collectEventReason3, collectEventReason4, collectEventReason5, collectEventReason6};
            $VALUES = collectEventReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(collectEventReasonArr);
        }

        public static CollectEventReason valueOf(String str) {
            return (CollectEventReason) Enum.valueOf(CollectEventReason.class, str);
        }

        public CollectEventReason(String str, int i) {
        }
    }
}
