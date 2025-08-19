package com.bytedance.livesdk.preview.activities;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreviewViewShowingStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewViewShowingStatus[] $VALUES;
    public static final PreviewViewShowingStatus NOT_SHOW;
    public static final PreviewViewShowingStatus SHOWED;
    public static final PreviewViewShowingStatus SHOWING;

    public static EnumEntries<PreviewViewShowingStatus> getEntries() {
        return $ENTRIES;
    }

    public static PreviewViewShowingStatus[] values() {
        return (PreviewViewShowingStatus[]) $VALUES.clone();
    }

    static {
        PreviewViewShowingStatus previewViewShowingStatus = new PreviewViewShowingStatus("NOT_SHOW", 0);
        NOT_SHOW = previewViewShowingStatus;
        PreviewViewShowingStatus previewViewShowingStatus2 = new PreviewViewShowingStatus("SHOWING", 1);
        SHOWING = previewViewShowingStatus2;
        PreviewViewShowingStatus previewViewShowingStatus3 = new PreviewViewShowingStatus("SHOWED", 2);
        SHOWED = previewViewShowingStatus3;
        PreviewViewShowingStatus[] previewViewShowingStatusArr = {previewViewShowingStatus, previewViewShowingStatus2, previewViewShowingStatus3};
        $VALUES = previewViewShowingStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewViewShowingStatusArr);
    }

    public static PreviewViewShowingStatus valueOf(String str) {
        return (PreviewViewShowingStatus) Enum.valueOf(PreviewViewShowingStatus.class, str);
    }

    public PreviewViewShowingStatus(String str, int i) {
    }
}
