package com.ss.android.ugc.aweme.tools.biz.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class RenderBuz {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RenderBuz[] $VALUES;
    public static final RenderBuz ADVANCED_EDIT;
    public static final RenderBuz AIGC;
    public static final RenderBuz AI_ENHANCE;
    public static final RenderBuz AI_ERASE;
    public static final RenderBuz AI_EXPAND_IMAGE;
    public static final RenderBuz AI_TEXT_TO_IMAGE;
    public static final RenderBuz ALBUM_COMPILE;
    public static final RenderBuz COMPILE_DOWNGRADE;
    public static final RenderBuz COVER_EDIT;
    public static final RenderBuz CROP;
    public static final RenderBuz CUT_SAME;
    public static final RenderBuz DRAFT;
    public static final RenderBuz DRAFT_COMPAT;
    public static final RenderBuz EFFECT;
    public static final RenderBuz FULL_SCREEN;
    public static final RenderBuz GENERIC_TEMPLATE;
    public static final RenderBuz IMAGE_ADJUST;
    public static final RenderBuz LIVE_PHOTO;
    public static final RenderBuz MAIN_TRACK;
    public static final RenderBuz MEMORIES_THEME_VIDEO;
    public static final RenderBuz MV;
    public static final RenderBuz NATIVE_TEXT_TEMPLATE_CHANGE;
    public static final RenderBuz NOTE;
    public static final RenderBuz PIXEL;
    public static final RenderBuz STICKER;
    public static final RenderBuz TAKE_PHOTO_HD;
    public static final RenderBuz UNKNOWN;
    public static final RenderBuz VIDEO_TO_IMAGE;

    public static EnumEntries<RenderBuz> getEntries() {
        return $ENTRIES;
    }

    public static RenderBuz[] values() {
        return (RenderBuz[]) $VALUES.clone();
    }

    static {
        RenderBuz renderBuz = new RenderBuz("MAIN_TRACK", 0);
        MAIN_TRACK = renderBuz;
        RenderBuz renderBuz2 = new RenderBuz("FULL_SCREEN", 1);
        FULL_SCREEN = renderBuz2;
        RenderBuz renderBuz3 = new RenderBuz("CUT_SAME", 2);
        CUT_SAME = renderBuz3;
        RenderBuz renderBuz4 = new RenderBuz("MV", 3);
        MV = renderBuz4;
        RenderBuz renderBuz5 = new RenderBuz("PIXEL", 4);
        PIXEL = renderBuz5;
        RenderBuz renderBuz6 = new RenderBuz("NOTE", 5);
        NOTE = renderBuz6;
        RenderBuz renderBuz7 = new RenderBuz("AI_EXPAND_IMAGE", 6);
        AI_EXPAND_IMAGE = renderBuz7;
        RenderBuz renderBuz8 = new RenderBuz("AI_ENHANCE", 7);
        AI_ENHANCE = renderBuz8;
        RenderBuz renderBuz9 = new RenderBuz("AI_TEXT_TO_IMAGE", 8);
        AI_TEXT_TO_IMAGE = renderBuz9;
        RenderBuz renderBuz10 = new RenderBuz("AI_ERASE", 9);
        AI_ERASE = renderBuz10;
        RenderBuz renderBuz11 = new RenderBuz("AIGC", 10);
        AIGC = renderBuz11;
        RenderBuz renderBuz12 = new RenderBuz("STICKER", 11);
        STICKER = renderBuz12;
        RenderBuz renderBuz13 = new RenderBuz("CROP", 12);
        CROP = renderBuz13;
        RenderBuz renderBuz14 = new RenderBuz("IMAGE_ADJUST", 13);
        IMAGE_ADJUST = renderBuz14;
        RenderBuz renderBuz15 = new RenderBuz("ADVANCED_EDIT", 14);
        ADVANCED_EDIT = renderBuz15;
        RenderBuz renderBuz16 = new RenderBuz("GENERIC_TEMPLATE", 15);
        GENERIC_TEMPLATE = renderBuz16;
        RenderBuz renderBuz17 = new RenderBuz("EFFECT", 16);
        EFFECT = renderBuz17;
        RenderBuz renderBuz18 = new RenderBuz("COVER_EDIT", 17);
        COVER_EDIT = renderBuz18;
        RenderBuz renderBuz19 = new RenderBuz("LIVE_PHOTO", 18);
        LIVE_PHOTO = renderBuz19;
        RenderBuz renderBuz20 = new RenderBuz("DRAFT_COMPAT", 19);
        DRAFT_COMPAT = renderBuz20;
        RenderBuz renderBuz21 = new RenderBuz("DRAFT", 20);
        DRAFT = renderBuz21;
        RenderBuz renderBuz22 = new RenderBuz("TAKE_PHOTO_HD", 21);
        TAKE_PHOTO_HD = renderBuz22;
        RenderBuz renderBuz23 = new RenderBuz("VIDEO_TO_IMAGE", 22);
        VIDEO_TO_IMAGE = renderBuz23;
        RenderBuz renderBuz24 = new RenderBuz("ALBUM_COMPILE", 23);
        ALBUM_COMPILE = renderBuz24;
        RenderBuz renderBuz25 = new RenderBuz("COMPILE_DOWNGRADE", 24);
        COMPILE_DOWNGRADE = renderBuz25;
        RenderBuz renderBuz26 = new RenderBuz("MEMORIES_THEME_VIDEO", 25);
        MEMORIES_THEME_VIDEO = renderBuz26;
        RenderBuz renderBuz27 = new RenderBuz("NATIVE_TEXT_TEMPLATE_CHANGE", 26);
        NATIVE_TEXT_TEMPLATE_CHANGE = renderBuz27;
        RenderBuz renderBuz28 = new RenderBuz("UNKNOWN", 27);
        UNKNOWN = renderBuz28;
        RenderBuz[] renderBuzArr = {renderBuz, renderBuz2, renderBuz3, renderBuz4, renderBuz5, renderBuz6, renderBuz7, renderBuz8, renderBuz9, renderBuz10, renderBuz11, renderBuz12, renderBuz13, renderBuz14, renderBuz15, renderBuz16, renderBuz17, renderBuz18, renderBuz19, renderBuz20, renderBuz21, renderBuz22, renderBuz23, renderBuz24, renderBuz25, renderBuz26, renderBuz27, renderBuz28};
        $VALUES = renderBuzArr;
        $ENTRIES = EnumEntriesKt.enumEntries(renderBuzArr);
    }

    public static RenderBuz valueOf(String str) {
        return (RenderBuz) Enum.valueOf(RenderBuz.class, str);
    }

    public RenderBuz(String str, int i) {
    }
}
