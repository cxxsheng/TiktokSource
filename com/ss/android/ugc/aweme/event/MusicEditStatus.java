package com.ss.android.ugc.aweme.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MusicEditStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicEditStatus[] $VALUES;
    public static final MusicEditStatus CAN_EDIT;
    public static final MusicEditStatus DEFAULT;
    public static final MusicEditStatus EDITING;
    public static final MusicEditStatus EDIT_SUCCESS;
    public static final MusicEditStatus REFRESH;
    public final String desc;
    public final int value;

    public static EnumEntries<MusicEditStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getValue() {
        return this.value;
    }

    public static MusicEditStatus[] values() {
        return (MusicEditStatus[]) $VALUES.clone();
    }

    static {
        MusicEditStatus musicEditStatus = new MusicEditStatus("REFRESH", 0, -1, "-1: not sure current status, refresh views by latest aweme");
        REFRESH = musicEditStatus;
        MusicEditStatus musicEditStatus2 = new MusicEditStatus("DEFAULT", 1, 0, "0: no need edit，default value");
        DEFAULT = musicEditStatus2;
        MusicEditStatus musicEditStatus3 = new MusicEditStatus("CAN_EDIT", 2, 1, "1: can edit");
        CAN_EDIT = musicEditStatus3;
        MusicEditStatus musicEditStatus4 = new MusicEditStatus("EDITING", 3, 2, "2: editing");
        EDITING = musicEditStatus4;
        MusicEditStatus musicEditStatus5 = new MusicEditStatus("EDIT_SUCCESS", 4, 3, "3: edit success");
        EDIT_SUCCESS = musicEditStatus5;
        MusicEditStatus[] musicEditStatusArr = {musicEditStatus, musicEditStatus2, musicEditStatus3, musicEditStatus4, musicEditStatus5};
        $VALUES = musicEditStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicEditStatusArr);
    }

    public static MusicEditStatus valueOf(String str) {
        return (MusicEditStatus) Enum.valueOf(MusicEditStatus.class, str);
    }

    public MusicEditStatus(String str, int i, int i2, String str2) {
        this.value = i2;
        this.desc = str2;
    }
}
