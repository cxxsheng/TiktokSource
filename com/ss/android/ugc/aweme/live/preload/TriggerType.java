package com.ss.android.ugc.aweme.live.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class TriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerType[] $VALUES;
    public static final TriggerType FIRST_FEED_LIVE;
    public static final TriggerType FIRST_LIVE;
    public static final TriggerType GET_CACHE;
    public static final TriggerType HOLDER_INIT;
    public static final TriggerType LIVETAB_ENTER;
    public static final TriggerType OTHER_FEED_LIVE;
    public static final TriggerType PRELOAD_FACTORY;
    public final String source;

    public static EnumEntries<TriggerType> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static TriggerType[] values() {
        return (TriggerType[]) $VALUES.clone();
    }

    static {
        TriggerType triggerType = new TriggerType("FIRST_LIVE", 0, "first_live");
        FIRST_LIVE = triggerType;
        TriggerType triggerType2 = new TriggerType("FIRST_FEED_LIVE", 1, "first_feed_live");
        FIRST_FEED_LIVE = triggerType2;
        TriggerType triggerType3 = new TriggerType("OTHER_FEED_LIVE", 2, "other_feed_live");
        OTHER_FEED_LIVE = triggerType3;
        TriggerType triggerType4 = new TriggerType("GET_CACHE", 3, "get_cache");
        GET_CACHE = triggerType4;
        TriggerType triggerType5 = new TriggerType("HOLDER_INIT", 4, "holder_init");
        HOLDER_INIT = triggerType5;
        TriggerType triggerType6 = new TriggerType("PRELOAD_FACTORY", 5, "preload_factory");
        PRELOAD_FACTORY = triggerType6;
        TriggerType triggerType7 = new TriggerType("LIVETAB_ENTER", 6, "livetab_enter");
        LIVETAB_ENTER = triggerType7;
        TriggerType[] triggerTypeArr = {triggerType, triggerType2, triggerType3, triggerType4, triggerType5, triggerType6, triggerType7};
        $VALUES = triggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerTypeArr);
    }

    public static TriggerType valueOf(String str) {
        return (TriggerType) Enum.valueOf(TriggerType.class, str);
    }

    public TriggerType(String str, int i, String str2) {
        this.source = str2;
    }
}
