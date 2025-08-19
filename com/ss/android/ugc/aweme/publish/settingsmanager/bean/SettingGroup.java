package com.ss.android.ugc.aweme.publish.settingsmanager.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SettingGroup {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SettingGroup[] $VALUES;
    public static final SettingGroup AREA_1;
    public static final SettingGroup AREA_2;
    public static final SettingGroup DEFAULT;
    public final int priority;

    public static EnumEntries<SettingGroup> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static SettingGroup[] values() {
        return (SettingGroup[]) $VALUES.clone();
    }

    static {
        SettingGroup settingGroup = new SettingGroup("AREA_1", 0, 0);
        AREA_1 = settingGroup;
        SettingGroup settingGroup2 = new SettingGroup("AREA_2", 1, 1);
        AREA_2 = settingGroup2;
        SettingGroup settingGroup3 = new SettingGroup("DEFAULT", 2, 2);
        DEFAULT = settingGroup3;
        SettingGroup[] settingGroupArr = {settingGroup, settingGroup2, settingGroup3};
        $VALUES = settingGroupArr;
        $ENTRIES = EnumEntriesKt.enumEntries(settingGroupArr);
    }

    public static SettingGroup valueOf(String str) {
        return (SettingGroup) Enum.valueOf(SettingGroup.class, str);
    }

    public SettingGroup(String str, int i, int i2) {
        this.priority = i2;
    }
}
