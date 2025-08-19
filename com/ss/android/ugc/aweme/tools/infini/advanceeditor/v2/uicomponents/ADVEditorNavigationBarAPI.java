package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C694510R5y;
import X.InterfaceC383470Ety;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface ADVEditorNavigationBarAPI extends InterfaceC383470Ety {
    void Gd(BarShowStateChangeFrom barShowStateChangeFrom, boolean z);

    C694510R5y as0();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BarShowStateChangeFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BarShowStateChangeFrom[] $VALUES;
        public static final BarShowStateChangeFrom BATCH_SUBTITLE;
        public static final BarShowStateChangeFrom CLICK_EDIT_SUBTITLE;
        public static final BarShowStateChangeFrom CLICK_SINGLE_EDIT_SUBTITLE;
        public static final BarShowStateChangeFrom CLICK_STYLE_SUBTITLE;
        public static final BarShowStateChangeFrom CLICK_SUBTITLE;
        public static final BarShowStateChangeFrom EFFECT_PANEL;
        public static final BarShowStateChangeFrom FADE;
        public static final BarShowStateChangeFrom FILTER_PANEL;
        public static final BarShowStateChangeFrom INFO_STICKER_PANEL;
        public static final BarShowStateChangeFrom MUSIC_PANEL;
        public static final BarShowStateChangeFrom MUSIC_QUIT;
        public static final BarShowStateChangeFrom READ_TEXT_PANEL;
        public static final BarShowStateChangeFrom SOUND_EFFECT_PANEL;
        public static final BarShowStateChangeFrom SPEED;
        public static final BarShowStateChangeFrom SUBTITLE_QUIT;
        public static final BarShowStateChangeFrom TEXT_STICKER_EDITOR;
        public static final BarShowStateChangeFrom TRANSITION;
        public static final BarShowStateChangeFrom VOLUME;

        public static EnumEntries<BarShowStateChangeFrom> getEntries() {
            return $ENTRIES;
        }

        public static BarShowStateChangeFrom[] values() {
            return (BarShowStateChangeFrom[]) $VALUES.clone();
        }

        static {
            BarShowStateChangeFrom barShowStateChangeFrom = new BarShowStateChangeFrom("FILTER_PANEL", 0);
            FILTER_PANEL = barShowStateChangeFrom;
            BarShowStateChangeFrom barShowStateChangeFrom2 = new BarShowStateChangeFrom("BATCH_SUBTITLE", 1);
            BATCH_SUBTITLE = barShowStateChangeFrom2;
            BarShowStateChangeFrom barShowStateChangeFrom3 = new BarShowStateChangeFrom("CLICK_SINGLE_EDIT_SUBTITLE", 2);
            CLICK_SINGLE_EDIT_SUBTITLE = barShowStateChangeFrom3;
            BarShowStateChangeFrom barShowStateChangeFrom4 = new BarShowStateChangeFrom("CLICK_EDIT_SUBTITLE", 3);
            CLICK_EDIT_SUBTITLE = barShowStateChangeFrom4;
            BarShowStateChangeFrom barShowStateChangeFrom5 = new BarShowStateChangeFrom("CLICK_SUBTITLE", 4);
            CLICK_SUBTITLE = barShowStateChangeFrom5;
            BarShowStateChangeFrom barShowStateChangeFrom6 = new BarShowStateChangeFrom("CLICK_STYLE_SUBTITLE", 5);
            CLICK_STYLE_SUBTITLE = barShowStateChangeFrom6;
            BarShowStateChangeFrom barShowStateChangeFrom7 = new BarShowStateChangeFrom("FADE", 6);
            FADE = barShowStateChangeFrom7;
            BarShowStateChangeFrom barShowStateChangeFrom8 = new BarShowStateChangeFrom("SPEED", 7);
            SPEED = barShowStateChangeFrom8;
            BarShowStateChangeFrom barShowStateChangeFrom9 = new BarShowStateChangeFrom("TRANSITION", 8);
            TRANSITION = barShowStateChangeFrom9;
            BarShowStateChangeFrom barShowStateChangeFrom10 = new BarShowStateChangeFrom("VOLUME", 9);
            VOLUME = barShowStateChangeFrom10;
            BarShowStateChangeFrom barShowStateChangeFrom11 = new BarShowStateChangeFrom("MUSIC_PANEL", 10);
            MUSIC_PANEL = barShowStateChangeFrom11;
            BarShowStateChangeFrom barShowStateChangeFrom12 = new BarShowStateChangeFrom("TEXT_STICKER_EDITOR", 11);
            TEXT_STICKER_EDITOR = barShowStateChangeFrom12;
            BarShowStateChangeFrom barShowStateChangeFrom13 = new BarShowStateChangeFrom("READ_TEXT_PANEL", 12);
            READ_TEXT_PANEL = barShowStateChangeFrom13;
            BarShowStateChangeFrom barShowStateChangeFrom14 = new BarShowStateChangeFrom("SUBTITLE_QUIT", 13);
            SUBTITLE_QUIT = barShowStateChangeFrom14;
            BarShowStateChangeFrom barShowStateChangeFrom15 = new BarShowStateChangeFrom("MUSIC_QUIT", 14);
            MUSIC_QUIT = barShowStateChangeFrom15;
            BarShowStateChangeFrom barShowStateChangeFrom16 = new BarShowStateChangeFrom("INFO_STICKER_PANEL", 15);
            INFO_STICKER_PANEL = barShowStateChangeFrom16;
            BarShowStateChangeFrom barShowStateChangeFrom17 = new BarShowStateChangeFrom("EFFECT_PANEL", 16);
            EFFECT_PANEL = barShowStateChangeFrom17;
            BarShowStateChangeFrom barShowStateChangeFrom18 = new BarShowStateChangeFrom("SOUND_EFFECT_PANEL", 17);
            SOUND_EFFECT_PANEL = barShowStateChangeFrom18;
            BarShowStateChangeFrom[] barShowStateChangeFromArr = {barShowStateChangeFrom, barShowStateChangeFrom2, barShowStateChangeFrom3, barShowStateChangeFrom4, barShowStateChangeFrom5, barShowStateChangeFrom6, barShowStateChangeFrom7, barShowStateChangeFrom8, barShowStateChangeFrom9, barShowStateChangeFrom10, barShowStateChangeFrom11, barShowStateChangeFrom12, barShowStateChangeFrom13, barShowStateChangeFrom14, barShowStateChangeFrom15, barShowStateChangeFrom16, barShowStateChangeFrom17, barShowStateChangeFrom18};
            $VALUES = barShowStateChangeFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(barShowStateChangeFromArr);
        }

        public static BarShowStateChangeFrom valueOf(String str) {
            return (BarShowStateChangeFrom) Enum.valueOf(BarShowStateChangeFrom.class, str);
        }

        public BarShowStateChangeFrom(String str, int i) {
        }
    }
}
