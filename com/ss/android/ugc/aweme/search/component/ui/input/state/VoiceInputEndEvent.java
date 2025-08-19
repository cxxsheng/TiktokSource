package com.ss.android.ugc.aweme.search.component.ui.input.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class VoiceInputEndEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VoiceInputEndEvent[] $VALUES;
    public static final VoiceInputEndEvent NORMAL;
    public static final VoiceInputEndEvent TOUCH_CANCEL;
    public static final VoiceInputEndEvent TOUCH_INSUFFICIENT;
    public static final VoiceInputEndEvent TOUCH_OUTSIDE;
    public static final VoiceInputEndEvent TOUCH_TIMEOUT;

    public static EnumEntries<VoiceInputEndEvent> getEntries() {
        return $ENTRIES;
    }

    public static VoiceInputEndEvent[] values() {
        return (VoiceInputEndEvent[]) $VALUES.clone();
    }

    static {
        VoiceInputEndEvent voiceInputEndEvent = new VoiceInputEndEvent("NORMAL", 0);
        NORMAL = voiceInputEndEvent;
        VoiceInputEndEvent voiceInputEndEvent2 = new VoiceInputEndEvent("TOUCH_INSUFFICIENT", 1);
        TOUCH_INSUFFICIENT = voiceInputEndEvent2;
        VoiceInputEndEvent voiceInputEndEvent3 = new VoiceInputEndEvent("TOUCH_CANCEL", 2);
        TOUCH_CANCEL = voiceInputEndEvent3;
        VoiceInputEndEvent voiceInputEndEvent4 = new VoiceInputEndEvent("TOUCH_OUTSIDE", 3);
        TOUCH_OUTSIDE = voiceInputEndEvent4;
        VoiceInputEndEvent voiceInputEndEvent5 = new VoiceInputEndEvent("TOUCH_TIMEOUT", 4);
        TOUCH_TIMEOUT = voiceInputEndEvent5;
        VoiceInputEndEvent[] voiceInputEndEventArr = {voiceInputEndEvent, voiceInputEndEvent2, voiceInputEndEvent3, voiceInputEndEvent4, voiceInputEndEvent5};
        $VALUES = voiceInputEndEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(voiceInputEndEventArr);
    }

    public static VoiceInputEndEvent valueOf(String str) {
        return (VoiceInputEndEvent) Enum.valueOf(VoiceInputEndEvent.class, str);
    }

    public VoiceInputEndEvent(String str, int i) {
    }
}
