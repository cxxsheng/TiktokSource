package com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerType[] $VALUES;
    public static final ContainerType H5 = new ContainerType("H5", 0, "h5");
    public static final ContainerType LYNX = new ContainerType("LYNX", 1, "lynx");
    public static final ContainerType UNKNOWN = new ContainerType("UNKNOWN", 2, "unknown");
    public final String type;

    public static final /* synthetic */ ContainerType[] $values() {
        return new ContainerType[]{H5, LYNX, UNKNOWN};
    }

    public static EnumEntries<ContainerType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ContainerType[] values() {
        return (ContainerType[]) $VALUES.clone();
    }

    static {
        ContainerType[] containerTypeArr$values = $values();
        $VALUES = containerTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(containerTypeArr$values);
    }

    public static ContainerType valueOf(String str) {
        return (ContainerType) Enum.valueOf(ContainerType.class, str);
    }

    public ContainerType(String str, int i, String str2) {
        this.type = str2;
    }
}
