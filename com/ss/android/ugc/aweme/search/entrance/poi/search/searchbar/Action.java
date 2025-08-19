package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class Action {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Action[] $VALUES;
    public static final Action CACHE_GET;
    public static final Action CACHE_INVALID;
    public static final Action ERROR;
    public static final Action FETCH;
    public static final Action FETCH_V1;
    public static final Action INIT_AFTER_RESPONSE;
    public static final Action INTER;
    public static final Action PRE_DRAW_INFO;
    public static final Action SEARCH;
    public static final Action SHOW;
    public final String value;

    public static EnumEntries<Action> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Action[] values() {
        return (Action[]) $VALUES.clone();
    }

    static {
        Action action = new Action("FETCH", 0, "fetch");
        FETCH = action;
        Action action2 = new Action("FETCH_V1", 1, "fetch_v1");
        FETCH_V1 = action2;
        Action action3 = new Action("INTER", 2, "inter");
        INTER = action3;
        Action action4 = new Action("SEARCH", 3, "search");
        SEARCH = action4;
        Action action5 = new Action("ERROR", 4, "error");
        ERROR = action5;
        Action action6 = new Action("INIT_AFTER_RESPONSE", 5, "init_after_response");
        INIT_AFTER_RESPONSE = action6;
        Action action7 = new Action("CACHE_INVALID", 6, "cache_invalid");
        CACHE_INVALID = action7;
        Action action8 = new Action("CACHE_GET", 7, "cache_get");
        CACHE_GET = action8;
        Action action9 = new Action("SHOW", 8, "show");
        SHOW = action9;
        Action action10 = new Action("PRE_DRAW_INFO", 9, "pre_draw_info");
        PRE_DRAW_INFO = action10;
        Action[] actionArr = {action, action2, action3, action4, action5, action6, action7, action8, action9, action10};
        $VALUES = actionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
    }

    public static Action valueOf(String str) {
        return (Action) Enum.valueOf(Action.class, str);
    }

    public Action(String str, int i, String str2) {
        this.value = str2;
    }
}
