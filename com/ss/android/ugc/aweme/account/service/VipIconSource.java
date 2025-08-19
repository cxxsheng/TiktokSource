package com.ss.android.ugc.aweme.account.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VipIconSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VipIconSource[] $VALUES;
    public static final VipIconSource FEED;
    public static final VipIconSource FOLLOW;
    public static final VipIconSource IM;
    public final String value;

    public static EnumEntries<VipIconSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static VipIconSource[] values() {
        return (VipIconSource[]) $VALUES.clone();
    }

    static {
        VipIconSource vipIconSource = new VipIconSource("FEED", 0, "feed");
        FEED = vipIconSource;
        VipIconSource vipIconSource2 = new VipIconSource("FOLLOW", 1, "follow");
        FOLLOW = vipIconSource2;
        VipIconSource vipIconSource3 = new VipIconSource("IM", 2, "message");
        IM = vipIconSource3;
        VipIconSource[] vipIconSourceArr = {vipIconSource, vipIconSource2, vipIconSource3};
        $VALUES = vipIconSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vipIconSourceArr);
    }

    public static VipIconSource valueOf(String str) {
        return (VipIconSource) Enum.valueOf(VipIconSource.class, str);
    }

    public VipIconSource(String str, int i, String str2) {
        this.value = str2;
    }
}
