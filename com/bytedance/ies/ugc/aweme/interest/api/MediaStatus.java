package com.bytedance.ies.ugc.aweme.interest.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class MediaStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaStatus[] $VALUES;
    public static final MediaStatus Invalid;
    public static final MediaStatus Normal;
    public static final MediaStatus SelfVisible;

    public static EnumEntries<MediaStatus> getEntries() {
        return $ENTRIES;
    }

    public static MediaStatus[] values() {
        return (MediaStatus[]) $VALUES.clone();
    }

    static {
        MediaStatus mediaStatus = new MediaStatus("Normal", 0);
        Normal = mediaStatus;
        MediaStatus mediaStatus2 = new MediaStatus("SelfVisible", 1);
        SelfVisible = mediaStatus2;
        MediaStatus mediaStatus3 = new MediaStatus("Invalid", 2);
        Invalid = mediaStatus3;
        MediaStatus[] mediaStatusArr = {mediaStatus, mediaStatus2, mediaStatus3};
        $VALUES = mediaStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaStatusArr);
    }

    public static MediaStatus valueOf(String str) {
        return (MediaStatus) Enum.valueOf(MediaStatus.class, str);
    }

    public MediaStatus(String str, int i) {
    }
}
