package com.ss.android.ugc.aweme.im.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CreateGroupChatStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CreateGroupChatStatus[] $VALUES;
    public final int value;
    public static final CreateGroupChatStatus SUCCESS = new CreateGroupChatStatus("SUCCESS", 0, 0);
    public static final CreateGroupChatStatus FAILED = new CreateGroupChatStatus("FAILED", 1, 1);
    public static final CreateGroupChatStatus CANCEL = new CreateGroupChatStatus("CANCEL", 2, 2);

    public static final /* synthetic */ CreateGroupChatStatus[] $values() {
        return new CreateGroupChatStatus[]{SUCCESS, FAILED, CANCEL};
    }

    public static EnumEntries<CreateGroupChatStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CreateGroupChatStatus[] values() {
        return (CreateGroupChatStatus[]) $VALUES.clone();
    }

    static {
        CreateGroupChatStatus[] createGroupChatStatusArr$values = $values();
        $VALUES = createGroupChatStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(createGroupChatStatusArr$values);
    }

    public static CreateGroupChatStatus valueOf(String str) {
        return (CreateGroupChatStatus) Enum.valueOf(CreateGroupChatStatus.class, str);
    }

    public CreateGroupChatStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
