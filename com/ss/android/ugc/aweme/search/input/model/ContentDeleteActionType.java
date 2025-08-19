package com.ss.android.ugc.aweme.search.input.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class ContentDeleteActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContentDeleteActionType[] $VALUES;
    public static final ContentDeleteActionType IMAGE_UPLOAD;
    public static final ContentDeleteActionType KEYBOARD_CLOSE;
    public static final ContentDeleteActionType QUERY;
    public static final ContentDeleteActionType TIMEOUT;

    public static EnumEntries<ContentDeleteActionType> getEntries() {
        return $ENTRIES;
    }

    public static ContentDeleteActionType[] values() {
        return (ContentDeleteActionType[]) $VALUES.clone();
    }

    static {
        ContentDeleteActionType contentDeleteActionType = new ContentDeleteActionType("QUERY", 0);
        QUERY = contentDeleteActionType;
        ContentDeleteActionType contentDeleteActionType2 = new ContentDeleteActionType("TIMEOUT", 1);
        TIMEOUT = contentDeleteActionType2;
        ContentDeleteActionType contentDeleteActionType3 = new ContentDeleteActionType("IMAGE_UPLOAD", 2);
        IMAGE_UPLOAD = contentDeleteActionType3;
        ContentDeleteActionType contentDeleteActionType4 = new ContentDeleteActionType("KEYBOARD_CLOSE", 3);
        KEYBOARD_CLOSE = contentDeleteActionType4;
        ContentDeleteActionType[] contentDeleteActionTypeArr = {contentDeleteActionType, contentDeleteActionType2, contentDeleteActionType3, contentDeleteActionType4};
        $VALUES = contentDeleteActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(contentDeleteActionTypeArr);
    }

    public static ContentDeleteActionType valueOf(String str) {
        return (ContentDeleteActionType) Enum.valueOf(ContentDeleteActionType.class, str);
    }

    public ContentDeleteActionType(String str, int i) {
    }
}
