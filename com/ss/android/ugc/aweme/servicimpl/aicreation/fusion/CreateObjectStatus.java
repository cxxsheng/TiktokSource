package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class CreateObjectStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CreateObjectStatus[] $VALUES;
    public static final CreateObjectStatus NORMAL;
    public static final CreateObjectStatus ONLY_ALBUM;
    public static final CreateObjectStatus ONLY_PORTRAIT;

    public static EnumEntries<CreateObjectStatus> getEntries() {
        return $ENTRIES;
    }

    public static CreateObjectStatus[] values() {
        return (CreateObjectStatus[]) $VALUES.clone();
    }

    static {
        CreateObjectStatus createObjectStatus = new CreateObjectStatus("ONLY_PORTRAIT", 0);
        ONLY_PORTRAIT = createObjectStatus;
        CreateObjectStatus createObjectStatus2 = new CreateObjectStatus("ONLY_ALBUM", 1);
        ONLY_ALBUM = createObjectStatus2;
        CreateObjectStatus createObjectStatus3 = new CreateObjectStatus("NORMAL", 2);
        NORMAL = createObjectStatus3;
        CreateObjectStatus[] createObjectStatusArr = {createObjectStatus, createObjectStatus2, createObjectStatus3};
        $VALUES = createObjectStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(createObjectStatusArr);
    }

    public static CreateObjectStatus valueOf(String str) {
        return (CreateObjectStatus) Enum.valueOf(CreateObjectStatus.class, str);
    }

    public CreateObjectStatus(String str, int i) {
    }
}
