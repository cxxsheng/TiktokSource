package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class NewRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NewRequestType[] $VALUES;
    public static final NewRequestType FIRST_BRUSH;
    public static final NewRequestType LOAD_MORE;
    public static final NewRequestType PULL_REFRESH;
    public static final NewRequestType RAW_REQUEST;

    public static EnumEntries<NewRequestType> getEntries() {
        return $ENTRIES;
    }

    public static NewRequestType[] values() {
        return (NewRequestType[]) $VALUES.clone();
    }

    static {
        NewRequestType newRequestType = new NewRequestType("FIRST_BRUSH", 0);
        FIRST_BRUSH = newRequestType;
        NewRequestType newRequestType2 = new NewRequestType("LOAD_MORE", 1);
        LOAD_MORE = newRequestType2;
        NewRequestType newRequestType3 = new NewRequestType("PULL_REFRESH", 2);
        PULL_REFRESH = newRequestType3;
        NewRequestType newRequestType4 = new NewRequestType("RAW_REQUEST", 3);
        RAW_REQUEST = newRequestType4;
        NewRequestType[] newRequestTypeArr = {newRequestType, newRequestType2, newRequestType3, newRequestType4};
        $VALUES = newRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(newRequestTypeArr);
    }

    public static NewRequestType valueOf(String str) {
        return (NewRequestType) Enum.valueOf(NewRequestType.class, str);
    }

    public NewRequestType(String str, int i) {
    }
}
