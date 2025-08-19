package com.ss.android.ugc.aweme.feed.anchor.framework.util.animation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class ModuleTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ModuleTypeEnum[] $VALUES;
    public static final ModuleTypeEnum Anchor;
    public static final ModuleTypeEnum Null;
    public static final ModuleTypeEnum SubDesc;
    public static final ModuleTypeEnum Suffix;
    public final int value;

    public static EnumEntries<ModuleTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ModuleTypeEnum[] values() {
        return (ModuleTypeEnum[]) $VALUES.clone();
    }

    static {
        ModuleTypeEnum moduleTypeEnum = new ModuleTypeEnum("Null", 0, 0);
        Null = moduleTypeEnum;
        ModuleTypeEnum moduleTypeEnum2 = new ModuleTypeEnum("Anchor", 1, 1);
        Anchor = moduleTypeEnum2;
        ModuleTypeEnum moduleTypeEnum3 = new ModuleTypeEnum("Suffix", 2, 2);
        Suffix = moduleTypeEnum3;
        ModuleTypeEnum moduleTypeEnum4 = new ModuleTypeEnum("SubDesc", 3, 3);
        SubDesc = moduleTypeEnum4;
        ModuleTypeEnum[] moduleTypeEnumArr = {moduleTypeEnum, moduleTypeEnum2, moduleTypeEnum3, moduleTypeEnum4};
        $VALUES = moduleTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(moduleTypeEnumArr);
    }

    public static ModuleTypeEnum valueOf(String str) {
        return (ModuleTypeEnum) Enum.valueOf(ModuleTypeEnum.class, str);
    }

    public ModuleTypeEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
