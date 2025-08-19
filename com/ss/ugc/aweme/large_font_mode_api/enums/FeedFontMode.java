package com.ss.ugc.aweme.large_font_mode_api.enums;

import X.InterfaceC987230bgk;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedFontMode implements InterfaceC987230bgk {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedFontMode[] $VALUES;
    public static final FeedFontMode SCALE_100;
    public static final FeedFontMode SCALE_115;
    public static final FeedFontMode SCALE_130;
    public final float value;

    public static EnumEntries<FeedFontMode> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC987230bgk
    public float getValue() {
        return this.value;
    }

    public static FeedFontMode[] values() {
        return (FeedFontMode[]) $VALUES.clone();
    }

    static {
        FeedFontMode feedFontMode = new FeedFontMode("SCALE_100", 0, 1.0f);
        SCALE_100 = feedFontMode;
        FeedFontMode feedFontMode2 = new FeedFontMode("SCALE_115", 1, 1.15f);
        SCALE_115 = feedFontMode2;
        FeedFontMode feedFontMode3 = new FeedFontMode("SCALE_130", 2, 1.3f);
        SCALE_130 = feedFontMode3;
        FeedFontMode[] feedFontModeArr = {feedFontMode, feedFontMode2, feedFontMode3};
        $VALUES = feedFontModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedFontModeArr);
    }

    public static FeedFontMode valueOf(String str) {
        return (FeedFontMode) Enum.valueOf(FeedFontMode.class, str);
    }

    public FeedFontMode(String str, int i, float f) {
        this.value = f;
    }
}
