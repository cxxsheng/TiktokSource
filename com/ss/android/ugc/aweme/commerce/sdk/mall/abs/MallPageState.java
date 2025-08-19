package com.ss.android.ugc.aweme.commerce.sdk.mall.abs;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class MallPageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallPageState[] $VALUES;
    public static final MallPageState CONTEXT_CHANGED;
    public static final MallPageState ENTER_BY_SCHEMA;
    public static final MallPageState JUMP_TO_MALL;
    public static final MallPageState ON_ATTACH_CONTENT;
    public static final MallPageState ON_BEFORE_CREATE_VIEW;
    public static final MallPageState ON_CREATE;
    public static final MallPageState ON_CREATE_VIEW;
    public static final MallPageState ON_DESTROY;
    public static final MallPageState ON_DESTROY_VIEW;
    public static final MallPageState ON_DETACH_CONTENT;
    public static final MallPageState ON_FIRST_SCREEN;
    public static final MallPageState ON_MALL_SHOW_LOADING;
    public static final MallPageState ON_MALL_SHOW_NORMAL;
    public static final MallPageState ON_PAUSE;
    public static final MallPageState ON_REFRESH;
    public static final MallPageState ON_RESUME;
    public static final MallPageState ON_START;
    public static final MallPageState ON_STOP;
    public static final MallPageState ON_STRAIGHT_OUT_END;
    public static final MallPageState ON_VIEW_CREATED;
    public static final MallPageState VISIBILITY_CHANGED;

    public static EnumEntries<MallPageState> getEntries() {
        return $ENTRIES;
    }

    public static MallPageState[] values() {
        return (MallPageState[]) $VALUES.clone();
    }

    static {
        MallPageState mallPageState = new MallPageState("ON_CREATE", 0);
        ON_CREATE = mallPageState;
        MallPageState mallPageState2 = new MallPageState("ON_CREATE_VIEW", 1);
        ON_CREATE_VIEW = mallPageState2;
        MallPageState mallPageState3 = new MallPageState("ON_VIEW_CREATED", 2);
        ON_VIEW_CREATED = mallPageState3;
        MallPageState mallPageState4 = new MallPageState("ON_START", 3);
        ON_START = mallPageState4;
        MallPageState mallPageState5 = new MallPageState("ON_RESUME", 4);
        ON_RESUME = mallPageState5;
        MallPageState mallPageState6 = new MallPageState("ON_PAUSE", 5);
        ON_PAUSE = mallPageState6;
        MallPageState mallPageState7 = new MallPageState("ON_STOP", 6);
        ON_STOP = mallPageState7;
        MallPageState mallPageState8 = new MallPageState("ON_DESTROY_VIEW", 7);
        ON_DESTROY_VIEW = mallPageState8;
        MallPageState mallPageState9 = new MallPageState("ON_DESTROY", 8);
        ON_DESTROY = mallPageState9;
        MallPageState mallPageState10 = new MallPageState("VISIBILITY_CHANGED", 9);
        VISIBILITY_CHANGED = mallPageState10;
        MallPageState mallPageState11 = new MallPageState("ON_BEFORE_CREATE_VIEW", 10);
        ON_BEFORE_CREATE_VIEW = mallPageState11;
        MallPageState mallPageState12 = new MallPageState("ENTER_BY_SCHEMA", 11);
        ENTER_BY_SCHEMA = mallPageState12;
        MallPageState mallPageState13 = new MallPageState("JUMP_TO_MALL", 12);
        JUMP_TO_MALL = mallPageState13;
        MallPageState mallPageState14 = new MallPageState("ON_STRAIGHT_OUT_END", 13);
        ON_STRAIGHT_OUT_END = mallPageState14;
        MallPageState mallPageState15 = new MallPageState("ON_FIRST_SCREEN", 14);
        ON_FIRST_SCREEN = mallPageState15;
        MallPageState mallPageState16 = new MallPageState("CONTEXT_CHANGED", 15);
        CONTEXT_CHANGED = mallPageState16;
        MallPageState mallPageState17 = new MallPageState("ON_REFRESH", 16);
        ON_REFRESH = mallPageState17;
        MallPageState mallPageState18 = new MallPageState("ON_ATTACH_CONTENT", 17);
        ON_ATTACH_CONTENT = mallPageState18;
        MallPageState mallPageState19 = new MallPageState("ON_DETACH_CONTENT", 18);
        ON_DETACH_CONTENT = mallPageState19;
        MallPageState mallPageState20 = new MallPageState("ON_MALL_SHOW_LOADING", 19);
        ON_MALL_SHOW_LOADING = mallPageState20;
        MallPageState mallPageState21 = new MallPageState("ON_MALL_SHOW_NORMAL", 20);
        ON_MALL_SHOW_NORMAL = mallPageState21;
        MallPageState[] mallPageStateArr = {mallPageState, mallPageState2, mallPageState3, mallPageState4, mallPageState5, mallPageState6, mallPageState7, mallPageState8, mallPageState9, mallPageState10, mallPageState11, mallPageState12, mallPageState13, mallPageState14, mallPageState15, mallPageState16, mallPageState17, mallPageState18, mallPageState19, mallPageState20, mallPageState21};
        $VALUES = mallPageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallPageStateArr);
    }

    public static MallPageState valueOf(String str) {
        return (MallPageState) Enum.valueOf(MallPageState.class, str);
    }

    public MallPageState(String str, int i) {
    }
}
