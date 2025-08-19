package com.bytedance.livesdk.preview.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class PreviewDialogPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewDialogPriority[] $VALUES;
    public static final PreviewDialogPriority AD_EXPAND_WIDGET;
    public static final PreviewDialogPriority BACK_ROOM_WIDGET;
    public static final PreviewDialogPriority DISLIKE_TIP;
    public static final PreviewDialogPriority FEED_BACK_WIDGET;
    public static final PreviewDialogPriority INSTANT_CARD_WIDGET;
    public static final PreviewDialogPriority LIVE_BROUDCAST_GUIDE;
    public static final PreviewDialogPriority LIVE_TAB_EXIT_GUIDE;
    public static final PreviewDialogPriority SREARCH_CARD_WIDGET;
    public static final PreviewDialogPriority TABLIVE_FOLLOW_DESKTOP_WIDGET_GUIDE;
    public static final PreviewDialogPriority TABLIVE_ICON_DESKTOP_GUIDE;
    public static final PreviewDialogPriority TABLIVE_PIN_TOP_GUIDE;

    public static EnumEntries<PreviewDialogPriority> getEntries() {
        return $ENTRIES;
    }

    public static PreviewDialogPriority[] values() {
        return (PreviewDialogPriority[]) $VALUES.clone();
    }

    static {
        PreviewDialogPriority previewDialogPriority = new PreviewDialogPriority("BACK_ROOM_WIDGET", 0);
        BACK_ROOM_WIDGET = previewDialogPriority;
        PreviewDialogPriority previewDialogPriority2 = new PreviewDialogPriority("SREARCH_CARD_WIDGET", 1);
        SREARCH_CARD_WIDGET = previewDialogPriority2;
        PreviewDialogPriority previewDialogPriority3 = new PreviewDialogPriority("INSTANT_CARD_WIDGET", 2);
        INSTANT_CARD_WIDGET = previewDialogPriority3;
        PreviewDialogPriority previewDialogPriority4 = new PreviewDialogPriority("DISLIKE_TIP", 3);
        DISLIKE_TIP = previewDialogPriority4;
        PreviewDialogPriority previewDialogPriority5 = new PreviewDialogPriority("FEED_BACK_WIDGET", 4);
        FEED_BACK_WIDGET = previewDialogPriority5;
        PreviewDialogPriority previewDialogPriority6 = new PreviewDialogPriority("LIVE_TAB_EXIT_GUIDE", 5);
        LIVE_TAB_EXIT_GUIDE = previewDialogPriority6;
        PreviewDialogPriority previewDialogPriority7 = new PreviewDialogPriority("LIVE_BROUDCAST_GUIDE", 6);
        LIVE_BROUDCAST_GUIDE = previewDialogPriority7;
        PreviewDialogPriority previewDialogPriority8 = new PreviewDialogPriority("AD_EXPAND_WIDGET", 7);
        AD_EXPAND_WIDGET = previewDialogPriority8;
        PreviewDialogPriority previewDialogPriority9 = new PreviewDialogPriority("TABLIVE_FOLLOW_DESKTOP_WIDGET_GUIDE", 8);
        TABLIVE_FOLLOW_DESKTOP_WIDGET_GUIDE = previewDialogPriority9;
        PreviewDialogPriority previewDialogPriority10 = new PreviewDialogPriority("TABLIVE_ICON_DESKTOP_GUIDE", 9);
        TABLIVE_ICON_DESKTOP_GUIDE = previewDialogPriority10;
        PreviewDialogPriority previewDialogPriority11 = new PreviewDialogPriority("TABLIVE_PIN_TOP_GUIDE", 10);
        TABLIVE_PIN_TOP_GUIDE = previewDialogPriority11;
        PreviewDialogPriority[] previewDialogPriorityArr = {previewDialogPriority, previewDialogPriority2, previewDialogPriority3, previewDialogPriority4, previewDialogPriority5, previewDialogPriority6, previewDialogPriority7, previewDialogPriority8, previewDialogPriority9, previewDialogPriority10, previewDialogPriority11};
        $VALUES = previewDialogPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewDialogPriorityArr);
    }

    public static PreviewDialogPriority valueOf(String str) {
        return (PreviewDialogPriority) Enum.valueOf(PreviewDialogPriority.class, str);
    }

    public PreviewDialogPriority(String str, int i) {
    }
}
