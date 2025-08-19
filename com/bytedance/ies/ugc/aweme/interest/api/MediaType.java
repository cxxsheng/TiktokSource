package com.bytedance.ies.ugc.aweme.interest.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class MediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaType[] $VALUES;
    public static final MediaType PHOTO;
    public static final MediaType VIDEO;
    public final int value;

    public static EnumEntries<MediaType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MediaType[] values() {
        return (MediaType[]) $VALUES.clone();
    }

    static {
        MediaType mediaType = new MediaType("PHOTO", 0, 1);
        PHOTO = mediaType;
        MediaType mediaType2 = new MediaType("VIDEO", 1, 2);
        VIDEO = mediaType2;
        MediaType[] mediaTypeArr = {mediaType, mediaType2};
        $VALUES = mediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaTypeArr);
    }

    public static MediaType valueOf(String str) {
        return (MediaType) Enum.valueOf(MediaType.class, str);
    }

    public MediaType(String str, int i, int i2) {
        this.value = i2;
    }
}
