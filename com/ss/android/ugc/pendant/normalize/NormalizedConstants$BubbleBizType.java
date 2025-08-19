package com.ss.android.ugc.pendant.normalize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class NormalizedConstants$BubbleBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NormalizedConstants$BubbleBizType[] $VALUES;
    public static final NormalizedConstants$BubbleBizType DEFAULT;
    public final String type = "default";
    public final int priority = 100;

    public static EnumEntries<NormalizedConstants$BubbleBizType> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getType() {
        return this.type;
    }

    public static NormalizedConstants$BubbleBizType[] values() {
        return (NormalizedConstants$BubbleBizType[]) $VALUES.clone();
    }

    static {
        NormalizedConstants$BubbleBizType normalizedConstants$BubbleBizType = new NormalizedConstants$BubbleBizType();
        DEFAULT = normalizedConstants$BubbleBizType;
        NormalizedConstants$BubbleBizType[] normalizedConstants$BubbleBizTypeArr = {normalizedConstants$BubbleBizType};
        $VALUES = normalizedConstants$BubbleBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(normalizedConstants$BubbleBizTypeArr);
    }

    public static NormalizedConstants$BubbleBizType valueOf(String str) {
        return (NormalizedConstants$BubbleBizType) Enum.valueOf(NormalizedConstants$BubbleBizType.class, str);
    }
}
