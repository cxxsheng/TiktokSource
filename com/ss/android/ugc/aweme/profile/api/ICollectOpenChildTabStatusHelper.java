package com.ss.android.ugc.aweme.profile.api;

import X.C1920630zyE;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes2.dex */
public interface ICollectOpenChildTabStatusHelper {
    String LIZ(int i);

    String LIZIZ(List<C1920630zyE> list);

    void LIZJ(String str, List list);

    List<C1920630zyE> LIZLLL();

    List<Integer> LJ();

    void LJFF(List<C1920630zyE> list);

    boolean LJI(int i);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class CollectChildTabStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CollectChildTabStatus[] $VALUES;
        public static final CollectChildTabStatus OPEN_TAB;
        public static final CollectChildTabStatus PRIVATE_TAB;
        public static final CollectChildTabStatus UNKNOWN;
        public final int status;

        public static EnumEntries<CollectChildTabStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getStatus() {
            return this.status;
        }

        public static CollectChildTabStatus[] values() {
            return (CollectChildTabStatus[]) $VALUES.clone();
        }

        static {
            CollectChildTabStatus collectChildTabStatus = new CollectChildTabStatus("PRIVATE_TAB", 0, 0);
            PRIVATE_TAB = collectChildTabStatus;
            CollectChildTabStatus collectChildTabStatus2 = new CollectChildTabStatus("OPEN_TAB", 1, 1);
            OPEN_TAB = collectChildTabStatus2;
            CollectChildTabStatus collectChildTabStatus3 = new CollectChildTabStatus("UNKNOWN", 2, -1);
            UNKNOWN = collectChildTabStatus3;
            CollectChildTabStatus[] collectChildTabStatusArr = {collectChildTabStatus, collectChildTabStatus2, collectChildTabStatus3};
            $VALUES = collectChildTabStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(collectChildTabStatusArr);
        }

        public static CollectChildTabStatus valueOf(String str) {
            return (CollectChildTabStatus) Enum.valueOf(CollectChildTabStatus.class, str);
        }

        public CollectChildTabStatus(String str, int i, int i2) {
            this.status = i2;
        }
    }
}
