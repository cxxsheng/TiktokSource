package com.ss.android.ugc.aweme.homepage.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class CombineRequestScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CombineRequestScene[] $VALUES;
    public static final CombineRequestScene FIRST_ENTER_HOMEPAGE_PROFILE;
    public static final CombineRequestScene FROM_SIDEBAR_BUSINESS;
    public static final CombineRequestScene SIDE_BAR_OPEN;
    public final String reason;

    public static EnumEntries<CombineRequestScene> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static CombineRequestScene[] values() {
        return (CombineRequestScene[]) $VALUES.clone();
    }

    static {
        CombineRequestScene combineRequestScene = new CombineRequestScene("SIDE_BAR_OPEN", 0, "home_sidebar_open");
        SIDE_BAR_OPEN = combineRequestScene;
        CombineRequestScene combineRequestScene2 = new CombineRequestScene("FIRST_ENTER_HOMEPAGE_PROFILE", 1, "enter_homepage_profile");
        FIRST_ENTER_HOMEPAGE_PROFILE = combineRequestScene2;
        CombineRequestScene combineRequestScene3 = new CombineRequestScene("FROM_SIDEBAR_BUSINESS", 2, "from_sidebar_business");
        FROM_SIDEBAR_BUSINESS = combineRequestScene3;
        CombineRequestScene[] combineRequestSceneArr = {combineRequestScene, combineRequestScene2, combineRequestScene3};
        $VALUES = combineRequestSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(combineRequestSceneArr);
    }

    public static CombineRequestScene valueOf(String str) {
        return (CombineRequestScene) Enum.valueOf(CombineRequestScene.class, str);
    }

    public CombineRequestScene(String str, int i, String str2) {
        this.reason = str2;
    }
}
