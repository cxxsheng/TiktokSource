package com.bytedance.dux.compose.notification;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class PopupPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopupPosition[] $VALUES;
    public static final PopupPosition Bottom;
    public static final PopupPosition Center;
    public static final PopupPosition Top;

    public static EnumEntries<PopupPosition> getEntries() {
        return $ENTRIES;
    }

    public static PopupPosition[] values() {
        return (PopupPosition[]) $VALUES.clone();
    }

    static {
        PopupPosition popupPosition = new PopupPosition("Top", 0);
        Top = popupPosition;
        PopupPosition popupPosition2 = new PopupPosition("Center", 1);
        Center = popupPosition2;
        PopupPosition popupPosition3 = new PopupPosition("Bottom", 2);
        Bottom = popupPosition3;
        PopupPosition[] popupPositionArr = {popupPosition, popupPosition2, popupPosition3};
        $VALUES = popupPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popupPositionArr);
    }

    public static PopupPosition valueOf(String str) {
        return (PopupPosition) Enum.valueOf(PopupPosition.class, str);
    }

    public PopupPosition(String str, int i) {
    }
}
