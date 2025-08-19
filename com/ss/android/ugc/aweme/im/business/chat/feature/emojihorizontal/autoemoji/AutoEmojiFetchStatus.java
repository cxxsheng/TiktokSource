package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class AutoEmojiFetchStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoEmojiFetchStatus[] $VALUES;
    public static final AutoEmojiFetchStatus DEFAULT;
    public static final AutoEmojiFetchStatus FETCH_FAIL;
    public static final AutoEmojiFetchStatus FETCH_LOADING;
    public static final AutoEmojiFetchStatus FETCH_SUCCESS;

    public static EnumEntries<AutoEmojiFetchStatus> getEntries() {
        return $ENTRIES;
    }

    public static AutoEmojiFetchStatus[] values() {
        return (AutoEmojiFetchStatus[]) $VALUES.clone();
    }

    static {
        AutoEmojiFetchStatus autoEmojiFetchStatus = new AutoEmojiFetchStatus("DEFAULT", 0);
        DEFAULT = autoEmojiFetchStatus;
        AutoEmojiFetchStatus autoEmojiFetchStatus2 = new AutoEmojiFetchStatus("FETCH_LOADING", 1);
        FETCH_LOADING = autoEmojiFetchStatus2;
        AutoEmojiFetchStatus autoEmojiFetchStatus3 = new AutoEmojiFetchStatus("FETCH_FAIL", 2);
        FETCH_FAIL = autoEmojiFetchStatus3;
        AutoEmojiFetchStatus autoEmojiFetchStatus4 = new AutoEmojiFetchStatus("FETCH_SUCCESS", 3);
        FETCH_SUCCESS = autoEmojiFetchStatus4;
        AutoEmojiFetchStatus[] autoEmojiFetchStatusArr = {autoEmojiFetchStatus, autoEmojiFetchStatus2, autoEmojiFetchStatus3, autoEmojiFetchStatus4};
        $VALUES = autoEmojiFetchStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoEmojiFetchStatusArr);
    }

    public static AutoEmojiFetchStatus valueOf(String str) {
        return (AutoEmojiFetchStatus) Enum.valueOf(AutoEmojiFetchStatus.class, str);
    }

    public AutoEmojiFetchStatus(String str, int i) {
    }
}
