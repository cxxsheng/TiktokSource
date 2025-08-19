package com.ss.android.ugc.aweme.feed.long_press_panel.base;

import X.InterfaceC841560Wt5;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LPPHardAdActionSpace implements InterfaceC841560Wt5 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LPPHardAdActionSpace[] $VALUES;
    public static final LPPHardAdActionSpace PRIORITY_ADS_COMMENT;
    public static final LPPHardAdActionSpace PRIORITY_QUESTION_SOLID;
    public static final LPPHardAdActionSpace PRIORITY_REPORT;
    public static final LPPHardAdActionSpace PRIORITY_SELF_ADS;
    public int priority;
    public final String token;

    public static EnumEntries<LPPHardAdActionSpace> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getToken() {
        return this.token;
    }

    public static LPPHardAdActionSpace[] values() {
        return (LPPHardAdActionSpace[]) $VALUES.clone();
    }

    static {
        LPPHardAdActionSpace lPPHardAdActionSpace = new LPPHardAdActionSpace("PRIORITY_REPORT", 0, 1000, "report");
        PRIORITY_REPORT = lPPHardAdActionSpace;
        LPPHardAdActionSpace lPPHardAdActionSpace2 = new LPPHardAdActionSpace("PRIORITY_ADS_COMMENT", 1, 900, "ads_comment");
        PRIORITY_ADS_COMMENT = lPPHardAdActionSpace2;
        LPPHardAdActionSpace lPPHardAdActionSpace3 = new LPPHardAdActionSpace("PRIORITY_SELF_ADS", 2, 800, "self_ads");
        PRIORITY_SELF_ADS = lPPHardAdActionSpace3;
        LPPHardAdActionSpace lPPHardAdActionSpace4 = new LPPHardAdActionSpace("PRIORITY_QUESTION_SOLID", 3, 700, "question_solid");
        PRIORITY_QUESTION_SOLID = lPPHardAdActionSpace4;
        LPPHardAdActionSpace[] lPPHardAdActionSpaceArr = {lPPHardAdActionSpace, lPPHardAdActionSpace2, lPPHardAdActionSpace3, lPPHardAdActionSpace4};
        $VALUES = lPPHardAdActionSpaceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lPPHardAdActionSpaceArr);
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public static LPPHardAdActionSpace valueOf(String str) {
        return (LPPHardAdActionSpace) Enum.valueOf(LPPHardAdActionSpace.class, str);
    }

    public LPPHardAdActionSpace(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.token = str2;
    }
}
