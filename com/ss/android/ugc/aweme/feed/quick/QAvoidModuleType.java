package com.ss.android.ugc.aweme.feed.quick;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class QAvoidModuleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QAvoidModuleType[] $VALUES;
    public static final QAvoidModuleType Component;
    public static final QAvoidModuleType Container;

    public static EnumEntries<QAvoidModuleType> getEntries() {
        return $ENTRIES;
    }

    public static QAvoidModuleType[] values() {
        return (QAvoidModuleType[]) $VALUES.clone();
    }

    static {
        QAvoidModuleType qAvoidModuleType = new QAvoidModuleType("Container", 0);
        Container = qAvoidModuleType;
        QAvoidModuleType qAvoidModuleType2 = new QAvoidModuleType("Component", 1);
        Component = qAvoidModuleType2;
        QAvoidModuleType[] qAvoidModuleTypeArr = {qAvoidModuleType, qAvoidModuleType2};
        $VALUES = qAvoidModuleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qAvoidModuleTypeArr);
    }

    public static QAvoidModuleType valueOf(String str) {
        return (QAvoidModuleType) Enum.valueOf(QAvoidModuleType.class, str);
    }

    public QAvoidModuleType(String str, int i) {
    }
}
