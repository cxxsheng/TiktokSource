package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class MediaTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaTypeEnum[] $VALUES;
    public static final MediaTypeEnum TYPE_IMAGE;
    public static final MediaTypeEnum TYPE_VIDEO;
    public final int type;

    public static EnumEntries<MediaTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static MediaTypeEnum[] values() {
        return (MediaTypeEnum[]) $VALUES.clone();
    }

    static {
        MediaTypeEnum mediaTypeEnum = new MediaTypeEnum("TYPE_IMAGE", 0, 0);
        TYPE_IMAGE = mediaTypeEnum;
        MediaTypeEnum mediaTypeEnum2 = new MediaTypeEnum("TYPE_VIDEO", 1, 1);
        TYPE_VIDEO = mediaTypeEnum2;
        MediaTypeEnum[] mediaTypeEnumArr = {mediaTypeEnum, mediaTypeEnum2};
        $VALUES = mediaTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaTypeEnumArr);
    }

    public static MediaTypeEnum valueOf(String str) {
        return (MediaTypeEnum) Enum.valueOf(MediaTypeEnum.class, str);
    }

    public MediaTypeEnum(String str, int i, int i2) {
        this.type = i2;
    }
}
