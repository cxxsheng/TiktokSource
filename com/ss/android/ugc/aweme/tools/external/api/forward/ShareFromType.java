package com.ss.android.ugc.aweme.tools.external.api.forward;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ShareFromType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareFromType[] $VALUES;
    public static final ShareFromType SHARE_COMMENT;
    public final String type = "10";

    public static EnumEntries<ShareFromType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ShareFromType[] values() {
        return (ShareFromType[]) $VALUES.clone();
    }

    static {
        ShareFromType shareFromType = new ShareFromType();
        SHARE_COMMENT = shareFromType;
        ShareFromType[] shareFromTypeArr = {shareFromType};
        $VALUES = shareFromTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareFromTypeArr);
    }

    public static ShareFromType valueOf(String str) {
        return (ShareFromType) Enum.valueOf(ShareFromType.class, str);
    }
}
