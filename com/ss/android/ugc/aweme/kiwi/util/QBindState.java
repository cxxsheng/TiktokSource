package com.ss.android.ugc.aweme.kiwi.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class QBindState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QBindState[] $VALUES;
    public static final QBindState ASYNC_BIND;
    public static final QBindState ASYNC_UNBIND;
    public static final QBindState SYNC_BIND;
    public static final QBindState SYNC_UNBIND;
    public final String desc;

    public static EnumEntries<QBindState> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static QBindState[] values() {
        return (QBindState[]) $VALUES.clone();
    }

    static {
        QBindState qBindState = new QBindState("SYNC_BIND", 0, "syncBind");
        SYNC_BIND = qBindState;
        QBindState qBindState2 = new QBindState("ASYNC_BIND", 1, "asyncBind");
        ASYNC_BIND = qBindState2;
        QBindState qBindState3 = new QBindState("SYNC_UNBIND", 2, "syncUnbind");
        SYNC_UNBIND = qBindState3;
        QBindState qBindState4 = new QBindState("ASYNC_UNBIND", 3, "asyncUnbind");
        ASYNC_UNBIND = qBindState4;
        QBindState[] qBindStateArr = {qBindState, qBindState2, qBindState3, qBindState4};
        $VALUES = qBindStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qBindStateArr);
    }

    public static QBindState valueOf(String str) {
        return (QBindState) Enum.valueOf(QBindState.class, str);
    }

    public QBindState(String str, int i, String str2) {
        this.desc = str2;
    }
}
