package com.ss.ugc.android.editor.components.base.console;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ConsoleItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConsoleItemType[] $VALUES;
    public static final ConsoleItemType ADD_KEY_FRAME;
    public static final ConsoleItemType DELETE_KEY_FRAME;
    public static final ConsoleItemType FULL_SCREEN;
    public static final ConsoleItemType PAUSE;
    public static final ConsoleItemType PLAY;
    public static final ConsoleItemType REDO;
    public static final ConsoleItemType UNDO;

    public static EnumEntries<ConsoleItemType> getEntries() {
        return $ENTRIES;
    }

    public static ConsoleItemType[] values() {
        return (ConsoleItemType[]) $VALUES.clone();
    }

    static {
        ConsoleItemType consoleItemType = new ConsoleItemType("UNDO", 0);
        UNDO = consoleItemType;
        ConsoleItemType consoleItemType2 = new ConsoleItemType("REDO", 1);
        REDO = consoleItemType2;
        ConsoleItemType consoleItemType3 = new ConsoleItemType("PLAY", 2);
        PLAY = consoleItemType3;
        ConsoleItemType consoleItemType4 = new ConsoleItemType("PAUSE", 3);
        PAUSE = consoleItemType4;
        ConsoleItemType consoleItemType5 = new ConsoleItemType("DELETE_KEY_FRAME", 4);
        DELETE_KEY_FRAME = consoleItemType5;
        ConsoleItemType consoleItemType6 = new ConsoleItemType("ADD_KEY_FRAME", 5);
        ADD_KEY_FRAME = consoleItemType6;
        ConsoleItemType consoleItemType7 = new ConsoleItemType("FULL_SCREEN", 6);
        FULL_SCREEN = consoleItemType7;
        ConsoleItemType[] consoleItemTypeArr = {consoleItemType, consoleItemType2, consoleItemType3, consoleItemType4, consoleItemType5, consoleItemType6, consoleItemType7};
        $VALUES = consoleItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(consoleItemTypeArr);
    }

    public static ConsoleItemType valueOf(String str) {
        return (ConsoleItemType) Enum.valueOf(ConsoleItemType.class, str);
    }

    public ConsoleItemType(String str, int i) {
    }
}
