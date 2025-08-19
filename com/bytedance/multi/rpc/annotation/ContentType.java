package com.bytedance.multi.rpc.annotation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class ContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContentType[] $VALUES;
    public static final ContentType FORM;
    public static final ContentType JSON;
    public static final ContentType PB;
    public static final ContentType UNKNOWN;
    public final String type;

    public static EnumEntries<ContentType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ContentType[] values() {
        return (ContentType[]) $VALUES.clone();
    }

    static {
        ContentType contentType = new ContentType("UNKNOWN", 0, "unknown content type");
        UNKNOWN = contentType;
        ContentType contentType2 = new ContentType("JSON", 1, "application/json; charset=utf-8");
        JSON = contentType2;
        ContentType contentType3 = new ContentType("PB", 2, "application/x-protobuf");
        PB = contentType3;
        ContentType contentType4 = new ContentType("FORM", 3, "application/x-www-form-urlencoded; charset=UTF-8");
        FORM = contentType4;
        ContentType[] contentTypeArr = {contentType, contentType2, contentType3, contentType4};
        $VALUES = contentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(contentTypeArr);
    }

    public static ContentType valueOf(String str) {
        return (ContentType) Enum.valueOf(ContentType.class, str);
    }

    public ContentType(String str, int i, String str2) {
        this.type = str2;
    }
}
