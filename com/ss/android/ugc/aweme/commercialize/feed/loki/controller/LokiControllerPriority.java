package com.ss.android.ugc.aweme.commercialize.feed.loki.controller;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class LokiControllerPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LokiControllerPriority[] $VALUES;
    public static final LokiControllerPriority DEFAULT_PRIORITY;
    public static final LokiControllerPriority FEED_VIDEO_CONTROLLER_PRIORITY;
    public final int value;

    public static EnumEntries<LokiControllerPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LokiControllerPriority[] values() {
        return (LokiControllerPriority[]) $VALUES.clone();
    }

    static {
        LokiControllerPriority lokiControllerPriority = new LokiControllerPriority("DEFAULT_PRIORITY", 0, 1);
        DEFAULT_PRIORITY = lokiControllerPriority;
        LokiControllerPriority lokiControllerPriority2 = new LokiControllerPriority("FEED_VIDEO_CONTROLLER_PRIORITY", 1, 2);
        FEED_VIDEO_CONTROLLER_PRIORITY = lokiControllerPriority2;
        LokiControllerPriority[] lokiControllerPriorityArr = {lokiControllerPriority, lokiControllerPriority2};
        $VALUES = lokiControllerPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lokiControllerPriorityArr);
    }

    public static LokiControllerPriority valueOf(String str) {
        return (LokiControllerPriority) Enum.valueOf(LokiControllerPriority.class, str);
    }

    public LokiControllerPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
