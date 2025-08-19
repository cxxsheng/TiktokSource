package com.bytedance.livesdk.preview.base;

import X.InterfaceC916870ZrG;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class BottomBarAreaPriority implements InterfaceC916870ZrG {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomBarAreaPriority[] $VALUES;
    public static final BottomBarAreaPriority BROADCAST_START_LIVE_WIDGET;
    public static final BottomBarAreaPriority UNIVERSAL_SEARCH_WIDGET;

    public static EnumEntries<BottomBarAreaPriority> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC916870ZrG
    public VHWidgetGroup getGroup() {
        return VHWidgetGroup.BOTTOM_BAR_AREA;
    }

    public static BottomBarAreaPriority[] values() {
        return (BottomBarAreaPriority[]) $VALUES.clone();
    }

    static {
        BottomBarAreaPriority bottomBarAreaPriority = new BottomBarAreaPriority("UNIVERSAL_SEARCH_WIDGET", 0);
        UNIVERSAL_SEARCH_WIDGET = bottomBarAreaPriority;
        BottomBarAreaPriority bottomBarAreaPriority2 = new BottomBarAreaPriority("BROADCAST_START_LIVE_WIDGET", 1);
        BROADCAST_START_LIVE_WIDGET = bottomBarAreaPriority2;
        BottomBarAreaPriority[] bottomBarAreaPriorityArr = {bottomBarAreaPriority, bottomBarAreaPriority2};
        $VALUES = bottomBarAreaPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomBarAreaPriorityArr);
    }

    public static BottomBarAreaPriority valueOf(String str) {
        return (BottomBarAreaPriority) Enum.valueOf(BottomBarAreaPriority.class, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC916870ZrG
    public int compareWith(InterfaceC916870ZrG other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof BottomBarAreaPriority) {
            return compareTo((BottomBarAreaPriority) other);
        }
        return 0;
    }

    public BottomBarAreaPriority(String str, int i) {
    }
}
