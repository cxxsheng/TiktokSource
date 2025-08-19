package com.ss.android.ugc.aweme.im.group.api.model.common;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class GroupUserCapability {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GroupUserCapability[] $VALUES;
    public static final GroupUserCapability SHARE_PANEL_WITH_MY_GROUP;
    public final String expectedValue;
    public final String key;

    public GroupUserCapability() {
        throw null;
    }

    public static EnumEntries<GroupUserCapability> getEntries() {
        return $ENTRIES;
    }

    public final String getExpectedValue() {
        return this.expectedValue;
    }

    public final String getKey() {
        return this.key;
    }

    public static GroupUserCapability[] values() {
        return (GroupUserCapability[]) $VALUES.clone();
    }

    static {
        GroupUserCapability groupUserCapability = new GroupUserCapability("SHARE_PANEL_WITH_MY_GROUP", 0, "share_panel_with_my_group", null, 2, null);
        SHARE_PANEL_WITH_MY_GROUP = groupUserCapability;
        GroupUserCapability[] groupUserCapabilityArr = {groupUserCapability};
        $VALUES = groupUserCapabilityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(groupUserCapabilityArr);
    }

    public static GroupUserCapability valueOf(String str) {
        return (GroupUserCapability) Enum.valueOf(GroupUserCapability.class, str);
    }

    public GroupUserCapability(String str, int i, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        str3 = (i2 & 2) != 0 ? ProfileManager.VERSION : str3;
        this.key = str2;
        this.expectedValue = str3;
    }
}
