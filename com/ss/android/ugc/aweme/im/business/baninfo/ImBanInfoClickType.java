package com.ss.android.ugc.aweme.im.business.baninfo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ImBanInfoClickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImBanInfoClickType[] $VALUES;
    public static final ImBanInfoClickType CLOSE;
    public static final ImBanInfoClickType DETAIL;
    public final String value;

    public static EnumEntries<ImBanInfoClickType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ImBanInfoClickType[] values() {
        return (ImBanInfoClickType[]) $VALUES.clone();
    }

    static {
        ImBanInfoClickType imBanInfoClickType = new ImBanInfoClickType("DETAIL", 0, "detail");
        DETAIL = imBanInfoClickType;
        ImBanInfoClickType imBanInfoClickType2 = new ImBanInfoClickType("CLOSE", 1, "close");
        CLOSE = imBanInfoClickType2;
        ImBanInfoClickType[] imBanInfoClickTypeArr = {imBanInfoClickType, imBanInfoClickType2};
        $VALUES = imBanInfoClickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imBanInfoClickTypeArr);
    }

    public static ImBanInfoClickType valueOf(String str) {
        return (ImBanInfoClickType) Enum.valueOf(ImBanInfoClickType.class, str);
    }

    public ImBanInfoClickType(String str, int i, String str2) {
        this.value = str2;
    }
}
