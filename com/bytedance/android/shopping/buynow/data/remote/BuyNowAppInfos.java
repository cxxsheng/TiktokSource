package com.bytedance.android.shopping.buynow.data.remote;

import X.C2347931Gom;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class BuyNowAppInfos {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuyNowAppInfos[] $VALUES;
    public static final BuyNowAppInfos Automobile;
    public static final BuyNowAppInfos Aweme;
    public static final BuyNowAppInfos AwemeLite;
    public static final BuyNowAppInfos Changting;
    public static final C2347931Gom Companion;
    public static final BuyNowAppInfos Flash;
    public static final BuyNowAppInfos LiveStream;
    public static final BuyNowAppInfos Merchant;
    public static final BuyNowAppInfos NewsArticle;
    public static final BuyNowAppInfos NewsLite;
    public static final BuyNowAppInfos Pangle;
    public static final BuyNowAppInfos Super;
    public static final BuyNowAppInfos Unknown;
    public static final BuyNowAppInfos VideoArticle;
    public static final BuyNowAppInfos Wechat;
    public static final BuyNowAppInfos ZhuXiaoBang;
    public final int aid;
    public final String appName;
    public final int bType;

    public static EnumEntries<BuyNowAppInfos> getEntries() {
        return $ENTRIES;
    }

    public final int getAid() {
        return this.aid;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final int getBType() {
        return this.bType;
    }

    public static BuyNowAppInfos[] values() {
        return (BuyNowAppInfos[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Gom] */
    static {
        BuyNowAppInfos buyNowAppInfos = new BuyNowAppInfos(0, 7, 35, "NewsLite", "NewsLite");
        NewsLite = buyNowAppInfos;
        BuyNowAppInfos buyNowAppInfos2 = new BuyNowAppInfos(1, 3, 13, "NewsArticle", "NewsArticle");
        NewsArticle = buyNowAppInfos2;
        BuyNowAppInfos buyNowAppInfos3 = new BuyNowAppInfos(2, 4, 32, "VideoArticle", "VideoArticle");
        VideoArticle = buyNowAppInfos3;
        BuyNowAppInfos buyNowAppInfos4 = new BuyNowAppInfos(3, 1, 1112, "LiveStream", "LiveStream");
        LiveStream = buyNowAppInfos4;
        BuyNowAppInfos buyNowAppInfos5 = new BuyNowAppInfos(4, 2, 1128, "Aweme", "Aweme");
        Aweme = buyNowAppInfos5;
        BuyNowAppInfos buyNowAppInfos6 = new BuyNowAppInfos(5, 8, 36, "Automobile", "automobile");
        Automobile = buyNowAppInfos6;
        BuyNowAppInfos buyNowAppInfos7 = new BuyNowAppInfos(6, 5, 0, "Wechat", "wechat");
        Wechat = buyNowAppInfos7;
        BuyNowAppInfos buyNowAppInfos8 = new BuyNowAppInfos(7, 6, 0, "Flash", "flash");
        Flash = buyNowAppInfos8;
        BuyNowAppInfos buyNowAppInfos9 = new BuyNowAppInfos(8, 9, 1319, "Super", "super");
        Super = buyNowAppInfos9;
        BuyNowAppInfos buyNowAppInfos10 = new BuyNowAppInfos(9, 0, 3102, "Merchant", "merchant");
        Merchant = buyNowAppInfos10;
        BuyNowAppInfos buyNowAppInfos11 = new BuyNowAppInfos(10, 11, 2329, "AwemeLite", "aweme_lite");
        AwemeLite = buyNowAppInfos11;
        BuyNowAppInfos buyNowAppInfos12 = new BuyNowAppInfos(11, 29, 1371, "Pangle", "pangle");
        Pangle = buyNowAppInfos12;
        BuyNowAppInfos buyNowAppInfos13 = new BuyNowAppInfos(12, 29, 3040, "Changting", "changting");
        Changting = buyNowAppInfos13;
        BuyNowAppInfos buyNowAppInfos14 = new BuyNowAppInfos(13, 29, 1398, "ZhuXiaoBang", "zhuxiaobang");
        ZhuXiaoBang = buyNowAppInfos14;
        BuyNowAppInfos buyNowAppInfos15 = new BuyNowAppInfos(14, 0, 0, "Unknown", "UNKNOWN");
        Unknown = buyNowAppInfos15;
        BuyNowAppInfos[] buyNowAppInfosArr = {buyNowAppInfos, buyNowAppInfos2, buyNowAppInfos3, buyNowAppInfos4, buyNowAppInfos5, buyNowAppInfos6, buyNowAppInfos7, buyNowAppInfos8, buyNowAppInfos9, buyNowAppInfos10, buyNowAppInfos11, buyNowAppInfos12, buyNowAppInfos13, buyNowAppInfos14, buyNowAppInfos15};
        $VALUES = buyNowAppInfosArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buyNowAppInfosArr);
        Companion = new Object() { // from class: X.1Gom
        };
    }

    public static BuyNowAppInfos valueOf(String str) {
        return (BuyNowAppInfos) Enum.valueOf(BuyNowAppInfos.class, str);
    }

    public BuyNowAppInfos(int i, int i2, int i3, String str, String str2) {
        this.appName = str2;
        this.bType = i2;
        this.aid = i3;
    }
}
