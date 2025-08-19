package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LongPressPanelSubSceneEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongPressPanelSubSceneEnum[] $VALUES;
    public static final LongPressPanelSubSceneEnum DEFAULT;
    public static final LongPressPanelSubSceneEnum LOCAL_MEDIA;
    public static final LongPressPanelSubSceneEnum SEARCH_INNER;
    public static final LongPressPanelSubSceneEnum SEARCH_OUTER;
    public final String subScene;

    public static EnumEntries<LongPressPanelSubSceneEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getSubScene() {
        return this.subScene;
    }

    public static LongPressPanelSubSceneEnum[] values() {
        return (LongPressPanelSubSceneEnum[]) $VALUES.clone();
    }

    static {
        LongPressPanelSubSceneEnum longPressPanelSubSceneEnum = new LongPressPanelSubSceneEnum("DEFAULT", 0, "");
        DEFAULT = longPressPanelSubSceneEnum;
        LongPressPanelSubSceneEnum longPressPanelSubSceneEnum2 = new LongPressPanelSubSceneEnum("SEARCH_INNER", 1, "search_inner");
        SEARCH_INNER = longPressPanelSubSceneEnum2;
        LongPressPanelSubSceneEnum longPressPanelSubSceneEnum3 = new LongPressPanelSubSceneEnum("SEARCH_OUTER", 2, "search_outer");
        SEARCH_OUTER = longPressPanelSubSceneEnum3;
        LongPressPanelSubSceneEnum longPressPanelSubSceneEnum4 = new LongPressPanelSubSceneEnum("LOCAL_MEDIA", 3, "local_media");
        LOCAL_MEDIA = longPressPanelSubSceneEnum4;
        LongPressPanelSubSceneEnum[] longPressPanelSubSceneEnumArr = {longPressPanelSubSceneEnum, longPressPanelSubSceneEnum2, longPressPanelSubSceneEnum3, longPressPanelSubSceneEnum4};
        $VALUES = longPressPanelSubSceneEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longPressPanelSubSceneEnumArr);
    }

    public static LongPressPanelSubSceneEnum valueOf(String str) {
        return (LongPressPanelSubSceneEnum) Enum.valueOf(LongPressPanelSubSceneEnum.class, str);
    }

    public LongPressPanelSubSceneEnum(String str, int i, String str2) {
        this.subScene = str2;
    }
}
