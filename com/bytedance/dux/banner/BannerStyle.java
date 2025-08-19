package com.bytedance.dux.banner;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class BannerStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BannerStyle[] $VALUES;
    public static final BannerStyle FILL;
    public static final BannerStyle INDENT;
    public static final BannerStyle TRIPTYCH;
    public final int style;

    public static EnumEntries<BannerStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getStyle() {
        return this.style;
    }

    public static BannerStyle[] values() {
        return (BannerStyle[]) $VALUES.clone();
    }

    static {
        BannerStyle bannerStyle = new BannerStyle("FILL", 0, 0);
        FILL = bannerStyle;
        BannerStyle bannerStyle2 = new BannerStyle("INDENT", 1, 1);
        INDENT = bannerStyle2;
        BannerStyle bannerStyle3 = new BannerStyle("TRIPTYCH", 2, 2);
        TRIPTYCH = bannerStyle3;
        BannerStyle[] bannerStyleArr = {bannerStyle, bannerStyle2, bannerStyle3};
        $VALUES = bannerStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bannerStyleArr);
    }

    public static BannerStyle valueOf(String str) {
        return (BannerStyle) Enum.valueOf(BannerStyle.class, str);
    }

    public BannerStyle(String str, int i, int i2) {
        this.style = i2;
    }
}
