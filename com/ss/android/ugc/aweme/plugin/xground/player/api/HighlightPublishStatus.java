package com.ss.android.ugc.aweme.plugin.xground.player.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class HighlightPublishStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HighlightPublishStatus[] $VALUES;
    public static final HighlightPublishStatus Canceled;
    public static final HighlightPublishStatus Failed;
    public static final HighlightPublishStatus Running;
    public static final HighlightPublishStatus Success;
    public final int flag;

    public static EnumEntries<HighlightPublishStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getFlag() {
        return this.flag;
    }

    public static HighlightPublishStatus[] values() {
        return (HighlightPublishStatus[]) $VALUES.clone();
    }

    static {
        HighlightPublishStatus highlightPublishStatus = new HighlightPublishStatus("Running", 0, 1);
        Running = highlightPublishStatus;
        HighlightPublishStatus highlightPublishStatus2 = new HighlightPublishStatus("Success", 1, 2);
        Success = highlightPublishStatus2;
        HighlightPublishStatus highlightPublishStatus3 = new HighlightPublishStatus("Failed", 2, 3);
        Failed = highlightPublishStatus3;
        HighlightPublishStatus highlightPublishStatus4 = new HighlightPublishStatus("Canceled", 3, 4);
        Canceled = highlightPublishStatus4;
        HighlightPublishStatus[] highlightPublishStatusArr = {highlightPublishStatus, highlightPublishStatus2, highlightPublishStatus3, highlightPublishStatus4};
        $VALUES = highlightPublishStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(highlightPublishStatusArr);
    }

    public static HighlightPublishStatus valueOf(String str) {
        return (HighlightPublishStatus) Enum.valueOf(HighlightPublishStatus.class, str);
    }

    public HighlightPublishStatus(String str, int i, int i2) {
        this.flag = i2;
    }
}
