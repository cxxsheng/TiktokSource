package com.ss.android.ugc.aweme.kiwi.viewpager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class QDataChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QDataChangeType[] $VALUES;
    public static final QDataChangeType ADD;
    public static final QDataChangeType LOAD_LATEST;
    public static final QDataChangeType LOAD_MORE;
    public static final QDataChangeType REFRESH;
    public static final QDataChangeType REMOVE;
    public static final QDataChangeType SUBMIT_LIST;
    public static final QDataChangeType UPDATE;

    public static EnumEntries<QDataChangeType> getEntries() {
        return $ENTRIES;
    }

    public static QDataChangeType[] values() {
        return (QDataChangeType[]) $VALUES.clone();
    }

    static {
        QDataChangeType qDataChangeType = new QDataChangeType("ADD", 0);
        ADD = qDataChangeType;
        QDataChangeType qDataChangeType2 = new QDataChangeType("REMOVE", 1);
        REMOVE = qDataChangeType2;
        QDataChangeType qDataChangeType3 = new QDataChangeType("UPDATE", 2);
        UPDATE = qDataChangeType3;
        QDataChangeType qDataChangeType4 = new QDataChangeType("SUBMIT_LIST", 3);
        SUBMIT_LIST = qDataChangeType4;
        QDataChangeType qDataChangeType5 = new QDataChangeType("REFRESH", 4);
        REFRESH = qDataChangeType5;
        QDataChangeType qDataChangeType6 = new QDataChangeType("LOAD_MORE", 5);
        LOAD_MORE = qDataChangeType6;
        QDataChangeType qDataChangeType7 = new QDataChangeType("LOAD_LATEST", 6);
        LOAD_LATEST = qDataChangeType7;
        QDataChangeType[] qDataChangeTypeArr = {qDataChangeType, qDataChangeType2, qDataChangeType3, qDataChangeType4, qDataChangeType5, qDataChangeType6, qDataChangeType7};
        $VALUES = qDataChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qDataChangeTypeArr);
    }

    public static QDataChangeType valueOf(String str) {
        return (QDataChangeType) Enum.valueOf(QDataChangeType.class, str);
    }

    public QDataChangeType(String str, int i) {
    }
}
