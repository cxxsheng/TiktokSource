package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar;

import X.InterfaceC724980SPd;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class BottomBarLocalPosition implements InterfaceC724980SPd {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomBarLocalPosition[] $VALUES;
    public static final BottomBarLocalPosition ADD_MUSIC;
    public static final BottomBarLocalPosition ADD_SOUND_EFFECT;
    public static final BottomBarLocalPosition ADD_STICKER;
    public static final BottomBarLocalPosition ADD_TEXT;
    public static final BottomBarLocalPosition APPLY_ALL;
    public static final BottomBarLocalPosition APPLY_CURRENT;
    public static final BottomBarLocalPosition BACK;
    public static final BottomBarLocalPosition COPY;
    public static final BottomBarLocalPosition CUT;
    public static final BottomBarLocalPosition DELETE;
    public static final BottomBarLocalPosition EDIT;
    public static final BottomBarLocalPosition EFFECT;
    public static final BottomBarLocalPosition FADE;
    public static final BottomBarLocalPosition FILTER;
    public static final BottomBarLocalPosition GRAPHIC_EFFECT;
    public static final BottomBarLocalPosition MIRROR;
    public static final BottomBarLocalPosition MUSIC;
    public static final BottomBarLocalPosition NONE;
    public static final BottomBarLocalPosition PERSONAL_EFFECT;
    public static final BottomBarLocalPosition POINT_CUT;
    public static final BottomBarLocalPosition POINT_RANGE;
    public static final BottomBarLocalPosition READ_TEXT;
    public static final BottomBarLocalPosition REPLACE;
    public static final BottomBarLocalPosition RESHOOT;
    public static final BottomBarLocalPosition REVERSE;
    public static final BottomBarLocalPosition ROTATE;
    public static final BottomBarLocalPosition SPEED;
    public static final BottomBarLocalPosition SPLIT;
    public static final BottomBarLocalPosition STICKER;
    public static final BottomBarLocalPosition STYLE;
    public static final BottomBarLocalPosition SUBTITLE;
    public static final BottomBarLocalPosition TEXT;
    public static final BottomBarLocalPosition VOLUME;
    public final String configName;

    public static EnumEntries<BottomBarLocalPosition> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC724980SPd
    public String getConfigName() {
        return this.configName;
    }

    public static BottomBarLocalPosition[] values() {
        return (BottomBarLocalPosition[]) $VALUES.clone();
    }

    static {
        BottomBarLocalPosition bottomBarLocalPosition = new BottomBarLocalPosition("NONE", 0, "none");
        NONE = bottomBarLocalPosition;
        BottomBarLocalPosition bottomBarLocalPosition2 = new BottomBarLocalPosition("CUT", 1, "cut");
        CUT = bottomBarLocalPosition2;
        BottomBarLocalPosition bottomBarLocalPosition3 = new BottomBarLocalPosition("MUSIC", 2, "music");
        MUSIC = bottomBarLocalPosition3;
        BottomBarLocalPosition bottomBarLocalPosition4 = new BottomBarLocalPosition("ADD_MUSIC", 3, "add_music");
        ADD_MUSIC = bottomBarLocalPosition4;
        BottomBarLocalPosition bottomBarLocalPosition5 = new BottomBarLocalPosition("ADD_SOUND_EFFECT", 4, "add_sound_effect");
        ADD_SOUND_EFFECT = bottomBarLocalPosition5;
        BottomBarLocalPosition bottomBarLocalPosition6 = new BottomBarLocalPosition("TEXT", 5, "text");
        TEXT = bottomBarLocalPosition6;
        BottomBarLocalPosition bottomBarLocalPosition7 = new BottomBarLocalPosition("STICKER", 6, "sticker");
        STICKER = bottomBarLocalPosition7;
        BottomBarLocalPosition bottomBarLocalPosition8 = new BottomBarLocalPosition("FILTER", 7, "filter");
        FILTER = bottomBarLocalPosition8;
        BottomBarLocalPosition bottomBarLocalPosition9 = new BottomBarLocalPosition("EFFECT", 8, "effect");
        EFFECT = bottomBarLocalPosition9;
        BottomBarLocalPosition bottomBarLocalPosition10 = new BottomBarLocalPosition("BACK", 9, "back");
        BACK = bottomBarLocalPosition10;
        BottomBarLocalPosition bottomBarLocalPosition11 = new BottomBarLocalPosition("POINT_CUT", 10, "point_cut");
        POINT_CUT = bottomBarLocalPosition11;
        BottomBarLocalPosition bottomBarLocalPosition12 = new BottomBarLocalPosition("POINT_RANGE", 11, "point_range");
        POINT_RANGE = bottomBarLocalPosition12;
        BottomBarLocalPosition bottomBarLocalPosition13 = new BottomBarLocalPosition("SPLIT", 12, "split");
        SPLIT = bottomBarLocalPosition13;
        BottomBarLocalPosition bottomBarLocalPosition14 = new BottomBarLocalPosition("SPEED", 13, "speed");
        SPEED = bottomBarLocalPosition14;
        BottomBarLocalPosition bottomBarLocalPosition15 = new BottomBarLocalPosition("VOLUME", 14, "volume");
        VOLUME = bottomBarLocalPosition15;
        BottomBarLocalPosition bottomBarLocalPosition16 = new BottomBarLocalPosition("DELETE", 15, "delete");
        DELETE = bottomBarLocalPosition16;
        BottomBarLocalPosition bottomBarLocalPosition17 = new BottomBarLocalPosition("ROTATE", 16, "rotate");
        ROTATE = bottomBarLocalPosition17;
        BottomBarLocalPosition bottomBarLocalPosition18 = new BottomBarLocalPosition("REVERSE", 17, "reverse");
        REVERSE = bottomBarLocalPosition18;
        BottomBarLocalPosition bottomBarLocalPosition19 = new BottomBarLocalPosition("RESHOOT", 18, "reshoot");
        RESHOOT = bottomBarLocalPosition19;
        BottomBarLocalPosition bottomBarLocalPosition20 = new BottomBarLocalPosition("REPLACE", 19, "replace");
        REPLACE = bottomBarLocalPosition20;
        BottomBarLocalPosition bottomBarLocalPosition21 = new BottomBarLocalPosition("FADE", 20, "fade");
        FADE = bottomBarLocalPosition21;
        BottomBarLocalPosition bottomBarLocalPosition22 = new BottomBarLocalPosition("ADD_TEXT", 21, "add_text");
        ADD_TEXT = bottomBarLocalPosition22;
        BottomBarLocalPosition bottomBarLocalPosition23 = new BottomBarLocalPosition("SUBTITLE", 22, "subtitle");
        SUBTITLE = bottomBarLocalPosition23;
        BottomBarLocalPosition bottomBarLocalPosition24 = new BottomBarLocalPosition("ADD_STICKER", 23, "add_sticker");
        ADD_STICKER = bottomBarLocalPosition24;
        BottomBarLocalPosition bottomBarLocalPosition25 = new BottomBarLocalPosition("EDIT", 24, "edit");
        EDIT = bottomBarLocalPosition25;
        BottomBarLocalPosition bottomBarLocalPosition26 = new BottomBarLocalPosition("READ_TEXT", 25, "read_text");
        READ_TEXT = bottomBarLocalPosition26;
        BottomBarLocalPosition bottomBarLocalPosition27 = new BottomBarLocalPosition("STYLE", 26, "style");
        STYLE = bottomBarLocalPosition27;
        BottomBarLocalPosition bottomBarLocalPosition28 = new BottomBarLocalPosition("COPY", 27, "copy");
        COPY = bottomBarLocalPosition28;
        BottomBarLocalPosition bottomBarLocalPosition29 = new BottomBarLocalPosition("APPLY_CURRENT", 28, "apply_current");
        APPLY_CURRENT = bottomBarLocalPosition29;
        BottomBarLocalPosition bottomBarLocalPosition30 = new BottomBarLocalPosition("APPLY_ALL", 29, "apply_all");
        APPLY_ALL = bottomBarLocalPosition30;
        BottomBarLocalPosition bottomBarLocalPosition31 = new BottomBarLocalPosition("MIRROR", 30, "mirror");
        MIRROR = bottomBarLocalPosition31;
        BottomBarLocalPosition bottomBarLocalPosition32 = new BottomBarLocalPosition("GRAPHIC_EFFECT", 31, "graphic_effect");
        GRAPHIC_EFFECT = bottomBarLocalPosition32;
        BottomBarLocalPosition bottomBarLocalPosition33 = new BottomBarLocalPosition("PERSONAL_EFFECT", 32, "personal_effect");
        PERSONAL_EFFECT = bottomBarLocalPosition33;
        BottomBarLocalPosition[] bottomBarLocalPositionArr = {bottomBarLocalPosition, bottomBarLocalPosition2, bottomBarLocalPosition3, bottomBarLocalPosition4, bottomBarLocalPosition5, bottomBarLocalPosition6, bottomBarLocalPosition7, bottomBarLocalPosition8, bottomBarLocalPosition9, bottomBarLocalPosition10, bottomBarLocalPosition11, bottomBarLocalPosition12, bottomBarLocalPosition13, bottomBarLocalPosition14, bottomBarLocalPosition15, bottomBarLocalPosition16, bottomBarLocalPosition17, bottomBarLocalPosition18, bottomBarLocalPosition19, bottomBarLocalPosition20, bottomBarLocalPosition21, bottomBarLocalPosition22, bottomBarLocalPosition23, bottomBarLocalPosition24, bottomBarLocalPosition25, bottomBarLocalPosition26, bottomBarLocalPosition27, bottomBarLocalPosition28, bottomBarLocalPosition29, bottomBarLocalPosition30, bottomBarLocalPosition31, bottomBarLocalPosition32, bottomBarLocalPosition33};
        $VALUES = bottomBarLocalPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomBarLocalPositionArr);
    }

    public static BottomBarLocalPosition valueOf(String str) {
        return (BottomBarLocalPosition) Enum.valueOf(BottomBarLocalPosition.class, str);
    }

    public BottomBarLocalPosition(String str, int i, String str2) {
        this.configName = str2;
    }
}
