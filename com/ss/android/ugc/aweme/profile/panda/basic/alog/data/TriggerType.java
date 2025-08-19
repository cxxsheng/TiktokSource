package com.ss.android.ugc.aweme.profile.panda.basic.alog.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class TriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerType[] $VALUES;
    public static final TriggerType FAV_REQUEST;
    public static final TriggerType FAV_RESPONSE;
    public static final TriggerType LOAD_USER;
    public static final TriggerType POST_REQUEST;
    public static final TriggerType POST_RESPONSE;
    public static final TriggerType SHOW_OR_HIDE;
    public static final TriggerType TAB_CHANGED;
    public static final TriggerType USER_REQUEST;

    public static EnumEntries<TriggerType> getEntries() {
        return $ENTRIES;
    }

    public static TriggerType[] values() {
        return (TriggerType[]) $VALUES.clone();
    }

    static {
        TriggerType triggerType = new TriggerType("TAB_CHANGED", 0);
        TAB_CHANGED = triggerType;
        TriggerType triggerType2 = new TriggerType("SHOW_OR_HIDE", 1);
        SHOW_OR_HIDE = triggerType2;
        TriggerType triggerType3 = new TriggerType("LOAD_USER", 2);
        LOAD_USER = triggerType3;
        TriggerType triggerType4 = new TriggerType("USER_REQUEST", 3);
        USER_REQUEST = triggerType4;
        TriggerType triggerType5 = new TriggerType("POST_REQUEST", 4);
        POST_REQUEST = triggerType5;
        TriggerType triggerType6 = new TriggerType("POST_RESPONSE", 5);
        POST_RESPONSE = triggerType6;
        TriggerType triggerType7 = new TriggerType("FAV_REQUEST", 6);
        FAV_REQUEST = triggerType7;
        TriggerType triggerType8 = new TriggerType("FAV_RESPONSE", 7);
        FAV_RESPONSE = triggerType8;
        TriggerType[] triggerTypeArr = {triggerType, triggerType2, triggerType3, triggerType4, triggerType5, triggerType6, triggerType7, triggerType8};
        $VALUES = triggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerTypeArr);
    }

    public static TriggerType valueOf(String str) {
        return (TriggerType) Enum.valueOf(TriggerType.class, str);
    }

    public TriggerType(String str, int i) {
    }
}
