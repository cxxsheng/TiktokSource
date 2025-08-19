package com.ss.android.ugc.aweme.feed.recommenduser.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SwapScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwapScene[] $VALUES;
    public static final SwapScene CROSS;
    public static final SwapScene DISLIKE;
    public static final SwapScene FOLLOW;
    public static final SwapScene REMOVE;
    public final String value;

    public static EnumEntries<SwapScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SwapScene[] values() {
        return (SwapScene[]) $VALUES.clone();
    }

    static {
        SwapScene swapScene = new SwapScene("CROSS", 0, "click_cross_mark");
        CROSS = swapScene;
        SwapScene swapScene2 = new SwapScene("REMOVE", 1, "click_remove_button");
        REMOVE = swapScene2;
        SwapScene swapScene3 = new SwapScene("FOLLOW", 2, "click_follow_button");
        FOLLOW = swapScene3;
        SwapScene swapScene4 = new SwapScene("DISLIKE", 3, "click_or_long_press_dislike_button");
        DISLIKE = swapScene4;
        SwapScene[] swapSceneArr = {swapScene, swapScene2, swapScene3, swapScene4};
        $VALUES = swapSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(swapSceneArr);
    }

    public static SwapScene valueOf(String str) {
        return (SwapScene) Enum.valueOf(SwapScene.class, str);
    }

    public SwapScene(String str, int i, String str2) {
        this.value = str2;
    }
}
