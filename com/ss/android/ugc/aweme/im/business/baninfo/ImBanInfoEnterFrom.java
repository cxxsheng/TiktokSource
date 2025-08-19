package com.ss.android.ugc.aweme.im.business.baninfo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ImBanInfoEnterFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImBanInfoEnterFrom[] $VALUES;
    public static final ImBanInfoEnterFrom CHAT;
    public static final ImBanInfoEnterFrom HOMEPAGE_HOT;
    public static final ImBanInfoEnterFrom MESSAGE;
    public final String value;

    public static EnumEntries<ImBanInfoEnterFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ImBanInfoEnterFrom[] values() {
        return (ImBanInfoEnterFrom[]) $VALUES.clone();
    }

    static {
        ImBanInfoEnterFrom imBanInfoEnterFrom = new ImBanInfoEnterFrom("MESSAGE", 0, "message");
        MESSAGE = imBanInfoEnterFrom;
        ImBanInfoEnterFrom imBanInfoEnterFrom2 = new ImBanInfoEnterFrom("CHAT", 1, "chat");
        CHAT = imBanInfoEnterFrom2;
        ImBanInfoEnterFrom imBanInfoEnterFrom3 = new ImBanInfoEnterFrom("HOMEPAGE_HOT", 2, "homepage_hot");
        HOMEPAGE_HOT = imBanInfoEnterFrom3;
        ImBanInfoEnterFrom[] imBanInfoEnterFromArr = {imBanInfoEnterFrom, imBanInfoEnterFrom2, imBanInfoEnterFrom3};
        $VALUES = imBanInfoEnterFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imBanInfoEnterFromArr);
    }

    public static ImBanInfoEnterFrom valueOf(String str) {
        return (ImBanInfoEnterFrom) Enum.valueOf(ImBanInfoEnterFrom.class, str);
    }

    public ImBanInfoEnterFrom(String str, int i, String str2) {
        this.value = str2;
    }
}
