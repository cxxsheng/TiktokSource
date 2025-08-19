package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CommandHandleState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommandHandleState[] $VALUES;
    public static final CommandHandleState END;
    public static final CommandHandleState START;

    public static EnumEntries<CommandHandleState> getEntries() {
        return $ENTRIES;
    }

    public static CommandHandleState[] values() {
        return (CommandHandleState[]) $VALUES.clone();
    }

    static {
        CommandHandleState commandHandleState = new CommandHandleState("START", 0);
        START = commandHandleState;
        CommandHandleState commandHandleState2 = new CommandHandleState("END", 1);
        END = commandHandleState2;
        CommandHandleState[] commandHandleStateArr = {commandHandleState, commandHandleState2};
        $VALUES = commandHandleStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commandHandleStateArr);
    }

    public static CommandHandleState valueOf(String str) {
        return (CommandHandleState) Enum.valueOf(CommandHandleState.class, str);
    }

    public CommandHandleState(String str, int i) {
    }
}
