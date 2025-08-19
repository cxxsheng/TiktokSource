package com.ss.android.ugc.aweme.closefriends.colorring;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class ColorRingScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ColorRingScene[] $VALUES;
    public static final ColorRingScene DEFAULT;
    public static final ColorRingScene FeedMomentEntry;
    public static final ColorRingScene IM_CHAT_TITLE;
    public static final ColorRingScene IM_SEARCH_PAGE;
    public static final ColorRingScene IM_SESSION_PAGE;
    public static final ColorRingScene NOTIFICATION;
    public static final ColorRingScene SKY_LINE;

    public static EnumEntries<ColorRingScene> getEntries() {
        return $ENTRIES;
    }

    public static ColorRingScene[] values() {
        return (ColorRingScene[]) $VALUES.clone();
    }

    static {
        ColorRingScene colorRingScene = new ColorRingScene("NOTIFICATION", 0);
        NOTIFICATION = colorRingScene;
        ColorRingScene colorRingScene2 = new ColorRingScene("SKY_LINE", 1);
        SKY_LINE = colorRingScene2;
        ColorRingScene colorRingScene3 = new ColorRingScene("IM_SESSION_PAGE", 2);
        IM_SESSION_PAGE = colorRingScene3;
        ColorRingScene colorRingScene4 = new ColorRingScene("IM_CHAT_TITLE", 3);
        IM_CHAT_TITLE = colorRingScene4;
        ColorRingScene colorRingScene5 = new ColorRingScene("FeedMomentEntry", 4);
        FeedMomentEntry = colorRingScene5;
        ColorRingScene colorRingScene6 = new ColorRingScene("DEFAULT", 5);
        DEFAULT = colorRingScene6;
        ColorRingScene colorRingScene7 = new ColorRingScene("IM_SEARCH_PAGE", 6);
        IM_SEARCH_PAGE = colorRingScene7;
        ColorRingScene[] colorRingSceneArr = {colorRingScene, colorRingScene2, colorRingScene3, colorRingScene4, colorRingScene5, colorRingScene6, colorRingScene7};
        $VALUES = colorRingSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(colorRingSceneArr);
    }

    public static ColorRingScene valueOf(String str) {
        return (ColorRingScene) Enum.valueOf(ColorRingScene.class, str);
    }

    public ColorRingScene(String str, int i) {
    }
}
