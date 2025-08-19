package com.bytedance.android.livesdk.revenue.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class RevToolbarConstants {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevToolbarConstants[] $VALUES;
    public static final RevToolbarConstants BackUpBorder;
    public static final RevToolbarConstants FastGift;
    public static final RevToolbarConstants Gift;

    public static EnumEntries<RevToolbarConstants> getEntries() {
        return $ENTRIES;
    }

    public static RevToolbarConstants[] values() {
        return (RevToolbarConstants[]) $VALUES.clone();
    }

    static {
        RevToolbarConstants revToolbarConstants = new RevToolbarConstants("Gift", 0);
        Gift = revToolbarConstants;
        RevToolbarConstants revToolbarConstants2 = new RevToolbarConstants("FastGift", 1);
        FastGift = revToolbarConstants2;
        RevToolbarConstants revToolbarConstants3 = new RevToolbarConstants("BackUpBorder", 2);
        BackUpBorder = revToolbarConstants3;
        RevToolbarConstants[] revToolbarConstantsArr = {revToolbarConstants, revToolbarConstants2, revToolbarConstants3};
        $VALUES = revToolbarConstantsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revToolbarConstantsArr);
    }

    public static RevToolbarConstants valueOf(String str) {
        return (RevToolbarConstants) Enum.valueOf(RevToolbarConstants.class, str);
    }

    public RevToolbarConstants(String str, int i) {
    }
}
