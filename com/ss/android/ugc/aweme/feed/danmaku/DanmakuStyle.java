package com.ss.android.ugc.aweme.feed.danmaku;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DanmakuStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DanmakuStyle[] $VALUES;
    public static final DanmakuStyle BG;
    public static final DanmakuStyle Emoji;

    public static EnumEntries<DanmakuStyle> getEntries() {
        return $ENTRIES;
    }

    public static DanmakuStyle[] values() {
        return (DanmakuStyle[]) $VALUES.clone();
    }

    static {
        DanmakuStyle danmakuStyle = new DanmakuStyle("BG", 0);
        BG = danmakuStyle;
        DanmakuStyle danmakuStyle2 = new DanmakuStyle("Emoji", 1);
        Emoji = danmakuStyle2;
        DanmakuStyle[] danmakuStyleArr = {danmakuStyle, danmakuStyle2};
        $VALUES = danmakuStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(danmakuStyleArr);
    }

    public static DanmakuStyle valueOf(String str) {
        return (DanmakuStyle) Enum.valueOf(DanmakuStyle.class, str);
    }

    public DanmakuStyle(String str, int i) {
    }
}
