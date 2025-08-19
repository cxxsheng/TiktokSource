package com.bytedance.creativex.mediaimport.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MediaSubType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaSubType[] $VALUES;
    public static final MediaSubType LIVE_PHOTO;
    public static final MediaSubType NONE;
    public final int value;

    public static EnumEntries<MediaSubType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MediaSubType[] values() {
        return (MediaSubType[]) $VALUES.clone();
    }

    static {
        MediaSubType mediaSubType = new MediaSubType("NONE", 0, -1);
        NONE = mediaSubType;
        MediaSubType mediaSubType2 = new MediaSubType("LIVE_PHOTO", 1, 0);
        LIVE_PHOTO = mediaSubType2;
        MediaSubType[] mediaSubTypeArr = {mediaSubType, mediaSubType2};
        $VALUES = mediaSubTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaSubTypeArr);
    }

    public static MediaSubType valueOf(String str) {
        return (MediaSubType) Enum.valueOf(MediaSubType.class, str);
    }

    public MediaSubType(String str, int i, int i2) {
        this.value = i2;
    }
}
