package com.ss.android.ugc.aweme.im.format.rips.topbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AvatarStateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatarStateStatus[] $VALUES;
    public static final AvatarStateStatus FINISHED;
    public static final AvatarStateStatus IN_PROGRESS;
    public static final AvatarStateStatus NOT_STARTED;
    public static final AvatarStateStatus UNKNOWN;
    public final int code;

    public static EnumEntries<AvatarStateStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static AvatarStateStatus[] values() {
        return (AvatarStateStatus[]) $VALUES.clone();
    }

    static {
        AvatarStateStatus avatarStateStatus = new AvatarStateStatus("UNKNOWN", 0, 0);
        UNKNOWN = avatarStateStatus;
        AvatarStateStatus avatarStateStatus2 = new AvatarStateStatus("NOT_STARTED", 1, 1);
        NOT_STARTED = avatarStateStatus2;
        AvatarStateStatus avatarStateStatus3 = new AvatarStateStatus("IN_PROGRESS", 2, 2);
        IN_PROGRESS = avatarStateStatus3;
        AvatarStateStatus avatarStateStatus4 = new AvatarStateStatus("FINISHED", 3, 3);
        FINISHED = avatarStateStatus4;
        AvatarStateStatus[] avatarStateStatusArr = {avatarStateStatus, avatarStateStatus2, avatarStateStatus3, avatarStateStatus4};
        $VALUES = avatarStateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(avatarStateStatusArr);
    }

    public static AvatarStateStatus valueOf(String str) {
        return (AvatarStateStatus) Enum.valueOf(AvatarStateStatus.class, str);
    }

    public AvatarStateStatus(String str, int i, int i2) {
        this.code = i2;
    }
}
