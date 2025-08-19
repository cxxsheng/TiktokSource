package com.bytedance.ies.ugc.aweme.category.utils.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PropertyInitMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PropertyInitMode[] $VALUES;
    public static final PropertyInitMode APPEND;
    public static final PropertyInitMode MUST;
    public static final PropertyInitMode NOT;

    public static EnumEntries<PropertyInitMode> getEntries() {
        return $ENTRIES;
    }

    public static PropertyInitMode[] values() {
        return (PropertyInitMode[]) $VALUES.clone();
    }

    static {
        PropertyInitMode propertyInitMode = new PropertyInitMode("NOT", 0);
        NOT = propertyInitMode;
        PropertyInitMode propertyInitMode2 = new PropertyInitMode("MUST", 1);
        MUST = propertyInitMode2;
        PropertyInitMode propertyInitMode3 = new PropertyInitMode("APPEND", 2);
        APPEND = propertyInitMode3;
        PropertyInitMode[] propertyInitModeArr = {propertyInitMode, propertyInitMode2, propertyInitMode3};
        $VALUES = propertyInitModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(propertyInitModeArr);
    }

    public static PropertyInitMode valueOf(String str) {
        return (PropertyInitMode) Enum.valueOf(PropertyInitMode.class, str);
    }

    public PropertyInitMode(String str, int i) {
    }
}
