package com.ss.android.ugc.aweme.feed.long_press_panel.base;

import X.InterfaceC841560Wt5;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LPPRootSpace implements InterfaceC841560Wt5 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LPPRootSpace[] $VALUES;
    public static final LPPRootSpace FRAMEWORK;
    public static final LPPRootSpace HOMEPAGE;
    public static final LPPRootSpace PLACEHOLDER;
    public static final LPPRootSpace SHARE;
    public final String token;

    public static EnumEntries<LPPRootSpace> getEntries() {
        return $ENTRIES;
    }

    public final String getToken() {
        return this.token;
    }

    public static LPPRootSpace[] values() {
        return (LPPRootSpace[]) $VALUES.clone();
    }

    static {
        LPPRootSpace lPPRootSpace = new LPPRootSpace("HOMEPAGE", 0, "homepage");
        HOMEPAGE = lPPRootSpace;
        LPPRootSpace lPPRootSpace2 = new LPPRootSpace("SHARE", 1, "multi_share");
        SHARE = lPPRootSpace2;
        LPPRootSpace lPPRootSpace3 = new LPPRootSpace("FRAMEWORK", 2, "framework");
        FRAMEWORK = lPPRootSpace3;
        LPPRootSpace lPPRootSpace4 = new LPPRootSpace("PLACEHOLDER", 3, "placeholder");
        PLACEHOLDER = lPPRootSpace4;
        LPPRootSpace[] lPPRootSpaceArr = {lPPRootSpace, lPPRootSpace2, lPPRootSpace3, lPPRootSpace4};
        $VALUES = lPPRootSpaceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lPPRootSpaceArr);
    }

    public static LPPRootSpace valueOf(String str) {
        return (LPPRootSpace) Enum.valueOf(LPPRootSpace.class, str);
    }

    public LPPRootSpace(String str, int i, String str2) {
        this.token = str2;
    }
}
