package com.ss.android.ugc.aweme.aicreation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AIGCInitialNavigationPage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCInitialNavigationPage[] $VALUES;
    public static final AIGCInitialNavigationPage AigcAlbum;
    public static final AIGCInitialNavigationPage Record;
    public final String value;

    public static EnumEntries<AIGCInitialNavigationPage> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AIGCInitialNavigationPage[] values() {
        return (AIGCInitialNavigationPage[]) $VALUES.clone();
    }

    static {
        AIGCInitialNavigationPage aIGCInitialNavigationPage = new AIGCInitialNavigationPage("AigcAlbum", 0, "album");
        AigcAlbum = aIGCInitialNavigationPage;
        AIGCInitialNavigationPage aIGCInitialNavigationPage2 = new AIGCInitialNavigationPage("Record", 1, "record");
        Record = aIGCInitialNavigationPage2;
        AIGCInitialNavigationPage[] aIGCInitialNavigationPageArr = {aIGCInitialNavigationPage, aIGCInitialNavigationPage2};
        $VALUES = aIGCInitialNavigationPageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCInitialNavigationPageArr);
    }

    public static AIGCInitialNavigationPage valueOf(String str) {
        return (AIGCInitialNavigationPage) Enum.valueOf(AIGCInitialNavigationPage.class, str);
    }

    public AIGCInitialNavigationPage(String str, int i, String str2) {
        this.value = str2;
    }
}
