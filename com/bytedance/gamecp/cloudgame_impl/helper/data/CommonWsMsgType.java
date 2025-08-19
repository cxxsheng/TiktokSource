package com.bytedance.gamecp.cloudgame_impl.helper.data;

import X.C12A6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CommonWsMsgType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommonWsMsgType[] $VALUES;
    public static final C12A6 Companion;
    public static final CommonWsMsgType MINORS_BLOCKED;
    public final int type = 1;

    public static EnumEntries<CommonWsMsgType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CommonWsMsgType[] values() {
        return (CommonWsMsgType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.12A6] */
    static {
        CommonWsMsgType commonWsMsgType = new CommonWsMsgType();
        MINORS_BLOCKED = commonWsMsgType;
        CommonWsMsgType[] commonWsMsgTypeArr = {commonWsMsgType};
        $VALUES = commonWsMsgTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commonWsMsgTypeArr);
        Companion = new Object() { // from class: X.12A6
        };
    }

    public static CommonWsMsgType valueOf(String str) {
        return (CommonWsMsgType) Enum.valueOf(CommonWsMsgType.class, str);
    }
}
