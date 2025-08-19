package com.ss.android.ugc.pizza_api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class PzDomainName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PzDomainName[] $VALUES;
    public static final PzDomainName FeedInteraction;
    public static final PzDomainName HomePage;
    public static final PzDomainName PopView;
    public final String value;

    public static EnumEntries<PzDomainName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PzDomainName[] values() {
        return (PzDomainName[]) $VALUES.clone();
    }

    static {
        PzDomainName pzDomainName = new PzDomainName("HomePage", 0, "homepage");
        HomePage = pzDomainName;
        PzDomainName pzDomainName2 = new PzDomainName("FeedInteraction", 1, "feed");
        FeedInteraction = pzDomainName2;
        PzDomainName pzDomainName3 = new PzDomainName("PopView", 2, "pop_view");
        PopView = pzDomainName3;
        PzDomainName[] pzDomainNameArr = {pzDomainName, pzDomainName2, pzDomainName3};
        $VALUES = pzDomainNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pzDomainNameArr);
    }

    public static PzDomainName valueOf(String str) {
        return (PzDomainName) Enum.valueOf(PzDomainName.class, str);
    }

    public PzDomainName(String str, int i, String str2) {
        this.value = str2;
    }
}
