package com.ss.android.ugc.aweme.live.goodsshelves.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RetryMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RetryMode[] $VALUES;
    public static final RetryMode FUSE;
    public static final RetryMode NORMAL;
    public final long times;

    public static EnumEntries<RetryMode> getEntries() {
        return $ENTRIES;
    }

    public final long getTimes() {
        return this.times;
    }

    public static RetryMode[] values() {
        return (RetryMode[]) $VALUES.clone();
    }

    static {
        RetryMode retryMode = new RetryMode("NORMAL", 0, 2L);
        NORMAL = retryMode;
        RetryMode retryMode2 = new RetryMode("FUSE", 1, 0L);
        FUSE = retryMode2;
        RetryMode[] retryModeArr = {retryMode, retryMode2};
        $VALUES = retryModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(retryModeArr);
    }

    public static RetryMode valueOf(String str) {
        return (RetryMode) Enum.valueOf(RetryMode.class, str);
    }

    public RetryMode(String str, int i, long j) {
        this.times = j;
    }
}
