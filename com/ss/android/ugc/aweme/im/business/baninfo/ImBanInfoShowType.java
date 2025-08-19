package com.ss.android.ugc.aweme.im.business.baninfo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class ImBanInfoShowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImBanInfoShowType[] $VALUES;
    public static final ImBanInfoShowType MSG_NOTICE;
    public static final ImBanInfoShowType SNACK_BAR;
    public static final ImBanInfoShowType TOP_BAR;
    public final String value;

    public static EnumEntries<ImBanInfoShowType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ImBanInfoShowType[] values() {
        return (ImBanInfoShowType[]) $VALUES.clone();
    }

    static {
        ImBanInfoShowType imBanInfoShowType = new ImBanInfoShowType("TOP_BAR", 0, "top_bar");
        TOP_BAR = imBanInfoShowType;
        ImBanInfoShowType imBanInfoShowType2 = new ImBanInfoShowType("MSG_NOTICE", 1, "msg_notice");
        MSG_NOTICE = imBanInfoShowType2;
        ImBanInfoShowType imBanInfoShowType3 = new ImBanInfoShowType("SNACK_BAR", 2, "snack_bar");
        SNACK_BAR = imBanInfoShowType3;
        ImBanInfoShowType[] imBanInfoShowTypeArr = {imBanInfoShowType, imBanInfoShowType2, imBanInfoShowType3};
        $VALUES = imBanInfoShowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imBanInfoShowTypeArr);
    }

    public static ImBanInfoShowType valueOf(String str) {
        return (ImBanInfoShowType) Enum.valueOf(ImBanInfoShowType.class, str);
    }

    public ImBanInfoShowType(String str, int i, String str2) {
        this.value = str2;
    }
}
