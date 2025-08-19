package com.ss.android.ugc.aweme.search.input.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SearchInputCommandType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchInputCommandType[] $VALUES;
    public static final SearchInputCommandType CHANGE_DEEP_THINK_STATE;
    public static final SearchInputCommandType CHANGE_SUPER_AGENT_STATE;
    public static final SearchInputCommandType CHANGE_VOICE_ENABLED;
    public static final SearchInputCommandType FAKE_HIDE_KEYBOARD;
    public static final SearchInputCommandType OPEN_CAMERA;
    public static final SearchInputCommandType RESET_FLAG_PLAY_DEEP_THINK_ANIM;
    public static final SearchInputCommandType RESTART_ACTIVITY;
    public static final SearchInputCommandType SET_IDLE_HINT;
    public static final SearchInputCommandType SET_IDLE_INPUT_BAR_ALPHA;
    public static final SearchInputCommandType SET_IDLE_TEXT;
    public static final SearchInputCommandType SET_INPUT_CONTENT;
    public static final SearchInputCommandType SET_INPUT_HINT;
    public static final SearchInputCommandType SET_INPUT_IMAGE;
    public static final SearchInputCommandType SET_PROBE_STATE;
    public static final SearchInputCommandType SET_SLIPPERY_COLOR_ANIM;
    public static final SearchInputCommandType SET_SLIPPERY_COLOR_ANIM_WITHOUT_SHADOW;
    public static final SearchInputCommandType SET_SLIPPERY_COLOR_SHADOW;
    public static final SearchInputCommandType UPDATE_BOTTOM_WORDS;

    public static EnumEntries<SearchInputCommandType> getEntries() {
        return $ENTRIES;
    }

    public static SearchInputCommandType[] values() {
        return (SearchInputCommandType[]) $VALUES.clone();
    }

    static {
        SearchInputCommandType searchInputCommandType = new SearchInputCommandType("SET_INPUT_CONTENT", 0);
        SET_INPUT_CONTENT = searchInputCommandType;
        SearchInputCommandType searchInputCommandType2 = new SearchInputCommandType("SET_INPUT_HINT", 1);
        SET_INPUT_HINT = searchInputCommandType2;
        SearchInputCommandType searchInputCommandType3 = new SearchInputCommandType("SET_IDLE_TEXT", 2);
        SET_IDLE_TEXT = searchInputCommandType3;
        SearchInputCommandType searchInputCommandType4 = new SearchInputCommandType("SET_IDLE_HINT", 3);
        SET_IDLE_HINT = searchInputCommandType4;
        SearchInputCommandType searchInputCommandType5 = new SearchInputCommandType("SET_PROBE_STATE", 4);
        SET_PROBE_STATE = searchInputCommandType5;
        SearchInputCommandType searchInputCommandType6 = new SearchInputCommandType("SET_INPUT_IMAGE", 5);
        SET_INPUT_IMAGE = searchInputCommandType6;
        SearchInputCommandType searchInputCommandType7 = new SearchInputCommandType("OPEN_CAMERA", 6);
        OPEN_CAMERA = searchInputCommandType7;
        SearchInputCommandType searchInputCommandType8 = new SearchInputCommandType("CHANGE_VOICE_ENABLED", 7);
        CHANGE_VOICE_ENABLED = searchInputCommandType8;
        SearchInputCommandType searchInputCommandType9 = new SearchInputCommandType("FAKE_HIDE_KEYBOARD", 8);
        FAKE_HIDE_KEYBOARD = searchInputCommandType9;
        SearchInputCommandType searchInputCommandType10 = new SearchInputCommandType("UPDATE_BOTTOM_WORDS", 9);
        UPDATE_BOTTOM_WORDS = searchInputCommandType10;
        SearchInputCommandType searchInputCommandType11 = new SearchInputCommandType("RESTART_ACTIVITY", 10);
        RESTART_ACTIVITY = searchInputCommandType11;
        SearchInputCommandType searchInputCommandType12 = new SearchInputCommandType("SET_IDLE_INPUT_BAR_ALPHA", 11);
        SET_IDLE_INPUT_BAR_ALPHA = searchInputCommandType12;
        SearchInputCommandType searchInputCommandType13 = new SearchInputCommandType("SET_SLIPPERY_COLOR_ANIM", 12);
        SET_SLIPPERY_COLOR_ANIM = searchInputCommandType13;
        SearchInputCommandType searchInputCommandType14 = new SearchInputCommandType("SET_SLIPPERY_COLOR_ANIM_WITHOUT_SHADOW", 13);
        SET_SLIPPERY_COLOR_ANIM_WITHOUT_SHADOW = searchInputCommandType14;
        SearchInputCommandType searchInputCommandType15 = new SearchInputCommandType("SET_SLIPPERY_COLOR_SHADOW", 14);
        SET_SLIPPERY_COLOR_SHADOW = searchInputCommandType15;
        SearchInputCommandType searchInputCommandType16 = new SearchInputCommandType("CHANGE_DEEP_THINK_STATE", 15);
        CHANGE_DEEP_THINK_STATE = searchInputCommandType16;
        SearchInputCommandType searchInputCommandType17 = new SearchInputCommandType("CHANGE_SUPER_AGENT_STATE", 16);
        CHANGE_SUPER_AGENT_STATE = searchInputCommandType17;
        SearchInputCommandType searchInputCommandType18 = new SearchInputCommandType("RESET_FLAG_PLAY_DEEP_THINK_ANIM", 17);
        RESET_FLAG_PLAY_DEEP_THINK_ANIM = searchInputCommandType18;
        SearchInputCommandType[] searchInputCommandTypeArr = {searchInputCommandType, searchInputCommandType2, searchInputCommandType3, searchInputCommandType4, searchInputCommandType5, searchInputCommandType6, searchInputCommandType7, searchInputCommandType8, searchInputCommandType9, searchInputCommandType10, searchInputCommandType11, searchInputCommandType12, searchInputCommandType13, searchInputCommandType14, searchInputCommandType15, searchInputCommandType16, searchInputCommandType17, searchInputCommandType18};
        $VALUES = searchInputCommandTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchInputCommandTypeArr);
    }

    public static SearchInputCommandType valueOf(String str) {
        return (SearchInputCommandType) Enum.valueOf(SearchInputCommandType.class, str);
    }

    public SearchInputCommandType(String str, int i) {
    }
}
