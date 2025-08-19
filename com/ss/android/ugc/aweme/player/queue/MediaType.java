package com.ss.android.ugc.aweme.player.queue;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class MediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaType[] $VALUES;
    public static final MediaType AUDIO;
    public static final MediaType DEFAULT;
    public static final MediaType PICTURE;
    public static final MediaType VIDEO;
    public final String value;

    public static EnumEntries<MediaType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MediaType[] values() {
        return (MediaType[]) $VALUES.clone();
    }

    static {
        MediaType mediaType = new MediaType("DEFAULT", 0, "default");
        DEFAULT = mediaType;
        MediaType mediaType2 = new MediaType("AUDIO", 1, "audio");
        AUDIO = mediaType2;
        MediaType mediaType3 = new MediaType("VIDEO", 2, UGCMonitor.TYPE_VIDEO);
        VIDEO = mediaType3;
        MediaType mediaType4 = new MediaType("PICTURE", 3, "picture");
        PICTURE = mediaType4;
        MediaType[] mediaTypeArr = {mediaType, mediaType2, mediaType3, mediaType4};
        $VALUES = mediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaTypeArr);
    }

    public static MediaType valueOf(String str) {
        return (MediaType) Enum.valueOf(MediaType.class, str);
    }

    public MediaType(String str, int i, String str2) {
        this.value = str2;
    }
}
