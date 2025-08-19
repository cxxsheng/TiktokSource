package com.bytedance.android.shopping.orderlist.common.widgets.bubble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class BubbleOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BubbleOrientation[] $VALUES;
    public static final BubbleOrientation BOTTOM;
    public static final BubbleOrientation TOP;

    public static EnumEntries<BubbleOrientation> getEntries() {
        return $ENTRIES;
    }

    public static BubbleOrientation[] values() {
        return (BubbleOrientation[]) $VALUES.clone();
    }

    static {
        BubbleOrientation bubbleOrientation = new BubbleOrientation("TOP", 0);
        TOP = bubbleOrientation;
        BubbleOrientation bubbleOrientation2 = new BubbleOrientation("BOTTOM", 1);
        BOTTOM = bubbleOrientation2;
        BubbleOrientation[] bubbleOrientationArr = {bubbleOrientation, bubbleOrientation2};
        $VALUES = bubbleOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bubbleOrientationArr);
    }

    public static BubbleOrientation valueOf(String str) {
        return (BubbleOrientation) Enum.valueOf(BubbleOrientation.class, str);
    }

    public BubbleOrientation(String str, int i) {
    }
}
