package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class ClickFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClickFrom[] $VALUES;
    public final String from;
    public static final ClickFrom ENTER_FROM_CLICK_PLAYER = new ClickFrom("ENTER_FROM_CLICK_PLAYER", 0, "click_player");
    public static final ClickFrom ENTER_FROM_CLICK_PLAYER_PUBLISH = new ClickFrom("ENTER_FROM_CLICK_PLAYER_PUBLISH", 1, "click_player_publish");
    public static final ClickFrom ENTER_FROM_CLICK_GRIDVIEW_PUBLISH = new ClickFrom("ENTER_FROM_CLICK_GRIDVIEW_PUBLISH", 2, "click_gridview_publish");
    public static final ClickFrom ENTER_FROM_LONG_PRESS_PUBLISH = new ClickFrom("ENTER_FROM_LONG_PRESS_PUBLISH", 3, "click_long_press_publish");
    public static final ClickFrom ENTER_FROM_PLAYER_FAST_SHOOT = new ClickFrom("ENTER_FROM_PLAYER_FAST_SHOOT", 4, "player_fast_shoot");
    public static final ClickFrom ENTER_FROM_GRIDVIEW_FAST_SHOOT = new ClickFrom("ENTER_FROM_GRIDVIEW_FAST_SHOOT", 5, "gridview_fast_shoot");
    public static final ClickFrom ENTER_FROM_CLICK_TEMPLATE_EDIT_PUBLISH = new ClickFrom("ENTER_FROM_CLICK_TEMPLATE_EDIT_PUBLISH", 6, "click_template_edit_publish");

    public static final /* synthetic */ ClickFrom[] $values() {
        return new ClickFrom[]{ENTER_FROM_CLICK_PLAYER, ENTER_FROM_CLICK_PLAYER_PUBLISH, ENTER_FROM_CLICK_GRIDVIEW_PUBLISH, ENTER_FROM_LONG_PRESS_PUBLISH, ENTER_FROM_PLAYER_FAST_SHOOT, ENTER_FROM_GRIDVIEW_FAST_SHOOT, ENTER_FROM_CLICK_TEMPLATE_EDIT_PUBLISH};
    }

    public static EnumEntries<ClickFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getFrom() {
        return this.from;
    }

    public static ClickFrom[] values() {
        return (ClickFrom[]) $VALUES.clone();
    }

    static {
        ClickFrom[] clickFromArr$values = $values();
        $VALUES = clickFromArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(clickFromArr$values);
    }

    public static ClickFrom valueOf(String str) {
        return (ClickFrom) Enum.valueOf(ClickFrom.class, str);
    }

    public ClickFrom(String str, int i, String str2) {
        this.from = str2;
    }
}
