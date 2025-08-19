package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ReadSendStateKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReadSendStateKey[] $VALUES;
    public static final ReadSendStateKey ALL_READ;
    public static final ReadSendStateKey IDLE;
    public static final ReadSendStateKey PART_READ;
    public static final ReadSendStateKey PENDING;
    public static final ReadSendStateKey SENDING;
    public static final ReadSendStateKey SEND_FAIL;
    public static final ReadSendStateKey SEND_SUCCESS;

    public static EnumEntries<ReadSendStateKey> getEntries() {
        return $ENTRIES;
    }

    public static ReadSendStateKey[] values() {
        return (ReadSendStateKey[]) $VALUES.clone();
    }

    static {
        ReadSendStateKey readSendStateKey = new ReadSendStateKey("IDLE", 0);
        IDLE = readSendStateKey;
        ReadSendStateKey readSendStateKey2 = new ReadSendStateKey("PENDING", 1);
        PENDING = readSendStateKey2;
        ReadSendStateKey readSendStateKey3 = new ReadSendStateKey("SENDING", 2);
        SENDING = readSendStateKey3;
        ReadSendStateKey readSendStateKey4 = new ReadSendStateKey("SEND_FAIL", 3);
        SEND_FAIL = readSendStateKey4;
        ReadSendStateKey readSendStateKey5 = new ReadSendStateKey("SEND_SUCCESS", 4);
        SEND_SUCCESS = readSendStateKey5;
        ReadSendStateKey readSendStateKey6 = new ReadSendStateKey("PART_READ", 5);
        PART_READ = readSendStateKey6;
        ReadSendStateKey readSendStateKey7 = new ReadSendStateKey("ALL_READ", 6);
        ALL_READ = readSendStateKey7;
        ReadSendStateKey[] readSendStateKeyArr = {readSendStateKey, readSendStateKey2, readSendStateKey3, readSendStateKey4, readSendStateKey5, readSendStateKey6, readSendStateKey7};
        $VALUES = readSendStateKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(readSendStateKeyArr);
    }

    public static ReadSendStateKey valueOf(String str) {
        return (ReadSendStateKey) Enum.valueOf(ReadSendStateKey.class, str);
    }

    public ReadSendStateKey(String str, int i) {
    }
}
