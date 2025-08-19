package com.ss.android.ugc.aweme.innerpush.api.request;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class InnerPushIgnoreCheckSituations {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InnerPushIgnoreCheckSituations[] $VALUES;
    public static final InnerPushIgnoreCheckSituations LIVING = new InnerPushIgnoreCheckSituations("LIVING", 0);
    public static final InnerPushIgnoreCheckSituations MESSAGE = new InnerPushIgnoreCheckSituations("MESSAGE", 1);
    public static final InnerPushIgnoreCheckSituations LIVING_ALL = new InnerPushIgnoreCheckSituations("LIVING_ALL", 2);
    public static final InnerPushIgnoreCheckSituations MESSAGE_ONLY = new InnerPushIgnoreCheckSituations("MESSAGE_ONLY", 3);

    public static final /* synthetic */ InnerPushIgnoreCheckSituations[] $values() {
        return new InnerPushIgnoreCheckSituations[]{LIVING, MESSAGE, LIVING_ALL, MESSAGE_ONLY};
    }

    public static EnumEntries<InnerPushIgnoreCheckSituations> getEntries() {
        return $ENTRIES;
    }

    public static InnerPushIgnoreCheckSituations[] values() {
        return (InnerPushIgnoreCheckSituations[]) $VALUES.clone();
    }

    static {
        InnerPushIgnoreCheckSituations[] innerPushIgnoreCheckSituationsArr$values = $values();
        $VALUES = innerPushIgnoreCheckSituationsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(innerPushIgnoreCheckSituationsArr$values);
    }

    public static InnerPushIgnoreCheckSituations valueOf(String str) {
        return (InnerPushIgnoreCheckSituations) Enum.valueOf(InnerPushIgnoreCheckSituations.class, str);
    }

    public InnerPushIgnoreCheckSituations(String str, int i) {
    }
}
