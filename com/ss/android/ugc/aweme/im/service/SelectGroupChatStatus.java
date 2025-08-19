package com.ss.android.ugc.aweme.im.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class SelectGroupChatStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectGroupChatStatus[] $VALUES;
    public static final SelectGroupChatStatus CANCEL;
    public static final SelectGroupChatStatus CREATE;
    public static final SelectGroupChatStatus F2F_CREATE;
    public static final SelectGroupChatStatus PSW_CREATE;
    public static final SelectGroupChatStatus QQ_CREATE;
    public static final SelectGroupChatStatus SELECT;
    public static final SelectGroupChatStatus WECHAT_CREATE;
    public final int value;

    public static EnumEntries<SelectGroupChatStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SelectGroupChatStatus[] values() {
        return (SelectGroupChatStatus[]) $VALUES.clone();
    }

    static {
        SelectGroupChatStatus selectGroupChatStatus = new SelectGroupChatStatus("CREATE", 0, 0);
        CREATE = selectGroupChatStatus;
        SelectGroupChatStatus selectGroupChatStatus2 = new SelectGroupChatStatus("SELECT", 1, 1);
        SELECT = selectGroupChatStatus2;
        SelectGroupChatStatus selectGroupChatStatus3 = new SelectGroupChatStatus("F2F_CREATE", 2, 2);
        F2F_CREATE = selectGroupChatStatus3;
        SelectGroupChatStatus selectGroupChatStatus4 = new SelectGroupChatStatus("WECHAT_CREATE", 3, 3);
        WECHAT_CREATE = selectGroupChatStatus4;
        SelectGroupChatStatus selectGroupChatStatus5 = new SelectGroupChatStatus("QQ_CREATE", 4, 4);
        QQ_CREATE = selectGroupChatStatus5;
        SelectGroupChatStatus selectGroupChatStatus6 = new SelectGroupChatStatus("PSW_CREATE", 5, 5);
        PSW_CREATE = selectGroupChatStatus6;
        SelectGroupChatStatus selectGroupChatStatus7 = new SelectGroupChatStatus("CANCEL", 6, 6);
        CANCEL = selectGroupChatStatus7;
        SelectGroupChatStatus[] selectGroupChatStatusArr = {selectGroupChatStatus, selectGroupChatStatus2, selectGroupChatStatus3, selectGroupChatStatus4, selectGroupChatStatus5, selectGroupChatStatus6, selectGroupChatStatus7};
        $VALUES = selectGroupChatStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectGroupChatStatusArr);
    }

    public static SelectGroupChatStatus valueOf(String str) {
        return (SelectGroupChatStatus) Enum.valueOf(SelectGroupChatStatus.class, str);
    }

    public SelectGroupChatStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
