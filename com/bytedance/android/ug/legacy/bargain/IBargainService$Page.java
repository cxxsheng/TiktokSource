package com.bytedance.android.ug.legacy.bargain;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IBargainService$Page {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IBargainService$Page[] $VALUES;
    public static final IBargainService$Page DetailPage;
    public static final IBargainService$Page MainPage;
    public static final IBargainService$Page SecondNearbyPage;

    public static EnumEntries<IBargainService$Page> getEntries() {
        return $ENTRIES;
    }

    public static IBargainService$Page[] values() {
        return (IBargainService$Page[]) $VALUES.clone();
    }

    static {
        IBargainService$Page iBargainService$Page = new IBargainService$Page("MainPage", 0);
        MainPage = iBargainService$Page;
        IBargainService$Page iBargainService$Page2 = new IBargainService$Page("DetailPage", 1);
        DetailPage = iBargainService$Page2;
        IBargainService$Page iBargainService$Page3 = new IBargainService$Page("SecondNearbyPage", 2);
        SecondNearbyPage = iBargainService$Page3;
        IBargainService$Page[] iBargainService$PageArr = {iBargainService$Page, iBargainService$Page2, iBargainService$Page3};
        $VALUES = iBargainService$PageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iBargainService$PageArr);
    }

    public static IBargainService$Page valueOf(String str) {
        return (IBargainService$Page) Enum.valueOf(IBargainService$Page.class, str);
    }

    public IBargainService$Page(String str, int i) {
    }
}
