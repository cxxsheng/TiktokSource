package com.ss.android.ugc.aweme.im.format.chatroom.single.schema.playmode;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FormatPlayMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatPlayMode[] $VALUES;
    public static final FormatPlayMode REVENUE;
    public static final FormatPlayMode VIP;
    public static final FormatPlayMode VOICE;
    public final String mode;

    public static EnumEntries<FormatPlayMode> getEntries() {
        return $ENTRIES;
    }

    public final String getMode() {
        return this.mode;
    }

    public static FormatPlayMode[] values() {
        return (FormatPlayMode[]) $VALUES.clone();
    }

    static {
        FormatPlayMode formatPlayMode = new FormatPlayMode("VIP", 0, "vip");
        VIP = formatPlayMode;
        FormatPlayMode formatPlayMode2 = new FormatPlayMode("REVENUE", 1, "revenue_lynx");
        REVENUE = formatPlayMode2;
        FormatPlayMode formatPlayMode3 = new FormatPlayMode("VOICE", 2, "voip");
        VOICE = formatPlayMode3;
        FormatPlayMode[] formatPlayModeArr = {formatPlayMode, formatPlayMode2, formatPlayMode3};
        $VALUES = formatPlayModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatPlayModeArr);
    }

    public static FormatPlayMode valueOf(String str) {
        return (FormatPlayMode) Enum.valueOf(FormatPlayMode.class, str);
    }

    public FormatPlayMode(String str, int i, String str2) {
        this.mode = str2;
    }
}
