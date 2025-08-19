package com.ss.android.ugc.aweme.o.oplayer.modules.physical;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class OPhysicalEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OPhysicalEvent[] $VALUES;
    public static final OPhysicalEvent LEFT_DOWN;
    public static final OPhysicalEvent LEFT_SWIPING;
    public static final OPhysicalEvent NONE;
    public static final OPhysicalEvent PRESS_KEY;
    public static final OPhysicalEvent RIGHT_DOWN;
    public static final OPhysicalEvent RIGHT_SWIPING;
    public static final OPhysicalEvent SYNC;
    public static final OPhysicalEvent UP;

    public static EnumEntries<OPhysicalEvent> getEntries() {
        return $ENTRIES;
    }

    public final boolean isLeftDown() {
        if (this == LEFT_DOWN) {
            return true;
        }
        return false;
    }

    public final boolean isLeftSwiping() {
        if (this == LEFT_SWIPING) {
            return true;
        }
        return false;
    }

    public final boolean isPressKey() {
        if (this == PRESS_KEY) {
            return true;
        }
        return false;
    }

    public final boolean isRightDown() {
        if (this == RIGHT_DOWN) {
            return true;
        }
        return false;
    }

    public final boolean isRightSwiping() {
        if (this == RIGHT_SWIPING) {
            return true;
        }
        return false;
    }

    public final boolean isUp() {
        if (this == UP) {
            return true;
        }
        return false;
    }

    public static OPhysicalEvent[] values() {
        return (OPhysicalEvent[]) $VALUES.clone();
    }

    static {
        OPhysicalEvent oPhysicalEvent = new OPhysicalEvent("NONE", 0);
        NONE = oPhysicalEvent;
        OPhysicalEvent oPhysicalEvent2 = new OPhysicalEvent("LEFT_DOWN", 1);
        LEFT_DOWN = oPhysicalEvent2;
        OPhysicalEvent oPhysicalEvent3 = new OPhysicalEvent("RIGHT_DOWN", 2);
        RIGHT_DOWN = oPhysicalEvent3;
        OPhysicalEvent oPhysicalEvent4 = new OPhysicalEvent("LEFT_SWIPING", 3);
        LEFT_SWIPING = oPhysicalEvent4;
        OPhysicalEvent oPhysicalEvent5 = new OPhysicalEvent("RIGHT_SWIPING", 4);
        RIGHT_SWIPING = oPhysicalEvent5;
        OPhysicalEvent oPhysicalEvent6 = new OPhysicalEvent("UP", 5);
        UP = oPhysicalEvent6;
        OPhysicalEvent oPhysicalEvent7 = new OPhysicalEvent("PRESS_KEY", 6);
        PRESS_KEY = oPhysicalEvent7;
        OPhysicalEvent oPhysicalEvent8 = new OPhysicalEvent("SYNC", 7);
        SYNC = oPhysicalEvent8;
        OPhysicalEvent[] oPhysicalEventArr = {oPhysicalEvent, oPhysicalEvent2, oPhysicalEvent3, oPhysicalEvent4, oPhysicalEvent5, oPhysicalEvent6, oPhysicalEvent7, oPhysicalEvent8};
        $VALUES = oPhysicalEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(oPhysicalEventArr);
    }

    public static OPhysicalEvent valueOf(String str) {
        return (OPhysicalEvent) Enum.valueOf(OPhysicalEvent.class, str);
    }

    public OPhysicalEvent(String str, int i) {
    }
}
