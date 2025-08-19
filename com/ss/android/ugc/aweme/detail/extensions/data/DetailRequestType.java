package com.ss.android.ugc.aweme.detail.extensions.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class DetailRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetailRequestType[] $VALUES;
    public static final DetailRequestType LOAD_LATEST;
    public static final DetailRequestType LOAD_MORE;
    public static final DetailRequestType NONE;
    public static final DetailRequestType REFRESH;

    public static EnumEntries<DetailRequestType> getEntries() {
        return $ENTRIES;
    }

    public static DetailRequestType[] values() {
        return (DetailRequestType[]) $VALUES.clone();
    }

    static {
        DetailRequestType detailRequestType = new DetailRequestType("REFRESH", 0);
        REFRESH = detailRequestType;
        DetailRequestType detailRequestType2 = new DetailRequestType("LOAD_MORE", 1);
        LOAD_MORE = detailRequestType2;
        DetailRequestType detailRequestType3 = new DetailRequestType("LOAD_LATEST", 2);
        LOAD_LATEST = detailRequestType3;
        DetailRequestType detailRequestType4 = new DetailRequestType("NONE", 3);
        NONE = detailRequestType4;
        DetailRequestType[] detailRequestTypeArr = {detailRequestType, detailRequestType2, detailRequestType3, detailRequestType4};
        $VALUES = detailRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detailRequestTypeArr);
    }

    public static DetailRequestType valueOf(String str) {
        return (DetailRequestType) Enum.valueOf(DetailRequestType.class, str);
    }

    public DetailRequestType(String str, int i) {
    }
}
