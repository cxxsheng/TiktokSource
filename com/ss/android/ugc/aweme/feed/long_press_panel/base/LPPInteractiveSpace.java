package com.ss.android.ugc.aweme.feed.long_press_panel.base;

import X.InterfaceC841560Wt5;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LPPInteractiveSpace implements InterfaceC841560Wt5 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LPPInteractiveSpace[] $VALUES;
    public static final LPPInteractiveSpace PRIORITY_FORWARD_2_FRIEND;
    public static final LPPInteractiveSpace PRIORITY_FORWARD_2_STORY;
    public int priority;
    public final String token;

    public static EnumEntries<LPPInteractiveSpace> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getToken() {
        return this.token;
    }

    public static LPPInteractiveSpace[] values() {
        return (LPPInteractiveSpace[]) $VALUES.clone();
    }

    static {
        LPPInteractiveSpace lPPInteractiveSpace = new LPPInteractiveSpace("PRIORITY_FORWARD_2_STORY", 0, 1000, "2_story");
        PRIORITY_FORWARD_2_STORY = lPPInteractiveSpace;
        LPPInteractiveSpace lPPInteractiveSpace2 = new LPPInteractiveSpace("PRIORITY_FORWARD_2_FRIEND", 1, 900, "2_friend");
        PRIORITY_FORWARD_2_FRIEND = lPPInteractiveSpace2;
        LPPInteractiveSpace[] lPPInteractiveSpaceArr = {lPPInteractiveSpace, lPPInteractiveSpace2};
        $VALUES = lPPInteractiveSpaceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lPPInteractiveSpaceArr);
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public static LPPInteractiveSpace valueOf(String str) {
        return (LPPInteractiveSpace) Enum.valueOf(LPPInteractiveSpace.class, str);
    }

    public LPPInteractiveSpace(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.token = str2;
    }
}
