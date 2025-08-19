package com.ss.android.ugc.aweme.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Business {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Business[] $VALUES;
    public static final Business COMMENT_LIST;
    public static final Business IMAGE_COMMENT;
    public static final Business PUBLISH;

    public static EnumEntries<Business> getEntries() {
        return $ENTRIES;
    }

    public static Business[] values() {
        return (Business[]) $VALUES.clone();
    }

    static {
        Business business = new Business("COMMENT_LIST", 0);
        COMMENT_LIST = business;
        Business business2 = new Business("PUBLISH", 1);
        PUBLISH = business2;
        Business business3 = new Business("IMAGE_COMMENT", 2);
        IMAGE_COMMENT = business3;
        Business[] businessArr = {business, business2, business3};
        $VALUES = businessArr;
        $ENTRIES = EnumEntriesKt.enumEntries(businessArr);
    }

    public static Business valueOf(String str) {
        return (Business) Enum.valueOf(Business.class, str);
    }

    public Business(String str, int i) {
    }
}
