package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class DisableConfig {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisableConfig[] $VALUES;
    public static final DisableConfig BannerView;
    public static final DisableConfig DiamondView;
    public static final DisableConfig FeedView;
    public static final DisableConfig LynxView;
    public static final DisableConfig NearbyView;
    public static final DisableConfig RankView;
    public static final DisableConfig RecentUsedAndCollectedView;
    public static final DisableConfig UpdateView;
    public final int value;

    public static EnumEntries<DisableConfig> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DisableConfig[] values() {
        return (DisableConfig[]) $VALUES.clone();
    }

    static {
        DisableConfig disableConfig = new DisableConfig("DiamondView", 0, 1);
        DiamondView = disableConfig;
        DisableConfig disableConfig2 = new DisableConfig("UpdateView", 1, 2);
        UpdateView = disableConfig2;
        DisableConfig disableConfig3 = new DisableConfig("RecentUsedAndCollectedView", 2, 4);
        RecentUsedAndCollectedView = disableConfig3;
        DisableConfig disableConfig4 = new DisableConfig("LynxView", 3, 8);
        LynxView = disableConfig4;
        DisableConfig disableConfig5 = new DisableConfig("BannerView", 4, 16);
        BannerView = disableConfig5;
        DisableConfig disableConfig6 = new DisableConfig("NearbyView", 5, 32);
        NearbyView = disableConfig6;
        DisableConfig disableConfig7 = new DisableConfig("RankView", 6, 64);
        RankView = disableConfig7;
        DisableConfig disableConfig8 = new DisableConfig("FeedView", 7, 128);
        FeedView = disableConfig8;
        DisableConfig[] disableConfigArr = {disableConfig, disableConfig2, disableConfig3, disableConfig4, disableConfig5, disableConfig6, disableConfig7, disableConfig8};
        $VALUES = disableConfigArr;
        $ENTRIES = EnumEntriesKt.enumEntries(disableConfigArr);
    }

    public static DisableConfig valueOf(String str) {
        return (DisableConfig) Enum.valueOf(DisableConfig.class, str);
    }

    public DisableConfig(String str, int i, int i2) {
        this.value = i2;
    }
}
