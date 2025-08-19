package com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ShareType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareType[] $VALUES;
    public static final ShareType SHARE_CAN_SCROLL;
    public static final ShareType SHARE_DIRECT;

    public static EnumEntries<ShareType> getEntries() {
        return $ENTRIES;
    }

    public static ShareType[] values() {
        return (ShareType[]) $VALUES.clone();
    }

    static {
        ShareType shareType = new ShareType("SHARE_DIRECT", 0);
        SHARE_DIRECT = shareType;
        ShareType shareType2 = new ShareType("SHARE_CAN_SCROLL", 1);
        SHARE_CAN_SCROLL = shareType2;
        ShareType[] shareTypeArr = {shareType, shareType2};
        $VALUES = shareTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareTypeArr);
    }

    public static ShareType valueOf(String str) {
        return (ShareType) Enum.valueOf(ShareType.class, str);
    }

    public ShareType(String str, int i) {
    }
}
