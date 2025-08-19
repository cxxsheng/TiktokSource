package com.ss.android.ugc.aweme.comment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class TranslateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TranslateStatus[] $VALUES;
    public static final TranslateStatus NONE;
    public static final TranslateStatus NOT_TRANSLATE;
    public static final TranslateStatus TRANSLATED_HIDE;
    public static final TranslateStatus TRANSLATED_SHOW;
    public static final TranslateStatus TRANSLATE_ERROR;
    public static final TranslateStatus TRANSLATING;

    public static EnumEntries<TranslateStatus> getEntries() {
        return $ENTRIES;
    }

    public static TranslateStatus[] values() {
        return (TranslateStatus[]) $VALUES.clone();
    }

    static {
        TranslateStatus translateStatus = new TranslateStatus("NONE", 0);
        NONE = translateStatus;
        TranslateStatus translateStatus2 = new TranslateStatus("NOT_TRANSLATE", 1);
        NOT_TRANSLATE = translateStatus2;
        TranslateStatus translateStatus3 = new TranslateStatus("TRANSLATING", 2);
        TRANSLATING = translateStatus3;
        TranslateStatus translateStatus4 = new TranslateStatus("TRANSLATED_SHOW", 3);
        TRANSLATED_SHOW = translateStatus4;
        TranslateStatus translateStatus5 = new TranslateStatus("TRANSLATED_HIDE", 4);
        TRANSLATED_HIDE = translateStatus5;
        TranslateStatus translateStatus6 = new TranslateStatus("TRANSLATE_ERROR", 5);
        TRANSLATE_ERROR = translateStatus6;
        TranslateStatus[] translateStatusArr = {translateStatus, translateStatus2, translateStatus3, translateStatus4, translateStatus5, translateStatus6};
        $VALUES = translateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(translateStatusArr);
    }

    public static TranslateStatus valueOf(String str) {
        return (TranslateStatus) Enum.valueOf(TranslateStatus.class, str);
    }

    public TranslateStatus(String str, int i) {
    }
}
