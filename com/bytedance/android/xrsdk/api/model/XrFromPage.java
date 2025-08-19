package com.bytedance.android.xrsdk.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrFromPage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrFromPage[] $VALUES;
    public static final XrFromPage FEED;
    public static final XrFromPage GROUP;
    public static final XrFromPage PERSONAL;
    public final String value;

    public static EnumEntries<XrFromPage> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static XrFromPage[] values() {
        return (XrFromPage[]) $VALUES.clone();
    }

    static {
        XrFromPage xrFromPage = new XrFromPage("PERSONAL", 0, "personal");
        PERSONAL = xrFromPage;
        XrFromPage xrFromPage2 = new XrFromPage("GROUP", 1, "group");
        GROUP = xrFromPage2;
        XrFromPage xrFromPage3 = new XrFromPage("FEED", 2, "feed");
        FEED = xrFromPage3;
        XrFromPage[] xrFromPageArr = {xrFromPage, xrFromPage2, xrFromPage3};
        $VALUES = xrFromPageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrFromPageArr);
    }

    public static XrFromPage valueOf(String str) {
        return (XrFromPage) Enum.valueOf(XrFromPage.class, str);
    }

    public XrFromPage(String str, int i, String str2) {
        this.value = str2;
    }
}
