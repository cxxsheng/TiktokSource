package com.ss.android.ugc.aweme.following.fans.notice;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FansToolsNoticeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FansToolsNoticeType[] $VALUES;
    public static final FansToolsNoticeType FlowUpdate;
    public static final FansToolsNoticeType NewFunc;
    public static final FansToolsNoticeType NoNotice;

    public static EnumEntries<FansToolsNoticeType> getEntries() {
        return $ENTRIES;
    }

    public static FansToolsNoticeType[] values() {
        return (FansToolsNoticeType[]) $VALUES.clone();
    }

    static {
        FansToolsNoticeType fansToolsNoticeType = new FansToolsNoticeType("NoNotice", 0);
        NoNotice = fansToolsNoticeType;
        FansToolsNoticeType fansToolsNoticeType2 = new FansToolsNoticeType("NewFunc", 1);
        NewFunc = fansToolsNoticeType2;
        FansToolsNoticeType fansToolsNoticeType3 = new FansToolsNoticeType("FlowUpdate", 2);
        FlowUpdate = fansToolsNoticeType3;
        FansToolsNoticeType[] fansToolsNoticeTypeArr = {fansToolsNoticeType, fansToolsNoticeType2, fansToolsNoticeType3};
        $VALUES = fansToolsNoticeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fansToolsNoticeTypeArr);
    }

    public static FansToolsNoticeType valueOf(String str) {
        return (FansToolsNoticeType) Enum.valueOf(FansToolsNoticeType.class, str);
    }

    public FansToolsNoticeType(String str, int i) {
    }
}
