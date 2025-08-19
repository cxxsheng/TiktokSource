package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class BottomBarMenu {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomBarMenu[] $VALUES;
    public static final BottomBarMenu ADD_MUSIC;
    public static final BottomBarMenu ADD_SOUND_EFFECT;
    public static final BottomBarMenu ADD_STICKER;
    public static final BottomBarMenu ADD_TEXT;
    public static final BottomBarMenu CUT;
    public static final BottomBarMenu DEFAULT;
    public static final BottomBarMenu EFFECT;
    public static final BottomBarMenu GRAPHIC_EFFECT;
    public static final BottomBarMenu MUSIC;
    public static final BottomBarMenu PERSONAL_EFFECT;
    public static final BottomBarMenu STICKER;
    public static final BottomBarMenu SUBTITLE;
    public static final BottomBarMenu TEXT;
    public final String menu;

    public static EnumEntries<BottomBarMenu> getEntries() {
        return $ENTRIES;
    }

    public final String getMenu() {
        return this.menu;
    }

    public static BottomBarMenu[] values() {
        return (BottomBarMenu[]) $VALUES.clone();
    }

    static {
        BottomBarMenu bottomBarMenu = new BottomBarMenu("DEFAULT", 0, "default");
        DEFAULT = bottomBarMenu;
        BottomBarMenu bottomBarMenu2 = new BottomBarMenu("CUT", 1, "cut");
        CUT = bottomBarMenu2;
        BottomBarMenu bottomBarMenu3 = new BottomBarMenu("MUSIC", 2, "music");
        MUSIC = bottomBarMenu3;
        BottomBarMenu bottomBarMenu4 = new BottomBarMenu("TEXT", 3, "text");
        TEXT = bottomBarMenu4;
        BottomBarMenu bottomBarMenu5 = new BottomBarMenu("STICKER", 4, "sticker");
        STICKER = bottomBarMenu5;
        BottomBarMenu bottomBarMenu6 = new BottomBarMenu("EFFECT", 5, "effect");
        EFFECT = bottomBarMenu6;
        BottomBarMenu bottomBarMenu7 = new BottomBarMenu("SUBTITLE", 6, "subtitle");
        SUBTITLE = bottomBarMenu7;
        BottomBarMenu bottomBarMenu8 = new BottomBarMenu("ADD_TEXT", 7, "add_text");
        ADD_TEXT = bottomBarMenu8;
        BottomBarMenu bottomBarMenu9 = new BottomBarMenu("ADD_STICKER", 8, "add_sticker");
        ADD_STICKER = bottomBarMenu9;
        BottomBarMenu bottomBarMenu10 = new BottomBarMenu("GRAPHIC_EFFECT", 9, "graphic_effect");
        GRAPHIC_EFFECT = bottomBarMenu10;
        BottomBarMenu bottomBarMenu11 = new BottomBarMenu("PERSONAL_EFFECT", 10, "personal_effect");
        PERSONAL_EFFECT = bottomBarMenu11;
        BottomBarMenu bottomBarMenu12 = new BottomBarMenu("ADD_MUSIC", 11, "add_music");
        ADD_MUSIC = bottomBarMenu12;
        BottomBarMenu bottomBarMenu13 = new BottomBarMenu("ADD_SOUND_EFFECT", 12, "add_sound_effect");
        ADD_SOUND_EFFECT = bottomBarMenu13;
        BottomBarMenu[] bottomBarMenuArr = {bottomBarMenu, bottomBarMenu2, bottomBarMenu3, bottomBarMenu4, bottomBarMenu5, bottomBarMenu6, bottomBarMenu7, bottomBarMenu8, bottomBarMenu9, bottomBarMenu10, bottomBarMenu11, bottomBarMenu12, bottomBarMenu13};
        $VALUES = bottomBarMenuArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomBarMenuArr);
    }

    public static BottomBarMenu valueOf(String str) {
        return (BottomBarMenu) Enum.valueOf(BottomBarMenu.class, str);
    }

    public BottomBarMenu(String str, int i, String str2) {
        this.menu = str2;
    }
}
