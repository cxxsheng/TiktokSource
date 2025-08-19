package com.bytedance.android.livesdk.livecommerce.router;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class RedirectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedirectType[] $VALUES;
    public static final RedirectType SEARCH;
    public final int value = 1;

    public static EnumEntries<RedirectType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RedirectType[] values() {
        return (RedirectType[]) $VALUES.clone();
    }

    static {
        RedirectType redirectType = new RedirectType();
        SEARCH = redirectType;
        RedirectType[] redirectTypeArr = {redirectType};
        $VALUES = redirectTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redirectTypeArr);
    }

    public static RedirectType valueOf(String str) {
        return (RedirectType) Enum.valueOf(RedirectType.class, str);
    }
}
