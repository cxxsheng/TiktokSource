package com.ss.android.ugc.aweme.services.social.closefriends;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MomentPublishState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentPublishState[] $VALUES;
    public static final MomentPublishState IDLE = new MomentPublishState("IDLE", 0);
    public static final MomentPublishState PENDING = new MomentPublishState("PENDING", 1);
    public static final MomentPublishState RUNNING = new MomentPublishState("RUNNING", 2);
    public static final MomentPublishState SUCCESS = new MomentPublishState("SUCCESS", 3);
    public static final MomentPublishState FAIL = new MomentPublishState("FAIL", 4);

    public static final /* synthetic */ MomentPublishState[] $values() {
        return new MomentPublishState[]{IDLE, PENDING, RUNNING, SUCCESS, FAIL};
    }

    public static EnumEntries<MomentPublishState> getEntries() {
        return $ENTRIES;
    }

    public static MomentPublishState[] values() {
        return (MomentPublishState[]) $VALUES.clone();
    }

    static {
        MomentPublishState[] momentPublishStateArr$values = $values();
        $VALUES = momentPublishStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(momentPublishStateArr$values);
    }

    public static MomentPublishState valueOf(String str) {
        return (MomentPublishState) Enum.valueOf(MomentPublishState.class, str);
    }

    public MomentPublishState(String str, int i) {
    }
}
