package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class IconExpired {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconExpired[] $VALUES;
    public static final IconExpired EXPIRED;
    public static final IconExpired FUTURE;
    public static final IconExpired UNEXPIRED;

    public static EnumEntries<IconExpired> getEntries() {
        return $ENTRIES;
    }

    public static IconExpired[] values() {
        return (IconExpired[]) $VALUES.clone();
    }

    static {
        IconExpired iconExpired = new IconExpired("EXPIRED", 0);
        EXPIRED = iconExpired;
        IconExpired iconExpired2 = new IconExpired("UNEXPIRED", 1);
        UNEXPIRED = iconExpired2;
        IconExpired iconExpired3 = new IconExpired("FUTURE", 2);
        FUTURE = iconExpired3;
        IconExpired[] iconExpiredArr = {iconExpired, iconExpired2, iconExpired3};
        $VALUES = iconExpiredArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconExpiredArr);
    }

    public static IconExpired valueOf(String str) {
        return (IconExpired) Enum.valueOf(IconExpired.class, str);
    }

    public IconExpired(String str, int i) {
    }
}
