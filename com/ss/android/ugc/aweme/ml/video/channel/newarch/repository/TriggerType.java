package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class TriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerType[] $VALUES;
    public static final TriggerType FooterShow;
    public static final TriggerType LoadMore;

    public static EnumEntries<TriggerType> getEntries() {
        return $ENTRIES;
    }

    public static TriggerType[] values() {
        return (TriggerType[]) $VALUES.clone();
    }

    static {
        TriggerType triggerType = new TriggerType("LoadMore", 0);
        LoadMore = triggerType;
        TriggerType triggerType2 = new TriggerType("FooterShow", 1);
        FooterShow = triggerType2;
        TriggerType[] triggerTypeArr = {triggerType, triggerType2};
        $VALUES = triggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerTypeArr);
    }

    public static TriggerType valueOf(String str) {
        return (TriggerType) Enum.valueOf(TriggerType.class, str);
    }

    public TriggerType(String str, int i) {
    }
}
