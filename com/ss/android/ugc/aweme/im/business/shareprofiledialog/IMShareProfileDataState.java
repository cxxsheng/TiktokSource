package com.ss.android.ugc.aweme.im.business.shareprofiledialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class IMShareProfileDataState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMShareProfileDataState[] $VALUES;
    public static final IMShareProfileDataState ERROR;
    public static final IMShareProfileDataState LOADING_MORE;
    public static final IMShareProfileDataState MORE;
    public static final IMShareProfileDataState NONE;
    public static final IMShareProfileDataState NO_MORE;
    public static final IMShareProfileDataState REFRESH;

    public static EnumEntries<IMShareProfileDataState> getEntries() {
        return $ENTRIES;
    }

    public static IMShareProfileDataState[] values() {
        return (IMShareProfileDataState[]) $VALUES.clone();
    }

    static {
        IMShareProfileDataState iMShareProfileDataState = new IMShareProfileDataState("NONE", 0);
        NONE = iMShareProfileDataState;
        IMShareProfileDataState iMShareProfileDataState2 = new IMShareProfileDataState("REFRESH", 1);
        REFRESH = iMShareProfileDataState2;
        IMShareProfileDataState iMShareProfileDataState3 = new IMShareProfileDataState("LOADING_MORE", 2);
        LOADING_MORE = iMShareProfileDataState3;
        IMShareProfileDataState iMShareProfileDataState4 = new IMShareProfileDataState("MORE", 3);
        MORE = iMShareProfileDataState4;
        IMShareProfileDataState iMShareProfileDataState5 = new IMShareProfileDataState("NO_MORE", 4);
        NO_MORE = iMShareProfileDataState5;
        IMShareProfileDataState iMShareProfileDataState6 = new IMShareProfileDataState("ERROR", 5);
        ERROR = iMShareProfileDataState6;
        IMShareProfileDataState[] iMShareProfileDataStateArr = {iMShareProfileDataState, iMShareProfileDataState2, iMShareProfileDataState3, iMShareProfileDataState4, iMShareProfileDataState5, iMShareProfileDataState6};
        $VALUES = iMShareProfileDataStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMShareProfileDataStateArr);
    }

    public static IMShareProfileDataState valueOf(String str) {
        return (IMShareProfileDataState) Enum.valueOf(IMShareProfileDataState.class, str);
    }

    public IMShareProfileDataState(String str, int i) {
    }
}
