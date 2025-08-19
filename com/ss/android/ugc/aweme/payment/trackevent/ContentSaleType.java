package com.ss.android.ugc.aweme.payment.trackevent;

import com.coremedia.iso.boxes.FreeBox;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class ContentSaleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContentSaleType[] $VALUES;
    public static final ContentSaleType FREE;
    public static final ContentSaleType IAA;
    public static final ContentSaleType IAP;
    public static final ContentSaleType PLAY_AHEAD;
    public final String value;

    public static EnumEntries<ContentSaleType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ContentSaleType[] values() {
        return (ContentSaleType[]) $VALUES.clone();
    }

    static {
        ContentSaleType contentSaleType = new ContentSaleType("FREE", 0, FreeBox.TYPE);
        FREE = contentSaleType;
        ContentSaleType contentSaleType2 = new ContentSaleType("IAA", 1, "iaa");
        IAA = contentSaleType2;
        ContentSaleType contentSaleType3 = new ContentSaleType("IAP", 2, "iap");
        IAP = contentSaleType3;
        ContentSaleType contentSaleType4 = new ContentSaleType("PLAY_AHEAD", 3, "play_ahead");
        PLAY_AHEAD = contentSaleType4;
        ContentSaleType[] contentSaleTypeArr = {contentSaleType, contentSaleType2, contentSaleType3, contentSaleType4};
        $VALUES = contentSaleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(contentSaleTypeArr);
    }

    public static ContentSaleType valueOf(String str) {
        return (ContentSaleType) Enum.valueOf(ContentSaleType.class, str);
    }

    public ContentSaleType(String str, int i, String str2) {
        this.value = str2;
    }
}
