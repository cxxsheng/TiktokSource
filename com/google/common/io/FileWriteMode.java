package com.google.common.io;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class FileWriteMode {
    public static final /* synthetic */ FileWriteMode[] $VALUES;
    public static final FileWriteMode APPEND;

    static {
        FileWriteMode fileWriteMode = new FileWriteMode();
        APPEND = fileWriteMode;
        $VALUES = new FileWriteMode[]{fileWriteMode};
    }

    public static FileWriteMode[] values() {
        return (FileWriteMode[]) $VALUES.clone();
    }

    public static FileWriteMode valueOf(String str) {
        return (FileWriteMode) Enum.valueOf(FileWriteMode.class, str);
    }
}
