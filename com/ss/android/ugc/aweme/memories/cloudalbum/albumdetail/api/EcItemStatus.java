package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api;

import X.C528810Kho;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class EcItemStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EcItemStatus[] $VALUES;
    public static final EcItemStatus CANCEL;
    public static final C528810Kho Companion;
    public static final EcItemStatus DONE;
    public static final EcItemStatus FAILED;
    public static final EcItemStatus IDLE;
    public static final EcItemStatus PAUSED;
    public static final EcItemStatus RUNNING;

    @JvmStatic
    public static final EcItemStatus fromInt(int i) {
        Companion.getClass();
        return C528810Kho.LIZ(i);
    }

    public static EnumEntries<EcItemStatus> getEntries() {
        return $ENTRIES;
    }

    public static EcItemStatus[] values() {
        return (EcItemStatus[]) $VALUES.clone();
    }

    static {
        EcItemStatus ecItemStatus = new EcItemStatus("IDLE", 0);
        IDLE = ecItemStatus;
        EcItemStatus ecItemStatus2 = new EcItemStatus("RUNNING", 1);
        RUNNING = ecItemStatus2;
        EcItemStatus ecItemStatus3 = new EcItemStatus("PAUSED", 2);
        PAUSED = ecItemStatus3;
        EcItemStatus ecItemStatus4 = new EcItemStatus("CANCEL", 3);
        CANCEL = ecItemStatus4;
        EcItemStatus ecItemStatus5 = new EcItemStatus("FAILED", 4);
        FAILED = ecItemStatus5;
        EcItemStatus ecItemStatus6 = new EcItemStatus("DONE", 5);
        DONE = ecItemStatus6;
        EcItemStatus[] ecItemStatusArr = {ecItemStatus, ecItemStatus2, ecItemStatus3, ecItemStatus4, ecItemStatus5, ecItemStatus6};
        $VALUES = ecItemStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ecItemStatusArr);
        Companion = new C528810Kho();
    }

    public static EcItemStatus valueOf(String str) {
        return (EcItemStatus) Enum.valueOf(EcItemStatus.class, str);
    }

    public EcItemStatus(String str, int i) {
    }
}
