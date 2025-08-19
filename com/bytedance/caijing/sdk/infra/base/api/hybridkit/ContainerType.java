package com.bytedance.caijing.sdk.infra.base.api.hybridkit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerType[] $VALUES;
    public static final ContainerType H5 = new ContainerType("H5", 0, "web", "cjpay_webview");
    public static final ContainerType Lynx = new ContainerType("Lynx", 1, "lynx", "cjpay_lynxview");
    public static final ContainerType Unknown = new ContainerType("Unknown", 2, "unknown", "");
    public final String desc;
    public final String host;

    public static final /* synthetic */ ContainerType[] $values() {
        return new ContainerType[]{H5, Lynx, Unknown};
    }

    public static EnumEntries<ContainerType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getHost() {
        return this.host;
    }

    public final boolean isUnknown() {
        if (this == Unknown) {
            return true;
        }
        return false;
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

    public ContainerType(String str, int i, String str2, String str3) {
        this.desc = str2;
        this.host = str3;
    }
}
