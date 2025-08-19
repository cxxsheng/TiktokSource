package com.ss.android.ugc.aweme.im.share.api.sharelist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class IMShareContactType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMShareContactType[] $VALUES;
    public static final IMShareContactType CONTACT;
    public static final IMShareContactType MORE;
    public static final IMShareContactType RECENT;
    public static final IMShareContactType SEARCH;
    public static final IMShareContactType WECHAT;
    public final String key;

    public static EnumEntries<IMShareContactType> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static IMShareContactType[] values() {
        return (IMShareContactType[]) $VALUES.clone();
    }

    static {
        IMShareContactType iMShareContactType = new IMShareContactType("RECENT", 0, "im_recent_friend");
        RECENT = iMShareContactType;
        IMShareContactType iMShareContactType2 = new IMShareContactType("WECHAT", 1, "add_wechat_friends");
        WECHAT = iMShareContactType2;
        IMShareContactType iMShareContactType3 = new IMShareContactType("MORE", 2, "more_contact");
        MORE = iMShareContactType3;
        IMShareContactType iMShareContactType4 = new IMShareContactType("CONTACT", 3, "im_friend");
        CONTACT = iMShareContactType4;
        IMShareContactType iMShareContactType5 = new IMShareContactType("SEARCH", 4, "search");
        SEARCH = iMShareContactType5;
        IMShareContactType[] iMShareContactTypeArr = {iMShareContactType, iMShareContactType2, iMShareContactType3, iMShareContactType4, iMShareContactType5};
        $VALUES = iMShareContactTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMShareContactTypeArr);
    }

    public static IMShareContactType valueOf(String str) {
        return (IMShareContactType) Enum.valueOf(IMShareContactType.class, str);
    }

    public IMShareContactType(String str, int i, String str2) {
        this.key = str2;
    }
}
