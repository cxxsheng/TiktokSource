package com.ss.android.ugc.aweme.awemeservice.api;

import X.C1EIE;
import X.InterfaceC1121400fB9;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes46.dex */
public interface IAwemeCollectEventDispatcher {
    Function0<Unit> LIZ(InterfaceC1121400fB9 interfaceC1121400fB9, LifecycleOwner lifecycleOwner);

    Function0<Unit> LIZIZ(String str, C1EIE c1eie, LifecycleOwner lifecycleOwner);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes22.dex */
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
