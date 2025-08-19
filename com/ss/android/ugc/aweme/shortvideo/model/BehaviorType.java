package com.ss.android.ugc.aweme.shortvideo.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class BehaviorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BehaviorType[] $VALUES;
    public final String simpleName;
    public static final BehaviorType START = new BehaviorType("START", 0, "ST");
    public static final BehaviorType SUCCESS = new BehaviorType("SUCCESS", 1, "SU");
    public static final BehaviorType FAILED = new BehaviorType("FAILED", 2, "FA");
    public static final BehaviorType CANCEL = new BehaviorType("CANCEL", 3, "CC");
    public static final BehaviorType EVENT = new BehaviorType("EVENT", 4, "EV");

    public static final /* synthetic */ BehaviorType[] $values() {
        return new BehaviorType[]{START, SUCCESS, FAILED, CANCEL, EVENT};
    }

    public static EnumEntries<BehaviorType> getEntries() {
        return $ENTRIES;
    }

    public final String getSimpleName() {
        return this.simpleName;
    }

    public static BehaviorType[] values() {
        return (BehaviorType[]) $VALUES.clone();
    }

    static {
        BehaviorType[] behaviorTypeArr$values = $values();
        $VALUES = behaviorTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(behaviorTypeArr$values);
    }

    public static BehaviorType valueOf(String str) {
        return (BehaviorType) Enum.valueOf(BehaviorType.class, str);
    }

    public BehaviorType(String str, int i, String str2) {
        this.simpleName = str2;
    }
}
