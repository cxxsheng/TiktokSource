package com.ss.android.ugc.aweme.im.format.model;

import X.C1707950uRC;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class FormatChatMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatChatMode[] $VALUES;
    public static final C1707950uRC Companion;
    public static final FormatChatMode INVALID;
    public static final FormatChatMode TEXT;
    public static final FormatChatMode VOICE;
    public final int code;

    public static EnumEntries<FormatChatMode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static FormatChatMode[] values() {
        return (FormatChatMode[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0uRC] */
    static {
        FormatChatMode formatChatMode = new FormatChatMode("INVALID", 0, 0);
        INVALID = formatChatMode;
        FormatChatMode formatChatMode2 = new FormatChatMode("TEXT", 1, 1);
        TEXT = formatChatMode2;
        FormatChatMode formatChatMode3 = new FormatChatMode("VOICE", 2, 2);
        VOICE = formatChatMode3;
        FormatChatMode[] formatChatModeArr = {formatChatMode, formatChatMode2, formatChatMode3};
        $VALUES = formatChatModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatChatModeArr);
        Companion = new Object() { // from class: X.0uRC
        };
    }

    public static FormatChatMode valueOf(String str) {
        return (FormatChatMode) Enum.valueOf(FormatChatMode.class, str);
    }

    public FormatChatMode(String str, int i, int i2) {
        this.code = i2;
    }
}
