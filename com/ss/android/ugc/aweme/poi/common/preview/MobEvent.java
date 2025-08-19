package com.ss.android.ugc.aweme.poi.common.preview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class MobEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MobEvent[] $VALUES;
    public static final MobEvent MOB_EVENT_CLOSE;
    public static final MobEvent MOB_EVENT_LYNX;
    public static final MobEvent MOB_EVENT_SHOW;
    public static final MobEvent MOB_EVENT_SLIDE;
    public final String event;

    public static EnumEntries<MobEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getEvent() {
        return this.event;
    }

    public static MobEvent[] values() {
        return (MobEvent[]) $VALUES.clone();
    }

    static {
        MobEvent mobEvent = new MobEvent("MOB_EVENT_SHOW", 0, "show");
        MOB_EVENT_SHOW = mobEvent;
        MobEvent mobEvent2 = new MobEvent("MOB_EVENT_CLOSE", 1, "close");
        MOB_EVENT_CLOSE = mobEvent2;
        MobEvent mobEvent3 = new MobEvent("MOB_EVENT_SLIDE", 2, "slide");
        MOB_EVENT_SLIDE = mobEvent3;
        MobEvent mobEvent4 = new MobEvent("MOB_EVENT_LYNX", 3, "lynx");
        MOB_EVENT_LYNX = mobEvent4;
        MobEvent[] mobEventArr = {mobEvent, mobEvent2, mobEvent3, mobEvent4};
        $VALUES = mobEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mobEventArr);
    }

    public static MobEvent valueOf(String str) {
        return (MobEvent) Enum.valueOf(MobEvent.class, str);
    }

    public MobEvent(String str, int i, String str2) {
        this.event = str2;
    }
}
