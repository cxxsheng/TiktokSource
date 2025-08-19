package com.ss.ugc.aweme.creative;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ShareContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareContentType[] $VALUES;
    public static final ShareContentType IMAGE;
    public static final ShareContentType VIDEO;
    public final int value;

    public static EnumEntries<ShareContentType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ShareContentType[] values() {
        return (ShareContentType[]) $VALUES.clone();
    }

    static {
        ShareContentType shareContentType = new ShareContentType("IMAGE", 0, 1);
        IMAGE = shareContentType;
        ShareContentType shareContentType2 = new ShareContentType("VIDEO", 1, 2);
        VIDEO = shareContentType2;
        ShareContentType[] shareContentTypeArr = {shareContentType, shareContentType2};
        $VALUES = shareContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareContentTypeArr);
    }

    public static ShareContentType valueOf(String str) {
        return (ShareContentType) Enum.valueOf(ShareContentType.class, str);
    }

    public ShareContentType(String str, int i, int i2) {
        this.value = i2;
    }
}
