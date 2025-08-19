package com.bytedance.android.livesdk.vscore_api.paid;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class PaidInteractEntry {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PaidInteractEntry[] $VALUES;
    public static final PaidInteractEntry CONTROL_ENTRY_ANCHOR_LINK;
    public static final PaidInteractEntry CONTROL_ENTRY_AUDIENCE_LINK;
    public static final PaidInteractEntry CONTROL_ENTRY_CASTSCREEN;
    public static final PaidInteractEntry CONTROL_ENTRY_CASTSCREEN_QUIET;
    public static final PaidInteractEntry CONTROL_ENTRY_CHAT_CHANNEL;
    public static final PaidInteractEntry CONTROL_ENTRY_COMMENT;
    public static final PaidInteractEntry CONTROL_ENTRY_COMMUNITY_MULTI_CAMERA;
    public static final PaidInteractEntry CONTROL_ENTRY_DANMAKU;
    public static final PaidInteractEntry CONTROL_ENTRY_FANCLUB;
    public static final PaidInteractEntry CONTROL_ENTRY_FLOAT_WINDOW;
    public static final PaidInteractEntry CONTROL_ENTRY_GESTURE;
    public static final PaidInteractEntry CONTROL_ENTRY_GIFT;
    public static final PaidInteractEntry CONTROL_ENTRY_GRAVITY_ORIENTATION;
    public static final PaidInteractEntry CONTROL_ENTRY_LANDSCAPE;
    public static final PaidInteractEntry CONTROL_ENTRY_MULTI_CAMERA_PANEL;
    public static final PaidInteractEntry CONTROL_ENTRY_MULTI_CAMERA_PANEL_AUTO_OPEN;
    public static final PaidInteractEntry CONTROL_ENTRY_PAID_LOTTERY;
    public static final PaidInteractEntry CONTROL_ENTRY_PK;
    public static final PaidInteractEntry CONTROL_ENTRY_PLAYER_SCALE_GESTURE;
    public static final PaidInteractEntry CONTROL_ENTRY_PLAYPAUSE;
    public static final PaidInteractEntry CONTROL_ENTRY_PUBLIC_SCREEN;
    public static final PaidInteractEntry CONTROL_ENTRY_REPLAY_PROGRESSBAR;
    public static final PaidInteractEntry CONTROL_ENTRY_SEEK_JSB;
    public static final PaidInteractEntry CONTROL_ENTRY_SUBSCRIBE;
    public static final PaidInteractEntry CONTROL_PAD_OPEN;
    public final String key;

    public static EnumEntries<PaidInteractEntry> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static PaidInteractEntry[] values() {
        return (PaidInteractEntry[]) $VALUES.clone();
    }

    static {
        PaidInteractEntry paidInteractEntry = new PaidInteractEntry("CONTROL_ENTRY_COMMENT", 0, UGCMonitor.EVENT_COMMENT);
        CONTROL_ENTRY_COMMENT = paidInteractEntry;
        PaidInteractEntry paidInteractEntry2 = new PaidInteractEntry("CONTROL_ENTRY_CHAT_CHANNEL", 1, UGCMonitor.EVENT_COMMENT);
        CONTROL_ENTRY_CHAT_CHANNEL = paidInteractEntry2;
        PaidInteractEntry paidInteractEntry3 = new PaidInteractEntry("CONTROL_ENTRY_PUBLIC_SCREEN", 2, "public_screen");
        CONTROL_ENTRY_PUBLIC_SCREEN = paidInteractEntry3;
        PaidInteractEntry paidInteractEntry4 = new PaidInteractEntry("CONTROL_ENTRY_CASTSCREEN", 3, "castscreen");
        CONTROL_ENTRY_CASTSCREEN = paidInteractEntry4;
        PaidInteractEntry paidInteractEntry5 = new PaidInteractEntry("CONTROL_ENTRY_LANDSCAPE", 4, "landscape");
        CONTROL_ENTRY_LANDSCAPE = paidInteractEntry5;
        PaidInteractEntry paidInteractEntry6 = new PaidInteractEntry("CONTROL_ENTRY_GIFT", 5, "gift");
        CONTROL_ENTRY_GIFT = paidInteractEntry6;
        PaidInteractEntry paidInteractEntry7 = new PaidInteractEntry("CONTROL_ENTRY_FANCLUB", 6, "fanclub");
        CONTROL_ENTRY_FANCLUB = paidInteractEntry7;
        PaidInteractEntry paidInteractEntry8 = new PaidInteractEntry("CONTROL_ENTRY_SUBSCRIBE", 7, "subscribe");
        CONTROL_ENTRY_SUBSCRIBE = paidInteractEntry8;
        PaidInteractEntry paidInteractEntry9 = new PaidInteractEntry("CONTROL_ENTRY_PK", 8, UGCMonitor.EVENT_COMMENT);
        CONTROL_ENTRY_PK = paidInteractEntry9;
        PaidInteractEntry paidInteractEntry10 = new PaidInteractEntry("CONTROL_ENTRY_ANCHOR_LINK", 9, "anchor_link");
        CONTROL_ENTRY_ANCHOR_LINK = paidInteractEntry10;
        PaidInteractEntry paidInteractEntry11 = new PaidInteractEntry("CONTROL_ENTRY_AUDIENCE_LINK", 10, "anchor_link");
        CONTROL_ENTRY_AUDIENCE_LINK = paidInteractEntry11;
        PaidInteractEntry paidInteractEntry12 = new PaidInteractEntry("CONTROL_ENTRY_REPLAY_PROGRESSBAR", 11, "replay_progressbar");
        CONTROL_ENTRY_REPLAY_PROGRESSBAR = paidInteractEntry12;
        PaidInteractEntry paidInteractEntry13 = new PaidInteractEntry("CONTROL_ENTRY_FLOAT_WINDOW", 12, "float_window");
        CONTROL_ENTRY_FLOAT_WINDOW = paidInteractEntry13;
        PaidInteractEntry paidInteractEntry14 = new PaidInteractEntry("CONTROL_PAD_OPEN", 13, "pad_open");
        CONTROL_PAD_OPEN = paidInteractEntry14;
        PaidInteractEntry paidInteractEntry15 = new PaidInteractEntry("CONTROL_ENTRY_MULTI_CAMERA_PANEL", 14, "multi_camera");
        CONTROL_ENTRY_MULTI_CAMERA_PANEL = paidInteractEntry15;
        PaidInteractEntry paidInteractEntry16 = new PaidInteractEntry("CONTROL_ENTRY_COMMUNITY_MULTI_CAMERA", 15, "community_multi_camera");
        CONTROL_ENTRY_COMMUNITY_MULTI_CAMERA = paidInteractEntry16;
        PaidInteractEntry paidInteractEntry17 = new PaidInteractEntry("CONTROL_ENTRY_MULTI_CAMERA_PANEL_AUTO_OPEN", 16, "multi_camera");
        CONTROL_ENTRY_MULTI_CAMERA_PANEL_AUTO_OPEN = paidInteractEntry17;
        PaidInteractEntry paidInteractEntry18 = new PaidInteractEntry("CONTROL_ENTRY_PLAYPAUSE", 17, "playpause");
        CONTROL_ENTRY_PLAYPAUSE = paidInteractEntry18;
        PaidInteractEntry paidInteractEntry19 = new PaidInteractEntry("CONTROL_ENTRY_DANMAKU", 18, "danmaku");
        CONTROL_ENTRY_DANMAKU = paidInteractEntry19;
        PaidInteractEntry paidInteractEntry20 = new PaidInteractEntry("CONTROL_ENTRY_GRAVITY_ORIENTATION", 19, "gravity_orientation");
        CONTROL_ENTRY_GRAVITY_ORIENTATION = paidInteractEntry20;
        PaidInteractEntry paidInteractEntry21 = new PaidInteractEntry("CONTROL_ENTRY_GESTURE", 20, "gesture");
        CONTROL_ENTRY_GESTURE = paidInteractEntry21;
        PaidInteractEntry paidInteractEntry22 = new PaidInteractEntry("CONTROL_ENTRY_CASTSCREEN_QUIET", 21, "castscreen");
        CONTROL_ENTRY_CASTSCREEN_QUIET = paidInteractEntry22;
        PaidInteractEntry paidInteractEntry23 = new PaidInteractEntry("CONTROL_ENTRY_SEEK_JSB", 22, "seek_jsb");
        CONTROL_ENTRY_SEEK_JSB = paidInteractEntry23;
        PaidInteractEntry paidInteractEntry24 = new PaidInteractEntry("CONTROL_ENTRY_PAID_LOTTERY", 23, "paid_lottery");
        CONTROL_ENTRY_PAID_LOTTERY = paidInteractEntry24;
        PaidInteractEntry paidInteractEntry25 = new PaidInteractEntry("CONTROL_ENTRY_PLAYER_SCALE_GESTURE", 24, "player_scale_gesture");
        CONTROL_ENTRY_PLAYER_SCALE_GESTURE = paidInteractEntry25;
        PaidInteractEntry[] paidInteractEntryArr = {paidInteractEntry, paidInteractEntry2, paidInteractEntry3, paidInteractEntry4, paidInteractEntry5, paidInteractEntry6, paidInteractEntry7, paidInteractEntry8, paidInteractEntry9, paidInteractEntry10, paidInteractEntry11, paidInteractEntry12, paidInteractEntry13, paidInteractEntry14, paidInteractEntry15, paidInteractEntry16, paidInteractEntry17, paidInteractEntry18, paidInteractEntry19, paidInteractEntry20, paidInteractEntry21, paidInteractEntry22, paidInteractEntry23, paidInteractEntry24, paidInteractEntry25};
        $VALUES = paidInteractEntryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paidInteractEntryArr);
    }

    public static PaidInteractEntry valueOf(String str) {
        return (PaidInteractEntry) Enum.valueOf(PaidInteractEntry.class, str);
    }

    public PaidInteractEntry(String str, int i, String str2) {
        this.key = str2;
    }
}
