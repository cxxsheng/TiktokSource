package com.ss.android.ugc.aweme.live.livepublish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class PublishType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishType[] $VALUES;
    public static final PublishType QRCODE;
    public static final PublishType SINGLE_LOCAL_IMAGE;
    public static final PublishType SINGLE_LOCAL_VIDEO;
    public static final PublishType SINGLE_QRCODE_IMAGE5;
    public static final PublishType SINGLE_SERVER_IMAGE;
    public static final PublishType SINGLE_SERVER_VIDEO;
    public static final PublishType UNKNOWN;
    public final int type;

    public static EnumEntries<PublishType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PublishType[] values() {
        return (PublishType[]) $VALUES.clone();
    }

    static {
        PublishType publishType = new PublishType("UNKNOWN", 0, 0);
        UNKNOWN = publishType;
        PublishType publishType2 = new PublishType("SINGLE_LOCAL_IMAGE", 1, 1);
        SINGLE_LOCAL_IMAGE = publishType2;
        PublishType publishType3 = new PublishType("SINGLE_LOCAL_VIDEO", 2, 2);
        SINGLE_LOCAL_VIDEO = publishType3;
        PublishType publishType4 = new PublishType("SINGLE_SERVER_IMAGE", 3, 3);
        SINGLE_SERVER_IMAGE = publishType4;
        PublishType publishType5 = new PublishType("SINGLE_SERVER_VIDEO", 4, 4);
        SINGLE_SERVER_VIDEO = publishType5;
        PublishType publishType6 = new PublishType("SINGLE_QRCODE_IMAGE5", 5, 5);
        SINGLE_QRCODE_IMAGE5 = publishType6;
        PublishType publishType7 = new PublishType("QRCODE", 6, 6);
        QRCODE = publishType7;
        PublishType[] publishTypeArr = {publishType, publishType2, publishType3, publishType4, publishType5, publishType6, publishType7};
        $VALUES = publishTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishTypeArr);
    }

    public static PublishType valueOf(String str) {
        return (PublishType) Enum.valueOf(PublishType.class, str);
    }

    public PublishType(String str, int i, int i2) {
        this.type = i2;
    }
}
