package com.ss.android.ugc.aweme.im.format.chatroom.single.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class InterruptSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InterruptSource[] $VALUES;
    public static final InterruptSource BeDeleted;
    public static final InterruptSource EnterProfile;
    public static final InterruptSource Exit;
    public static final InterruptSource InputOnScreen;
    public static final InterruptSource MultiChoose;
    public static final InterruptSource Outer;
    public static final InterruptSource PagePause;
    public static final InterruptSource ReadSwitchOff;
    public static final InterruptSource Skill;
    public static final InterruptSource StartRecord;
    public static final InterruptSource TextStreamInterrupt;

    public static EnumEntries<InterruptSource> getEntries() {
        return $ENTRIES;
    }

    public static InterruptSource[] values() {
        return (InterruptSource[]) $VALUES.clone();
    }

    static {
        InterruptSource interruptSource = new InterruptSource("PagePause", 0);
        PagePause = interruptSource;
        InterruptSource interruptSource2 = new InterruptSource("EnterProfile", 1);
        EnterProfile = interruptSource2;
        InterruptSource interruptSource3 = new InterruptSource("Exit", 2);
        Exit = interruptSource3;
        InterruptSource interruptSource4 = new InterruptSource("BeDeleted", 3);
        BeDeleted = interruptSource4;
        InterruptSource interruptSource5 = new InterruptSource("InputOnScreen", 4);
        InputOnScreen = interruptSource5;
        InterruptSource interruptSource6 = new InterruptSource("StartRecord", 5);
        StartRecord = interruptSource6;
        InterruptSource interruptSource7 = new InterruptSource("ReadSwitchOff", 6);
        ReadSwitchOff = interruptSource7;
        InterruptSource interruptSource8 = new InterruptSource("TextStreamInterrupt", 7);
        TextStreamInterrupt = interruptSource8;
        InterruptSource interruptSource9 = new InterruptSource("MultiChoose", 8);
        MultiChoose = interruptSource9;
        InterruptSource interruptSource10 = new InterruptSource("Outer", 9);
        Outer = interruptSource10;
        InterruptSource interruptSource11 = new InterruptSource("Skill", 10);
        Skill = interruptSource11;
        InterruptSource[] interruptSourceArr = {interruptSource, interruptSource2, interruptSource3, interruptSource4, interruptSource5, interruptSource6, interruptSource7, interruptSource8, interruptSource9, interruptSource10, interruptSource11};
        $VALUES = interruptSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interruptSourceArr);
    }

    public static InterruptSource valueOf(String str) {
        return (InterruptSource) Enum.valueOf(InterruptSource.class, str);
    }

    public InterruptSource(String str, int i) {
    }
}
