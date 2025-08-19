package com.bytedance.android.shopping.abscontainer.commonbiz.constant;

import X.C356470DrW;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class AppInfos {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AppInfos[] $VALUES;
    public static final AppInfos Automobile;
    public static final AppInfos Aweme;
    public static final AppInfos AwemeLite;
    public static final AppInfos Changting;
    public static final C356470DrW Companion;
    public static final AppInfos Flash;
    public static final AppInfos LiveStream;
    public static final AppInfos Merchant;
    public static final AppInfos NewsArticle;
    public static final AppInfos NewsLite;
    public static final AppInfos Pangle;
    public static final AppInfos Super;
    public static final AppInfos Unknown;
    public static final AppInfos VideoArticle;
    public static final AppInfos Wechat;
    public static final AppInfos ZhuXiaoBang;
    public final int aid;
    public final String appName;
    public final int bType;

    public static EnumEntries<AppInfos> getEntries() {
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

    public static AppInfos[] values() {
        return (AppInfos[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0DrW] */
    static {
        AppInfos appInfos = new AppInfos(0, 7, 35, "NewsLite", "NewsLite");
        NewsLite = appInfos;
        AppInfos appInfos2 = new AppInfos(1, 3, 13, "NewsArticle", "NewsArticle");
        NewsArticle = appInfos2;
        AppInfos appInfos3 = new AppInfos(2, 4, 32, "VideoArticle", "VideoArticle");
        VideoArticle = appInfos3;
        AppInfos appInfos4 = new AppInfos(3, 1, 1112, "LiveStream", "LiveStream");
        LiveStream = appInfos4;
        AppInfos appInfos5 = new AppInfos(4, 2, 1128, "Aweme", "Aweme");
        Aweme = appInfos5;
        AppInfos appInfos6 = new AppInfos(5, 8, 36, "Automobile", "automobile");
        Automobile = appInfos6;
        AppInfos appInfos7 = new AppInfos(6, 5, 0, "Wechat", "wechat");
        Wechat = appInfos7;
        AppInfos appInfos8 = new AppInfos(7, 6, 0, "Flash", "flash");
        Flash = appInfos8;
        AppInfos appInfos9 = new AppInfos(8, 9, 1319, "Super", "super");
        Super = appInfos9;
        AppInfos appInfos10 = new AppInfos(9, 0, 3102, "Merchant", "merchant");
        Merchant = appInfos10;
        AppInfos appInfos11 = new AppInfos(10, 11, 2329, "AwemeLite", "aweme_lite");
        AwemeLite = appInfos11;
        AppInfos appInfos12 = new AppInfos(11, 29, 1371, "Pangle", "pangle");
        Pangle = appInfos12;
        AppInfos appInfos13 = new AppInfos(12, 29, 3040, "Changting", "changting");
        Changting = appInfos13;
        AppInfos appInfos14 = new AppInfos(13, 29, 1398, "ZhuXiaoBang", "zhuxiaobang");
        ZhuXiaoBang = appInfos14;
        AppInfos appInfos15 = new AppInfos(14, 0, 0, "Unknown", "UNKNOWN");
        Unknown = appInfos15;
        AppInfos[] appInfosArr = {appInfos, appInfos2, appInfos3, appInfos4, appInfos5, appInfos6, appInfos7, appInfos8, appInfos9, appInfos10, appInfos11, appInfos12, appInfos13, appInfos14, appInfos15};
        $VALUES = appInfosArr;
        $ENTRIES = EnumEntriesKt.enumEntries(appInfosArr);
        Companion = new Object() { // from class: X.0DrW
        };
    }

    public static AppInfos valueOf(String str) {
        return (AppInfos) Enum.valueOf(AppInfos.class, str);
    }

    public AppInfos(int i, int i2, int i3, String str, String str2) {
        this.appName = str2;
        this.bType = i2;
        this.aid = i3;
    }
}
