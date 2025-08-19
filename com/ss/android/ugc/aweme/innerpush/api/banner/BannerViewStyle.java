package com.ss.android.ugc.aweme.innerpush.api.banner;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Deprecated(message = "不再支持新增类型, 如需新增外层样式请使用 BaseBannerView.getBannerViewStyleLayoutRes")
/* loaded from: classes13.dex */
public final class BannerViewStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BannerViewStyle[] $VALUES;
    public static final BannerViewStyle PUSH = new BannerViewStyle("PUSH", 0);
    public static final BannerViewStyle NONE = new BannerViewStyle("NONE", 1);
    public static final BannerViewStyle CALLING_PUSH = new BannerViewStyle("CALLING_PUSH", 2);
    public static final BannerViewStyle ADDICTION_PUSH = new BannerViewStyle("ADDICTION_PUSH", 3);

    public static final /* synthetic */ BannerViewStyle[] $values() {
        return new BannerViewStyle[]{PUSH, NONE, CALLING_PUSH, ADDICTION_PUSH};
    }

    public static EnumEntries<BannerViewStyle> getEntries() {
        return $ENTRIES;
    }

    public static BannerViewStyle[] values() {
        return (BannerViewStyle[]) $VALUES.clone();
    }

    static {
        BannerViewStyle[] bannerViewStyleArr$values = $values();
        $VALUES = bannerViewStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bannerViewStyleArr$values);
    }

    public static BannerViewStyle valueOf(String str) {
        return (BannerViewStyle) Enum.valueOf(BannerViewStyle.class, str);
    }

    public BannerViewStyle(String str, int i) {
    }
}
