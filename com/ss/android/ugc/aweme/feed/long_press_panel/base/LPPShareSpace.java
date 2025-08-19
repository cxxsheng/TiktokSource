package com.ss.android.ugc.aweme.feed.long_press_panel.base;

import X.InterfaceC841560Wt5;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LPPShareSpace implements InterfaceC841560Wt5 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LPPShareSpace[] $VALUES;
    public static final LPPShareSpace PRIORITY_FAMILIAR_PUBLISH_MEMORY;
    public static final LPPShareSpace PRIORITY_FAMILIAR_RECOMMEND;
    public static final LPPShareSpace PRIORITY_FORWARD_2_STORY;
    public static final LPPShareSpace PRIORITY_SHARE_BEAUTY_ME;
    public static final LPPShareSpace PRIORITY_SHARE_OFFSITE;
    public int priority;
    public final String token;

    public static EnumEntries<LPPShareSpace> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getToken() {
        return this.token;
    }

    public static LPPShareSpace[] values() {
        return (LPPShareSpace[]) $VALUES.clone();
    }

    static {
        LPPShareSpace lPPShareSpace = new LPPShareSpace("PRIORITY_FAMILIAR_PUBLISH_MEMORY", 0, 1100, "familiar_recommend");
        PRIORITY_FAMILIAR_PUBLISH_MEMORY = lPPShareSpace;
        LPPShareSpace lPPShareSpace2 = new LPPShareSpace("PRIORITY_FAMILIAR_RECOMMEND", 1, 1100, "familiar_recommend");
        PRIORITY_FAMILIAR_RECOMMEND = lPPShareSpace2;
        LPPShareSpace lPPShareSpace3 = new LPPShareSpace("PRIORITY_FORWARD_2_STORY", 2, 1000, "2_story");
        PRIORITY_FORWARD_2_STORY = lPPShareSpace3;
        LPPShareSpace lPPShareSpace4 = new LPPShareSpace("PRIORITY_SHARE_BEAUTY_ME", 3, 950, "sync_to_ulike");
        PRIORITY_SHARE_BEAUTY_ME = lPPShareSpace4;
        LPPShareSpace lPPShareSpace5 = new LPPShareSpace("PRIORITY_SHARE_OFFSITE", 4, 900, "share_offsite");
        PRIORITY_SHARE_OFFSITE = lPPShareSpace5;
        LPPShareSpace[] lPPShareSpaceArr = {lPPShareSpace, lPPShareSpace2, lPPShareSpace3, lPPShareSpace4, lPPShareSpace5};
        $VALUES = lPPShareSpaceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lPPShareSpaceArr);
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public static LPPShareSpace valueOf(String str) {
        return (LPPShareSpace) Enum.valueOf(LPPShareSpace.class, str);
    }

    public LPPShareSpace(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.token = str2;
    }
}
