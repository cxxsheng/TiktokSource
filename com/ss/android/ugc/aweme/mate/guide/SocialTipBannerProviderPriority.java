package com.ss.android.ugc.aweme.mate.guide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class SocialTipBannerProviderPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SocialTipBannerProviderPriority[] $VALUES;
    public static final SocialTipBannerProviderPriority AddMateBanner;
    public static final SocialTipBannerProviderPriority MomentMigrationBanner;
    public static final SocialTipBannerProviderPriority StoryUnMatePermissionBanner;

    public static EnumEntries<SocialTipBannerProviderPriority> getEntries() {
        return $ENTRIES;
    }

    public static SocialTipBannerProviderPriority[] values() {
        return (SocialTipBannerProviderPriority[]) $VALUES.clone();
    }

    static {
        SocialTipBannerProviderPriority socialTipBannerProviderPriority = new SocialTipBannerProviderPriority("StoryUnMatePermissionBanner", 0);
        StoryUnMatePermissionBanner = socialTipBannerProviderPriority;
        SocialTipBannerProviderPriority socialTipBannerProviderPriority2 = new SocialTipBannerProviderPriority("MomentMigrationBanner", 1);
        MomentMigrationBanner = socialTipBannerProviderPriority2;
        SocialTipBannerProviderPriority socialTipBannerProviderPriority3 = new SocialTipBannerProviderPriority("AddMateBanner", 2);
        AddMateBanner = socialTipBannerProviderPriority3;
        SocialTipBannerProviderPriority[] socialTipBannerProviderPriorityArr = {socialTipBannerProviderPriority, socialTipBannerProviderPriority2, socialTipBannerProviderPriority3};
        $VALUES = socialTipBannerProviderPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(socialTipBannerProviderPriorityArr);
    }

    public static SocialTipBannerProviderPriority valueOf(String str) {
        return (SocialTipBannerProviderPriority) Enum.valueOf(SocialTipBannerProviderPriority.class, str);
    }

    public SocialTipBannerProviderPriority(String str, int i) {
    }
}
