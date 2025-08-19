package com.bytedance.gamecp.cloudgame_impl.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ViewContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewContainerType[] $VALUES;
    public static final ViewContainerType DRAGGABLE_VIEW;
    public static final ViewContainerType GAME_PLAYER;
    public static final ViewContainerType OVERLAY_VIEW;

    public static EnumEntries<ViewContainerType> getEntries() {
        return $ENTRIES;
    }

    public static ViewContainerType[] values() {
        return (ViewContainerType[]) $VALUES.clone();
    }

    static {
        ViewContainerType viewContainerType = new ViewContainerType("GAME_PLAYER", 0);
        GAME_PLAYER = viewContainerType;
        ViewContainerType viewContainerType2 = new ViewContainerType("OVERLAY_VIEW", 1);
        OVERLAY_VIEW = viewContainerType2;
        ViewContainerType viewContainerType3 = new ViewContainerType("DRAGGABLE_VIEW", 2);
        DRAGGABLE_VIEW = viewContainerType3;
        ViewContainerType[] viewContainerTypeArr = {viewContainerType, viewContainerType2, viewContainerType3};
        $VALUES = viewContainerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewContainerTypeArr);
    }

    public static ViewContainerType valueOf(String str) {
        return (ViewContainerType) Enum.valueOf(ViewContainerType.class, str);
    }

    public ViewContainerType(String str, int i) {
    }
}
