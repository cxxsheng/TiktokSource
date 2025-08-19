package com.bytedance.livesdk.preview.merge;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class PreviewViewHolderStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewViewHolderStatus[] $VALUES;
    public static final PreviewViewHolderStatus INIT;
    public static final PreviewViewHolderStatus ON_BIND;
    public static final PreviewViewHolderStatus ON_PAUSE;
    public static final PreviewViewHolderStatus ON_SELECT;
    public static final PreviewViewHolderStatus UN_BIND;
    public static final PreviewViewHolderStatus UN_SELECT;

    public static EnumEntries<PreviewViewHolderStatus> getEntries() {
        return $ENTRIES;
    }

    public static PreviewViewHolderStatus[] values() {
        return (PreviewViewHolderStatus[]) $VALUES.clone();
    }

    static {
        PreviewViewHolderStatus previewViewHolderStatus = new PreviewViewHolderStatus("INIT", 0);
        INIT = previewViewHolderStatus;
        PreviewViewHolderStatus previewViewHolderStatus2 = new PreviewViewHolderStatus("ON_BIND", 1);
        ON_BIND = previewViewHolderStatus2;
        PreviewViewHolderStatus previewViewHolderStatus3 = new PreviewViewHolderStatus("ON_SELECT", 2);
        ON_SELECT = previewViewHolderStatus3;
        PreviewViewHolderStatus previewViewHolderStatus4 = new PreviewViewHolderStatus("ON_PAUSE", 3);
        ON_PAUSE = previewViewHolderStatus4;
        PreviewViewHolderStatus previewViewHolderStatus5 = new PreviewViewHolderStatus("UN_SELECT", 4);
        UN_SELECT = previewViewHolderStatus5;
        PreviewViewHolderStatus previewViewHolderStatus6 = new PreviewViewHolderStatus("UN_BIND", 5);
        UN_BIND = previewViewHolderStatus6;
        PreviewViewHolderStatus[] previewViewHolderStatusArr = {previewViewHolderStatus, previewViewHolderStatus2, previewViewHolderStatus3, previewViewHolderStatus4, previewViewHolderStatus5, previewViewHolderStatus6};
        $VALUES = previewViewHolderStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewViewHolderStatusArr);
    }

    public static PreviewViewHolderStatus valueOf(String str) {
        return (PreviewViewHolderStatus) Enum.valueOf(PreviewViewHolderStatus.class, str);
    }

    public PreviewViewHolderStatus(String str, int i) {
    }
}
