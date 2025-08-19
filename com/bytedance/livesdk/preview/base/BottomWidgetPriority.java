package com.bytedance.livesdk.preview.base;

import X.InterfaceC916870ZrG;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class BottomWidgetPriority implements InterfaceC916870ZrG {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomWidgetPriority[] $VALUES;
    public static final BottomWidgetPriority ACTIVITIES_WIDGET;
    public static final BottomWidgetPriority BOTTOM_FOLLOW_WIDGET;
    public static final BottomWidgetPriority BOTTOM_GUIDE_WIDGET;
    public static final BottomWidgetPriority EXTEND_AREA_WIDGET;
    public static final BottomWidgetPriority LIVE_LITE_INNER_PRODUCT_WIDGET;
    public static final BottomWidgetPriority LIVE_TAB_GUIDE_WIDGET;
    public static final BottomWidgetPriority MANNOR_PINNED_WIDGET;

    public static EnumEntries<BottomWidgetPriority> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC916870ZrG
    public VHWidgetGroup getGroup() {
        return VHWidgetGroup.EXTEND_BOTTOM_AREA;
    }

    public static BottomWidgetPriority[] values() {
        return (BottomWidgetPriority[]) $VALUES.clone();
    }

    static {
        BottomWidgetPriority bottomWidgetPriority = new BottomWidgetPriority("EXTEND_AREA_WIDGET", 0);
        EXTEND_AREA_WIDGET = bottomWidgetPriority;
        BottomWidgetPriority bottomWidgetPriority2 = new BottomWidgetPriority("BOTTOM_GUIDE_WIDGET", 1);
        BOTTOM_GUIDE_WIDGET = bottomWidgetPriority2;
        BottomWidgetPriority bottomWidgetPriority3 = new BottomWidgetPriority("LIVE_LITE_INNER_PRODUCT_WIDGET", 2);
        LIVE_LITE_INNER_PRODUCT_WIDGET = bottomWidgetPriority3;
        BottomWidgetPriority bottomWidgetPriority4 = new BottomWidgetPriority("ACTIVITIES_WIDGET", 3);
        ACTIVITIES_WIDGET = bottomWidgetPriority4;
        BottomWidgetPriority bottomWidgetPriority5 = new BottomWidgetPriority("BOTTOM_FOLLOW_WIDGET", 4);
        BOTTOM_FOLLOW_WIDGET = bottomWidgetPriority5;
        BottomWidgetPriority bottomWidgetPriority6 = new BottomWidgetPriority("MANNOR_PINNED_WIDGET", 5);
        MANNOR_PINNED_WIDGET = bottomWidgetPriority6;
        BottomWidgetPriority bottomWidgetPriority7 = new BottomWidgetPriority("LIVE_TAB_GUIDE_WIDGET", 6);
        LIVE_TAB_GUIDE_WIDGET = bottomWidgetPriority7;
        BottomWidgetPriority[] bottomWidgetPriorityArr = {bottomWidgetPriority, bottomWidgetPriority2, bottomWidgetPriority3, bottomWidgetPriority4, bottomWidgetPriority5, bottomWidgetPriority6, bottomWidgetPriority7};
        $VALUES = bottomWidgetPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomWidgetPriorityArr);
    }

    public static BottomWidgetPriority valueOf(String str) {
        return (BottomWidgetPriority) Enum.valueOf(BottomWidgetPriority.class, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC916870ZrG
    public int compareWith(InterfaceC916870ZrG other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof BottomWidgetPriority) {
            return compareTo((BottomWidgetPriority) other);
        }
        return 0;
    }

    public BottomWidgetPriority(String str, int i) {
    }
}
