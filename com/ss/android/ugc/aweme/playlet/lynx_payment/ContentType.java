package com.ss.android.ugc.aweme.playlet.lynx_payment;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class ContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContentType[] $VALUES;
    public static final ContentType MIX;
    public static final ContentType SERIES;
    public final String value;

    public static EnumEntries<ContentType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ContentType[] values() {
        return (ContentType[]) $VALUES.clone();
    }

    static {
        ContentType contentType = new ContentType("MIX", 0, ProfileManager.VERSION);
        MIX = contentType;
        ContentType contentType2 = new ContentType("SERIES", 1, "2");
        SERIES = contentType2;
        ContentType[] contentTypeArr = {contentType, contentType2};
        $VALUES = contentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(contentTypeArr);
    }

    public static ContentType valueOf(String str) {
        return (ContentType) Enum.valueOf(ContentType.class, str);
    }

    public ContentType(String str, int i, String str2) {
        this.value = str2;
    }
}
