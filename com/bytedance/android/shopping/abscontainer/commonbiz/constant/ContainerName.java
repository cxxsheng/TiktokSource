package com.bytedance.android.shopping.abscontainer.commonbiz.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ContainerName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerName[] $VALUES;
    public static final ContainerName BODY;
    public static final ContainerName CEILING;
    public static final ContainerName CONTAINER_HEADER_ADDRESS;
    public static final ContainerName DIALOG;
    public static final ContainerName FOOTER;
    public static final ContainerName GUIDE;
    public static final ContainerName HEADER;
    public static final ContainerName HEADER_CEILING;
    public static final ContainerName MASK;
    public static final ContainerName POPUP;
    public static final ContainerName TOP_STRAND;
    public final String value;

    public static EnumEntries<ContainerName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ContainerName[] values() {
        return (ContainerName[]) $VALUES.clone();
    }

    static {
        ContainerName containerName = new ContainerName("BODY", 0, "body");
        BODY = containerName;
        ContainerName containerName2 = new ContainerName("HEADER", 1, "header");
        HEADER = containerName2;
        ContainerName containerName3 = new ContainerName("FOOTER", 2, "footer");
        FOOTER = containerName3;
        ContainerName containerName4 = new ContainerName("CEILING", 3, "ceiling_container");
        CEILING = containerName4;
        ContainerName containerName5 = new ContainerName("GUIDE", 4, "guide");
        GUIDE = containerName5;
        ContainerName containerName6 = new ContainerName("DIALOG", 5, "dialog");
        DIALOG = containerName6;
        ContainerName containerName7 = new ContainerName("TOP_STRAND", 6, "top");
        TOP_STRAND = containerName7;
        ContainerName containerName8 = new ContainerName("HEADER_CEILING", 7, "header_ceiling");
        HEADER_CEILING = containerName8;
        ContainerName containerName9 = new ContainerName("CONTAINER_HEADER_ADDRESS", 8, "header_address");
        CONTAINER_HEADER_ADDRESS = containerName9;
        ContainerName containerName10 = new ContainerName("MASK", 9, "mask");
        MASK = containerName10;
        ContainerName containerName11 = new ContainerName("POPUP", 10, "popup");
        POPUP = containerName11;
        ContainerName[] containerNameArr = {containerName, containerName2, containerName3, containerName4, containerName5, containerName6, containerName7, containerName8, containerName9, containerName10, containerName11};
        $VALUES = containerNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(containerNameArr);
    }

    public static ContainerName valueOf(String str) {
        return (ContainerName) Enum.valueOf(ContainerName.class, str);
    }

    public ContainerName(String str, int i, String str2) {
        this.value = str2;
    }
}
