package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes28.dex */
public final class FeedAdsPaymentTrackUtil {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ContentType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ContentType[] $VALUES;
        public static final ContentType LVIDEO;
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
            ContentType contentType = new ContentType("SERIES", 0, "playlet");
            SERIES = contentType;
            ContentType contentType2 = new ContentType("MIX", 1, "compilation");
            MIX = contentType2;
            ContentType contentType3 = new ContentType("LVIDEO", 2, "long_video");
            LVIDEO = contentType3;
            ContentType[] contentTypeArr = {contentType, contentType2, contentType3};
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
}
