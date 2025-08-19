package com.ss.android.ugc.aweme.search.components.dynamic;

import X.C1173050gWS;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class SearchMediaCommand {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchMediaCommand[] $VALUES;
    public static final C1173050gWS Companion;
    public static final SearchMediaCommand PAUSE;
    public static final SearchMediaCommand PLAY;
    public final String value;

    public static EnumEntries<SearchMediaCommand> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SearchMediaCommand[] values() {
        return (SearchMediaCommand[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0gWS] */
    static {
        SearchMediaCommand searchMediaCommand = new SearchMediaCommand("PLAY", 0, "play");
        PLAY = searchMediaCommand;
        SearchMediaCommand searchMediaCommand2 = new SearchMediaCommand("PAUSE", 1, "pause");
        PAUSE = searchMediaCommand2;
        SearchMediaCommand[] searchMediaCommandArr = {searchMediaCommand, searchMediaCommand2};
        $VALUES = searchMediaCommandArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchMediaCommandArr);
        Companion = new Object() { // from class: X.0gWS
        };
    }

    public static SearchMediaCommand valueOf(String str) {
        return (SearchMediaCommand) Enum.valueOf(SearchMediaCommand.class, str);
    }

    public SearchMediaCommand(String str, int i, String str2) {
        this.value = str2;
    }
}
