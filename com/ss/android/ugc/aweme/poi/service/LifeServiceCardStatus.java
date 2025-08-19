package com.ss.android.ugc.aweme.poi.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class LifeServiceCardStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LifeServiceCardStatus[] $VALUES;
    public static final LifeServiceCardStatus DELETE_CARD;
    public static final LifeServiceCardStatus INSERT_CARD;
    public static final LifeServiceCardStatus LOAD_FAIL;
    public static final LifeServiceCardStatus LOAD_SUCCESS;
    public static final LifeServiceCardStatus RECEIVE_CARD;
    public static final LifeServiceCardStatus SHOW_CARD;
    public static final LifeServiceCardStatus START_PRELOAD;
    public static final LifeServiceCardStatus START_PROCESS;
    public static final LifeServiceCardStatus UNKNOWN;
    public final String status;

    public static EnumEntries<LifeServiceCardStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static LifeServiceCardStatus[] values() {
        return (LifeServiceCardStatus[]) $VALUES.clone();
    }

    static {
        LifeServiceCardStatus lifeServiceCardStatus = new LifeServiceCardStatus("UNKNOWN", 0, "unknown");
        UNKNOWN = lifeServiceCardStatus;
        LifeServiceCardStatus lifeServiceCardStatus2 = new LifeServiceCardStatus("RECEIVE_CARD", 1, "receive_card");
        RECEIVE_CARD = lifeServiceCardStatus2;
        LifeServiceCardStatus lifeServiceCardStatus3 = new LifeServiceCardStatus("INSERT_CARD", 2, "insert_card_success");
        INSERT_CARD = lifeServiceCardStatus3;
        LifeServiceCardStatus lifeServiceCardStatus4 = new LifeServiceCardStatus("SHOW_CARD", 3, "show_card");
        SHOW_CARD = lifeServiceCardStatus4;
        LifeServiceCardStatus lifeServiceCardStatus5 = new LifeServiceCardStatus("START_PROCESS", 4, "start_process");
        START_PROCESS = lifeServiceCardStatus5;
        LifeServiceCardStatus lifeServiceCardStatus6 = new LifeServiceCardStatus("START_PRELOAD", 5, "start_preload");
        START_PRELOAD = lifeServiceCardStatus6;
        LifeServiceCardStatus lifeServiceCardStatus7 = new LifeServiceCardStatus("LOAD_SUCCESS", 6, "load_success");
        LOAD_SUCCESS = lifeServiceCardStatus7;
        LifeServiceCardStatus lifeServiceCardStatus8 = new LifeServiceCardStatus("LOAD_FAIL", 7, "load_fail");
        LOAD_FAIL = lifeServiceCardStatus8;
        LifeServiceCardStatus lifeServiceCardStatus9 = new LifeServiceCardStatus("DELETE_CARD", 8, "delete_card");
        DELETE_CARD = lifeServiceCardStatus9;
        LifeServiceCardStatus[] lifeServiceCardStatusArr = {lifeServiceCardStatus, lifeServiceCardStatus2, lifeServiceCardStatus3, lifeServiceCardStatus4, lifeServiceCardStatus5, lifeServiceCardStatus6, lifeServiceCardStatus7, lifeServiceCardStatus8, lifeServiceCardStatus9};
        $VALUES = lifeServiceCardStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lifeServiceCardStatusArr);
    }

    public static LifeServiceCardStatus valueOf(String str) {
        return (LifeServiceCardStatus) Enum.valueOf(LifeServiceCardStatus.class, str);
    }

    public LifeServiceCardStatus(String str, int i, String str2) {
        this.status = str2;
    }
}
