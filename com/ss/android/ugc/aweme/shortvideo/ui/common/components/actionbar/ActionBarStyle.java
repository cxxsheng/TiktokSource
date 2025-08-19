package com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ActionBarStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionBarStyle[] $VALUES;
    public static final ActionBarStyle IMAGE_GROUP;
    public static final ActionBarStyle REEDIT;
    public static final ActionBarStyle SINGLE_VIDEO;
    public static final ActionBarStyle SLIDES;
    public static final ActionBarStyle UI_OPT;
    public static final ActionBarStyle UI_OPT_V2;

    public static EnumEntries<ActionBarStyle> getEntries() {
        return $ENTRIES;
    }

    public static ActionBarStyle[] values() {
        return (ActionBarStyle[]) $VALUES.clone();
    }

    static {
        ActionBarStyle actionBarStyle = new ActionBarStyle("IMAGE_GROUP", 0);
        IMAGE_GROUP = actionBarStyle;
        ActionBarStyle actionBarStyle2 = new ActionBarStyle("SLIDES", 1);
        SLIDES = actionBarStyle2;
        ActionBarStyle actionBarStyle3 = new ActionBarStyle("SINGLE_VIDEO", 2);
        SINGLE_VIDEO = actionBarStyle3;
        ActionBarStyle actionBarStyle4 = new ActionBarStyle("UI_OPT", 3);
        UI_OPT = actionBarStyle4;
        ActionBarStyle actionBarStyle5 = new ActionBarStyle("UI_OPT_V2", 4);
        UI_OPT_V2 = actionBarStyle5;
        ActionBarStyle actionBarStyle6 = new ActionBarStyle("REEDIT", 5);
        REEDIT = actionBarStyle6;
        ActionBarStyle[] actionBarStyleArr = {actionBarStyle, actionBarStyle2, actionBarStyle3, actionBarStyle4, actionBarStyle5, actionBarStyle6};
        $VALUES = actionBarStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionBarStyleArr);
    }

    public static ActionBarStyle valueOf(String str) {
        return (ActionBarStyle) Enum.valueOf(ActionBarStyle.class, str);
    }

    public ActionBarStyle(String str, int i) {
    }
}
