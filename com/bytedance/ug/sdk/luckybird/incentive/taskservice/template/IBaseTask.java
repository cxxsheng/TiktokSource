package com.bytedance.ug.sdk.luckybird.incentive.taskservice.template;

import X.C1137290fam;
import X.InterfaceC1137480fb5;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes19.dex */
public interface IBaseTask {
    void LIZ(String str);

    C1137290fam LIZJ();

    void LIZLLL(C1137290fam c1137290fam);

    void LJ(InterfaceC1137480fb5 interfaceC1137480fb5);

    void LJFF(STATUS status);

    void getPriority();

    STATUS getStatus();

    void release();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class STATUS {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ STATUS[] $VALUES;
        public static final STATUS AWARDED;
        public static final STATUS FINISHED;
        public static final STATUS IDLE;
        public static final STATUS INIT;
        public static final STATUS RUNNING;

        public static EnumEntries<STATUS> getEntries() {
            return $ENTRIES;
        }

        public static STATUS[] values() {
            return (STATUS[]) $VALUES.clone();
        }

        static {
            STATUS status = new STATUS("INIT", 0);
            INIT = status;
            STATUS status2 = new STATUS("IDLE", 1);
            IDLE = status2;
            STATUS status3 = new STATUS("RUNNING", 2);
            RUNNING = status3;
            STATUS status4 = new STATUS("FINISHED", 3);
            FINISHED = status4;
            STATUS status5 = new STATUS("AWARDED", 4);
            AWARDED = status5;
            STATUS[] statusArr = {status, status2, status3, status4, status5};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static STATUS valueOf(String str) {
            return (STATUS) Enum.valueOf(STATUS.class, str);
        }

        public STATUS(String str, int i) {
        }
    }
}
