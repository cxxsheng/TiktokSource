package com.bytedance.android.shopping.feed.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class AutoExpandType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoExpandType[] $VALUES;
    public static final AutoExpandType DEFAULT;
    public static final AutoExpandType NEW_USER_AUTO_EXPAND;
    public static final AutoExpandType OTHER_USER_AUTO_EXPAND;
    public final int type;

    public static EnumEntries<AutoExpandType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static AutoExpandType[] values() {
        return (AutoExpandType[]) $VALUES.clone();
    }

    static {
        AutoExpandType autoExpandType = new AutoExpandType("DEFAULT", 0, 0);
        DEFAULT = autoExpandType;
        AutoExpandType autoExpandType2 = new AutoExpandType("NEW_USER_AUTO_EXPAND", 1, 1);
        NEW_USER_AUTO_EXPAND = autoExpandType2;
        AutoExpandType autoExpandType3 = new AutoExpandType("OTHER_USER_AUTO_EXPAND", 2, 2);
        OTHER_USER_AUTO_EXPAND = autoExpandType3;
        AutoExpandType[] autoExpandTypeArr = {autoExpandType, autoExpandType2, autoExpandType3};
        $VALUES = autoExpandTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoExpandTypeArr);
    }

    public static AutoExpandType valueOf(String str) {
        return (AutoExpandType) Enum.valueOf(AutoExpandType.class, str);
    }

    public AutoExpandType(String str, int i, int i2) {
        this.type = i2;
    }
}
