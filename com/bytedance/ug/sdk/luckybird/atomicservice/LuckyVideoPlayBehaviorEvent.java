package com.bytedance.ug.sdk.luckybird.atomicservice;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class LuckyVideoPlayBehaviorEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LuckyVideoPlayBehaviorEvent[] $VALUES;
    public static final LuckyVideoPlayBehaviorEvent COMPLETE;
    public static final LuckyVideoPlayBehaviorEvent REPLAY;
    public static final LuckyVideoPlayBehaviorEvent SLIDE;

    public static EnumEntries<LuckyVideoPlayBehaviorEvent> getEntries() {
        return $ENTRIES;
    }

    public static LuckyVideoPlayBehaviorEvent[] values() {
        return (LuckyVideoPlayBehaviorEvent[]) $VALUES.clone();
    }

    static {
        LuckyVideoPlayBehaviorEvent luckyVideoPlayBehaviorEvent = new LuckyVideoPlayBehaviorEvent("SLIDE", 0);
        SLIDE = luckyVideoPlayBehaviorEvent;
        LuckyVideoPlayBehaviorEvent luckyVideoPlayBehaviorEvent2 = new LuckyVideoPlayBehaviorEvent("COMPLETE", 1);
        COMPLETE = luckyVideoPlayBehaviorEvent2;
        LuckyVideoPlayBehaviorEvent luckyVideoPlayBehaviorEvent3 = new LuckyVideoPlayBehaviorEvent("REPLAY", 2);
        REPLAY = luckyVideoPlayBehaviorEvent3;
        LuckyVideoPlayBehaviorEvent[] luckyVideoPlayBehaviorEventArr = {luckyVideoPlayBehaviorEvent, luckyVideoPlayBehaviorEvent2, luckyVideoPlayBehaviorEvent3};
        $VALUES = luckyVideoPlayBehaviorEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(luckyVideoPlayBehaviorEventArr);
    }

    public static LuckyVideoPlayBehaviorEvent valueOf(String str) {
        return (LuckyVideoPlayBehaviorEvent) Enum.valueOf(LuckyVideoPlayBehaviorEvent.class, str);
    }

    public LuckyVideoPlayBehaviorEvent(String str, int i) {
    }
}
