package com.ss.android.ugc.aweme.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ScrollLogScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollLogScene[] $VALUES;
    public static final ScrollLogScene OTHER;
    public static final ScrollLogScene SCROLL_IN_BOTTOM;
    public final String value;

    public static EnumEntries<ScrollLogScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ScrollLogScene[] values() {
        return (ScrollLogScene[]) $VALUES.clone();
    }

    static {
        ScrollLogScene scrollLogScene = new ScrollLogScene("SCROLL_IN_BOTTOM", 0, "Scroll In Bottom");
        SCROLL_IN_BOTTOM = scrollLogScene;
        ScrollLogScene scrollLogScene2 = new ScrollLogScene("OTHER", 1, "Other");
        OTHER = scrollLogScene2;
        ScrollLogScene[] scrollLogSceneArr = {scrollLogScene, scrollLogScene2};
        $VALUES = scrollLogSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollLogSceneArr);
    }

    public static ScrollLogScene valueOf(String str) {
        return (ScrollLogScene) Enum.valueOf(ScrollLogScene.class, str);
    }

    public ScrollLogScene(String str, int i, String str2) {
        this.value = str2;
    }
}
