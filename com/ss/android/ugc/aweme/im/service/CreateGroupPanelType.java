package com.ss.android.ugc.aweme.im.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CreateGroupPanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CreateGroupPanelType[] $VALUES;
    public static final CreateGroupPanelType GROUP_NAME;
    public final int value = 0;

    public static EnumEntries<CreateGroupPanelType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CreateGroupPanelType[] values() {
        return (CreateGroupPanelType[]) $VALUES.clone();
    }

    static {
        CreateGroupPanelType createGroupPanelType = new CreateGroupPanelType();
        GROUP_NAME = createGroupPanelType;
        CreateGroupPanelType[] createGroupPanelTypeArr = {createGroupPanelType};
        $VALUES = createGroupPanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(createGroupPanelTypeArr);
    }

    public static CreateGroupPanelType valueOf(String str) {
        return (CreateGroupPanelType) Enum.valueOf(CreateGroupPanelType.class, str);
    }
}
