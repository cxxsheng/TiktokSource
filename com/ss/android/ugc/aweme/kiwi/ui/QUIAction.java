package com.ss.android.ugc.aweme.kiwi.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class QUIAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QUIAction[] $VALUES;
    public static final QUIAction HIDE;
    public static final QUIAction NONE;
    public static final QUIAction REPLACE;
    public static final QUIAction SHOW;

    public static EnumEntries<QUIAction> getEntries() {
        return $ENTRIES;
    }

    public static QUIAction[] values() {
        return (QUIAction[]) $VALUES.clone();
    }

    static {
        QUIAction qUIAction = new QUIAction("NONE", 0);
        NONE = qUIAction;
        QUIAction qUIAction2 = new QUIAction("HIDE", 1);
        HIDE = qUIAction2;
        QUIAction qUIAction3 = new QUIAction("SHOW", 2);
        SHOW = qUIAction3;
        QUIAction qUIAction4 = new QUIAction("REPLACE", 3);
        REPLACE = qUIAction4;
        QUIAction[] qUIActionArr = {qUIAction, qUIAction2, qUIAction3, qUIAction4};
        $VALUES = qUIActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qUIActionArr);
    }

    public static QUIAction valueOf(String str) {
        return (QUIAction) Enum.valueOf(QUIAction.class, str);
    }

    public QUIAction(String str, int i) {
    }
}
