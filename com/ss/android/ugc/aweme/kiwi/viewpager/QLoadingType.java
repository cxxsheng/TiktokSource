package com.ss.android.ugc.aweme.kiwi.viewpager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class QLoadingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QLoadingType[] $VALUES;
    public static final QLoadingType LOAD_LATEST;
    public static final QLoadingType LOAD_MORE;
    public static final QLoadingType REFRESH;

    public static EnumEntries<QLoadingType> getEntries() {
        return $ENTRIES;
    }

    public static QLoadingType[] values() {
        return (QLoadingType[]) $VALUES.clone();
    }

    static {
        QLoadingType qLoadingType = new QLoadingType("REFRESH", 0);
        REFRESH = qLoadingType;
        QLoadingType qLoadingType2 = new QLoadingType("LOAD_MORE", 1);
        LOAD_MORE = qLoadingType2;
        QLoadingType qLoadingType3 = new QLoadingType("LOAD_LATEST", 2);
        LOAD_LATEST = qLoadingType3;
        QLoadingType[] qLoadingTypeArr = {qLoadingType, qLoadingType2, qLoadingType3};
        $VALUES = qLoadingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qLoadingTypeArr);
    }

    public static QLoadingType valueOf(String str) {
        return (QLoadingType) Enum.valueOf(QLoadingType.class, str);
    }

    public QLoadingType(String str, int i) {
    }
}
