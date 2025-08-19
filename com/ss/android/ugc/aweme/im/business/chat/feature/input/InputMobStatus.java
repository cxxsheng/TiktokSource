package com.ss.android.ugc.aweme.im.business.chat.feature.input;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InputMobStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InputMobStatus[] $VALUES;
    public static final InputMobStatus END;
    public static final InputMobStatus IDLE;
    public static final InputMobStatus START;

    public static EnumEntries<InputMobStatus> getEntries() {
        return $ENTRIES;
    }

    public static InputMobStatus[] values() {
        return (InputMobStatus[]) $VALUES.clone();
    }

    static {
        InputMobStatus inputMobStatus = new InputMobStatus("START", 0);
        START = inputMobStatus;
        InputMobStatus inputMobStatus2 = new InputMobStatus("END", 1);
        END = inputMobStatus2;
        InputMobStatus inputMobStatus3 = new InputMobStatus("IDLE", 2);
        IDLE = inputMobStatus3;
        InputMobStatus[] inputMobStatusArr = {inputMobStatus, inputMobStatus2, inputMobStatus3};
        $VALUES = inputMobStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inputMobStatusArr);
    }

    public static InputMobStatus valueOf(String str) {
        return (InputMobStatus) Enum.valueOf(InputMobStatus.class, str);
    }

    public InputMobStatus(String str, int i) {
    }
}
