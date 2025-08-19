package com.ss.android.ugc.aweme.services.camera;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class PublishMediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishMediaType[] $VALUES;
    public static final PublishMediaType CONTENT_TYPE_NORMAL = new PublishMediaType("CONTENT_TYPE_NORMAL", 0);
    public static final PublishMediaType CONTENT_TYPE_SHOOT_PICTURE = new PublishMediaType("CONTENT_TYPE_SHOOT_PICTURE", 1);
    public static final PublishMediaType CONTENT_TYPE_UPLOAD_SINGLE_PICTURE = new PublishMediaType("CONTENT_TYPE_UPLOAD_SINGLE_PICTURE", 2);
    public static final PublishMediaType CONTENT_TYPE_BRUSH_PICTURE = new PublishMediaType("CONTENT_TYPE_BRUSH_PICTURE", 3);
    public static final PublishMediaType CONTENT_TYPE_TEXT = new PublishMediaType("CONTENT_TYPE_TEXT", 4);
    public static final PublishMediaType CONTENT_TYPE_LOCATION = new PublishMediaType("CONTENT_TYPE_LOCATION", 5);
    public static final PublishMediaType CONTENT_TYPE_RANDOM_PICTURE = new PublishMediaType("CONTENT_TYPE_RANDOM_PICTURE", 6);

    public static final /* synthetic */ PublishMediaType[] $values() {
        return new PublishMediaType[]{CONTENT_TYPE_NORMAL, CONTENT_TYPE_SHOOT_PICTURE, CONTENT_TYPE_UPLOAD_SINGLE_PICTURE, CONTENT_TYPE_BRUSH_PICTURE, CONTENT_TYPE_TEXT, CONTENT_TYPE_LOCATION, CONTENT_TYPE_RANDOM_PICTURE};
    }

    public static EnumEntries<PublishMediaType> getEntries() {
        return $ENTRIES;
    }

    public static PublishMediaType[] values() {
        return (PublishMediaType[]) $VALUES.clone();
    }

    static {
        PublishMediaType[] publishMediaTypeArr$values = $values();
        $VALUES = publishMediaTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(publishMediaTypeArr$values);
    }

    public static PublishMediaType valueOf(String str) {
        return (PublishMediaType) Enum.valueOf(PublishMediaType.class, str);
    }

    public PublishMediaType(String str, int i) {
    }
}
