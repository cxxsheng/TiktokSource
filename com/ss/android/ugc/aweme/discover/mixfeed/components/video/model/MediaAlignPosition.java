package com.ss.android.ugc.aweme.discover.mixfeed.components.video.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MediaAlignPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaAlignPosition[] $VALUES;
    public static final MediaAlignPosition CENTER;
    public static final MediaAlignPosition LEFT;
    public static final MediaAlignPosition RIGHT;

    public static EnumEntries<MediaAlignPosition> getEntries() {
        return $ENTRIES;
    }

    public static MediaAlignPosition[] values() {
        return (MediaAlignPosition[]) $VALUES.clone();
    }

    static {
        MediaAlignPosition mediaAlignPosition = new MediaAlignPosition("LEFT", 0);
        LEFT = mediaAlignPosition;
        MediaAlignPosition mediaAlignPosition2 = new MediaAlignPosition("CENTER", 1);
        CENTER = mediaAlignPosition2;
        MediaAlignPosition mediaAlignPosition3 = new MediaAlignPosition("RIGHT", 2);
        RIGHT = mediaAlignPosition3;
        MediaAlignPosition[] mediaAlignPositionArr = {mediaAlignPosition, mediaAlignPosition2, mediaAlignPosition3};
        $VALUES = mediaAlignPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaAlignPositionArr);
    }

    public static MediaAlignPosition valueOf(String str) {
        return (MediaAlignPosition) Enum.valueOf(MediaAlignPosition.class, str);
    }

    public MediaAlignPosition(String str, int i) {
    }
}
