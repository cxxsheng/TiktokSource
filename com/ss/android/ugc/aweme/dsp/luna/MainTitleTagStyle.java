package com.ss.android.ugc.aweme.dsp.luna;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class MainTitleTagStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MainTitleTagStyle[] $VALUES;
    public static final MainTitleTagStyle DEFAULT;
    public static final MainTitleTagStyle HIGH_QUALITY;
    public static final MainTitleTagStyle HIGH_QUALITY_AB;
    public static final MainTitleTagStyle VIP;
    public static final MainTitleTagStyle VIP_AB;
    public static final MainTitleTagStyle VIP_ANOTHER_AB;
    public final String newUserText;
    public final String oldUserText;
    public final String subTitle;

    public static EnumEntries<MainTitleTagStyle> getEntries() {
        return $ENTRIES;
    }

    public final String getNewUserText() {
        return this.newUserText;
    }

    public final String getOldUserText() {
        return this.oldUserText;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public static MainTitleTagStyle[] values() {
        return (MainTitleTagStyle[]) $VALUES.clone();
    }

    static {
        MainTitleTagStyle mainTitleTagStyle = new MainTitleTagStyle("DEFAULT", 0, null, null, null);
        DEFAULT = mainTitleTagStyle;
        MainTitleTagStyle mainTitleTagStyle2 = new MainTitleTagStyle("VIP", 1, "打开汽水免费听完整版", "去汽水免费听完整版", "新用户送会员，畅听VIP歌曲");
        VIP = mainTitleTagStyle2;
        MainTitleTagStyle mainTitleTagStyle3 = new MainTitleTagStyle("VIP_AB", 2, "打开汽水免费听完整版", "下载汽水免费听完整版", "新用户送会员，畅听VIP歌曲");
        VIP_AB = mainTitleTagStyle3;
        MainTitleTagStyle mainTitleTagStyle4 = new MainTitleTagStyle("VIP_ANOTHER_AB", 3, "打开汽水免费听完整版", "免费听完整版", "新用户送会员，畅听VIP歌曲");
        VIP_ANOTHER_AB = mainTitleTagStyle4;
        MainTitleTagStyle mainTitleTagStyle5 = new MainTitleTagStyle("HIGH_QUALITY", 4, "打开汽水听高清音质版本", "去汽水听高清音质版本", "汽水极高音质，听歌更享受");
        HIGH_QUALITY = mainTitleTagStyle5;
        MainTitleTagStyle mainTitleTagStyle6 = new MainTitleTagStyle("HIGH_QUALITY_AB", 5, "打开汽水听高清音质版本", "下载汽水听高清音质版本", "汽水极高音质，听歌更享受");
        HIGH_QUALITY_AB = mainTitleTagStyle6;
        MainTitleTagStyle[] mainTitleTagStyleArr = {mainTitleTagStyle, mainTitleTagStyle2, mainTitleTagStyle3, mainTitleTagStyle4, mainTitleTagStyle5, mainTitleTagStyle6};
        $VALUES = mainTitleTagStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mainTitleTagStyleArr);
    }

    public static MainTitleTagStyle valueOf(String str) {
        return (MainTitleTagStyle) Enum.valueOf(MainTitleTagStyle.class, str);
    }

    public MainTitleTagStyle(String str, int i, String str2, String str3, String str4) {
        this.oldUserText = str2;
        this.newUserText = str3;
        this.subTitle = str4;
    }
}
