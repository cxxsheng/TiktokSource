package com.ss.android.ugc.aweme.feed.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AdClassifyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdClassifyType[] $VALUES;
    public static final AdClassifyType QianChuan;
    public final int classifyId = 1;

    public static EnumEntries<AdClassifyType> getEntries() {
        return $ENTRIES;
    }

    public final int getClassifyId() {
        return this.classifyId;
    }

    public static AdClassifyType[] values() {
        return (AdClassifyType[]) $VALUES.clone();
    }

    static {
        AdClassifyType adClassifyType = new AdClassifyType();
        QianChuan = adClassifyType;
        AdClassifyType[] adClassifyTypeArr = {adClassifyType};
        $VALUES = adClassifyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adClassifyTypeArr);
    }

    public static AdClassifyType valueOf(String str) {
        return (AdClassifyType) Enum.valueOf(AdClassifyType.class, str);
    }
}
