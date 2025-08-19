package com.bytedance.android.shopping.skubuy.constant;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PageShape {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageShape[] $VALUES;
    public static final PageShape AUCTION;
    public static final PageShape DEFAULT;
    public static final PageShape DIRECT;
    public static final PageShape FINAL;
    public static final PageShape HALF;
    public static final PageShape RECHARGE;
    public static final PageShape REFUEL;
    public static final PageShape SUPERMARKET_HOUR;
    public static final PageShape ZERO_BUY;
    public final String rawValue;

    public static EnumEntries<PageShape> getEntries() {
        return $ENTRIES;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    public static PageShape[] values() {
        return (PageShape[]) $VALUES.clone();
    }

    static {
        PageShape pageShape = new PageShape("DEFAULT", 0, "0");
        DEFAULT = pageShape;
        PageShape pageShape2 = new PageShape("HALF", 1, ProfileManager.VERSION);
        HALF = pageShape2;
        PageShape pageShape3 = new PageShape("FINAL", 2, "2");
        FINAL = pageShape3;
        PageShape pageShape4 = new PageShape("ZERO_BUY", 3, "3");
        ZERO_BUY = pageShape4;
        PageShape pageShape5 = new PageShape("REFUEL", 4, "4");
        REFUEL = pageShape5;
        PageShape pageShape6 = new PageShape("AUCTION", 5, "5");
        AUCTION = pageShape6;
        PageShape pageShape7 = new PageShape("DIRECT", 6, "6");
        DIRECT = pageShape7;
        PageShape pageShape8 = new PageShape("SUPERMARKET_HOUR", 7, "8");
        SUPERMARKET_HOUR = pageShape8;
        PageShape pageShape9 = new PageShape("RECHARGE", 8, GeckoXAdapter.DEFAULT_BUCKET_ID);
        RECHARGE = pageShape9;
        PageShape[] pageShapeArr = {pageShape, pageShape2, pageShape3, pageShape4, pageShape5, pageShape6, pageShape7, pageShape8, pageShape9};
        $VALUES = pageShapeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageShapeArr);
    }

    public static PageShape valueOf(String str) {
        return (PageShape) Enum.valueOf(PageShape.class, str);
    }

    public PageShape(String str, int i, String str2) {
        this.rawValue = str2;
    }
}
