package com.ss.android.ugc.aweme.services.social.closefriends;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class MomentPublishEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentPublishEventType[] $VALUES;
    public static final MomentPublishEventType PENDING = new MomentPublishEventType("PENDING", 0);
    public static final MomentPublishEventType ACTIVE = new MomentPublishEventType("ACTIVE", 1);
    public static final MomentPublishEventType SUCCESS = new MomentPublishEventType("SUCCESS", 2);
    public static final MomentPublishEventType FAIL = new MomentPublishEventType("FAIL", 3);
    public static final MomentPublishEventType CANCEL = new MomentPublishEventType("CANCEL", 4);

    public static final /* synthetic */ MomentPublishEventType[] $values() {
        return new MomentPublishEventType[]{PENDING, ACTIVE, SUCCESS, FAIL, CANCEL};
    }

    public static EnumEntries<MomentPublishEventType> getEntries() {
        return $ENTRIES;
    }

    public static MomentPublishEventType[] values() {
        return (MomentPublishEventType[]) $VALUES.clone();
    }

    static {
        MomentPublishEventType[] momentPublishEventTypeArr$values = $values();
        $VALUES = momentPublishEventTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(momentPublishEventTypeArr$values);
    }

    public static MomentPublishEventType valueOf(String str) {
        return (MomentPublishEventType) Enum.valueOf(MomentPublishEventType.class, str);
    }

    public MomentPublishEventType(String str, int i) {
    }
}
