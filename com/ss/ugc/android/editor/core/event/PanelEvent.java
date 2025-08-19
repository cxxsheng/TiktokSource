package com.ss.ugc.android.editor.core.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public final class PanelEvent {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Panel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Panel[] $VALUES;
        public static final Panel COVER;
        public static final Panel NONE;
        public static final Panel STICKER;
        public static final Panel TEXT;
        public static final Panel VIDEO_MASK;

        public static EnumEntries<Panel> getEntries() {
            return $ENTRIES;
        }

        public static Panel[] values() {
            return (Panel[]) $VALUES.clone();
        }

        static {
            Panel panel = new Panel("STICKER", 0);
            STICKER = panel;
            Panel panel2 = new Panel("TEXT", 1);
            TEXT = panel2;
            Panel panel3 = new Panel("VIDEO_MASK", 2);
            VIDEO_MASK = panel3;
            Panel panel4 = new Panel("COVER", 3);
            COVER = panel4;
            Panel panel5 = new Panel("NONE", 4);
            NONE = panel5;
            Panel[] panelArr = {panel, panel2, panel3, panel4, panel5};
            $VALUES = panelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(panelArr);
        }

        public static Panel valueOf(String str) {
            return (Panel) Enum.valueOf(Panel.class, str);
        }

        public Panel(String str, int i) {
        }
    }
}
