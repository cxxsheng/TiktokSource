package com.ss.android.ugc.aweme.socialnotice.view.transmit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class NoticeDelegateActionTransmitType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoticeDelegateActionTransmitType[] $VALUES;
    public static final NoticeDelegateActionTransmitType AT;
    public static final NoticeDelegateActionTransmitType COMMENT;
    public static final NoticeDelegateActionTransmitType DEFAULT;
    public static final NoticeDelegateActionTransmitType FORWARD;
    public static final NoticeDelegateActionTransmitType LIKE;
    public static final NoticeDelegateActionTransmitType MERGECOMMENT;
    public static final NoticeDelegateActionTransmitType VOTE;

    public static EnumEntries<NoticeDelegateActionTransmitType> getEntries() {
        return $ENTRIES;
    }

    public static NoticeDelegateActionTransmitType[] values() {
        return (NoticeDelegateActionTransmitType[]) $VALUES.clone();
    }

    static {
        NoticeDelegateActionTransmitType noticeDelegateActionTransmitType = new NoticeDelegateActionTransmitType("DEFAULT", 0);
        DEFAULT = noticeDelegateActionTransmitType;
        NoticeDelegateActionTransmitType noticeDelegateActionTransmitType2 = new NoticeDelegateActionTransmitType("LIKE", 1);
        LIKE = noticeDelegateActionTransmitType2;
        NoticeDelegateActionTransmitType noticeDelegateActionTransmitType3 = new NoticeDelegateActionTransmitType("AT", 2);
        AT = noticeDelegateActionTransmitType3;
        NoticeDelegateActionTransmitType noticeDelegateActionTransmitType4 = new NoticeDelegateActionTransmitType("COMMENT", 3);
        COMMENT = noticeDelegateActionTransmitType4;
        NoticeDelegateActionTransmitType noticeDelegateActionTransmitType5 = new NoticeDelegateActionTransmitType("MERGECOMMENT", 4);
        MERGECOMMENT = noticeDelegateActionTransmitType5;
        NoticeDelegateActionTransmitType noticeDelegateActionTransmitType6 = new NoticeDelegateActionTransmitType("VOTE", 5);
        VOTE = noticeDelegateActionTransmitType6;
        NoticeDelegateActionTransmitType noticeDelegateActionTransmitType7 = new NoticeDelegateActionTransmitType("FORWARD", 6);
        FORWARD = noticeDelegateActionTransmitType7;
        NoticeDelegateActionTransmitType[] noticeDelegateActionTransmitTypeArr = {noticeDelegateActionTransmitType, noticeDelegateActionTransmitType2, noticeDelegateActionTransmitType3, noticeDelegateActionTransmitType4, noticeDelegateActionTransmitType5, noticeDelegateActionTransmitType6, noticeDelegateActionTransmitType7};
        $VALUES = noticeDelegateActionTransmitTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noticeDelegateActionTransmitTypeArr);
    }

    public static NoticeDelegateActionTransmitType valueOf(String str) {
        return (NoticeDelegateActionTransmitType) Enum.valueOf(NoticeDelegateActionTransmitType.class, str);
    }

    public NoticeDelegateActionTransmitType(String str, int i) {
    }
}
