package com.bytedance.salamander.anniex;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class ContainerName {
    public static final /* synthetic */ ContainerName[] $VALUES;
    public static final ContainerName AnnieX;
    public final long value = 0;

    public static ContainerName valueOf(String str) {
        return (ContainerName) Enum.valueOf(ContainerName.class, str);
    }

    public static ContainerName[] values() {
        return (ContainerName[]) $VALUES.clone();
    }

    public final long getValue() {
        return this.value;
    }

    static {
        ContainerName containerName = new ContainerName();
        AnnieX = containerName;
        $VALUES = new ContainerName[]{containerName};
    }
}
