package com.ss.android.ugc.aweme.flashmob.detail;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class FlashMobCollectStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlashMobCollectStatus[] $VALUES;
    public static final FlashMobCollectStatus COLLECTED;
    public static final FlashMobCollectStatus DEFAULT;
    public static final FlashMobCollectStatus NOT_COLLECTED;
    public final int status;

    public static EnumEntries<FlashMobCollectStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static FlashMobCollectStatus[] values() {
        return (FlashMobCollectStatus[]) $VALUES.clone();
    }

    static {
        FlashMobCollectStatus flashMobCollectStatus = new FlashMobCollectStatus("DEFAULT", 0, 0);
        DEFAULT = flashMobCollectStatus;
        FlashMobCollectStatus flashMobCollectStatus2 = new FlashMobCollectStatus("COLLECTED", 1, 1);
        COLLECTED = flashMobCollectStatus2;
        FlashMobCollectStatus flashMobCollectStatus3 = new FlashMobCollectStatus("NOT_COLLECTED", 2, 2);
        NOT_COLLECTED = flashMobCollectStatus3;
        FlashMobCollectStatus[] flashMobCollectStatusArr = {flashMobCollectStatus, flashMobCollectStatus2, flashMobCollectStatus3};
        $VALUES = flashMobCollectStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flashMobCollectStatusArr);
    }

    public static FlashMobCollectStatus valueOf(String str) {
        return (FlashMobCollectStatus) Enum.valueOf(FlashMobCollectStatus.class, str);
    }

    public FlashMobCollectStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
