package com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class EcState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EcState[] $VALUES;
    public static final EcState IDLE = new EcState("IDLE", 0);
    public static final EcState RUNNING = new EcState("RUNNING", 1);
    public static final EcState PAUSED = new EcState("PAUSED", 2);
    public static final EcState FAILED = new EcState("FAILED", 3);

    public static final /* synthetic */ EcState[] $values() {
        return new EcState[]{IDLE, RUNNING, PAUSED, FAILED};
    }

    public static EnumEntries<EcState> getEntries() {
        return $ENTRIES;
    }

    public static EcState[] values() {
        return (EcState[]) $VALUES.clone();
    }

    static {
        EcState[] ecStateArr$values = $values();
        $VALUES = ecStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(ecStateArr$values);
    }

    public static EcState valueOf(String str) {
        return (EcState) Enum.valueOf(EcState.class, str);
    }

    public EcState(String str, int i) {
    }
}
