package com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class ContainerName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerName[] $VALUES;
    public final String containerName;
    public static final ContainerName CJ_H5 = new ContainerName("CJ_H5", 0, "cj-h5");
    public static final ContainerName CJ_ANNIE_H5 = new ContainerName("CJ_ANNIE_H5", 1, "cj-annie-h5");
    public static final ContainerName WEBCAST = new ContainerName("WEBCAST", 2, "webcast");
    public static final ContainerName BULLET = new ContainerName("BULLET", 3, "bullet");
    public static final ContainerName ANNIE_X = new ContainerName("ANNIE_X", 4, "annie_x");
    public static final ContainerName ANNIE_X_CARD = new ContainerName("ANNIE_X_CARD", 5, "annie_x_card");
    public static final ContainerName UNKNOWN = new ContainerName("UNKNOWN", 6, "unknown");

    public static final /* synthetic */ ContainerName[] $values() {
        return new ContainerName[]{CJ_H5, CJ_ANNIE_H5, WEBCAST, BULLET, ANNIE_X, ANNIE_X_CARD, UNKNOWN};
    }

    public static EnumEntries<ContainerName> getEntries() {
        return $ENTRIES;
    }

    public final String getContainerName() {
        return this.containerName;
    }

    public final boolean isNotCJH5() {
        if (CJ_H5 != this) {
            return true;
        }
        return false;
    }

    public static ContainerName[] values() {
        return (ContainerName[]) $VALUES.clone();
    }

    static {
        ContainerName[] containerNameArr$values = $values();
        $VALUES = containerNameArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(containerNameArr$values);
    }

    public static ContainerName valueOf(String str) {
        return (ContainerName) Enum.valueOf(ContainerName.class, str);
    }

    public ContainerName(String str, int i, String str2) {
        this.containerName = str2;
    }
}
