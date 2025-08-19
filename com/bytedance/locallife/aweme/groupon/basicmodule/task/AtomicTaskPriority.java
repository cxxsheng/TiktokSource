package com.bytedance.locallife.aweme.groupon.basicmodule.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class AtomicTaskPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtomicTaskPriority[] $VALUES;
    public static final AtomicTaskPriority BottomBarPriority;
    public static final AtomicTaskPriority CommonDialogPriority;
    public static final AtomicTaskPriority DiamondBubblePriority;
    public static final AtomicTaskPriority DiamondCardOperatePriority;
    public static final AtomicTaskPriority DiamondExposePriority;
    public static final AtomicTaskPriority DiamondHighlightPriority;
    public static final AtomicTaskPriority ElementGuideBubblePriority;
    public static final AtomicTaskPriority FeedCardHighLightPriority;
    public static final AtomicTaskPriority FeedDeleteCardPriority;
    public static final AtomicTaskPriority FeedInsertCardPriority;
    public static final AtomicTaskPriority GrouponInnerPushPriority;
    public static final AtomicTaskPriority GrouponTabUpdatePriority;
    public static final AtomicTaskPriority GrouponTaskRequestPriority;
    public static final AtomicTaskPriority GuessLikeInsertCardPriority;
    public static final AtomicTaskPriority HalfScreenDialogPriority;
    public static final AtomicTaskPriority LiveWindowPriority;
    public static final AtomicTaskPriority NearbyC2ScrollPriority;
    public static final AtomicTaskPriority TopTabBubblePriority;
    public final float priority;

    public static EnumEntries<AtomicTaskPriority> getEntries() {
        return $ENTRIES;
    }

    public final float getPriority() {
        return this.priority;
    }

    public static AtomicTaskPriority[] values() {
        return (AtomicTaskPriority[]) $VALUES.clone();
    }

    static {
        AtomicTaskPriority atomicTaskPriority = new AtomicTaskPriority("HalfScreenDialogPriority", 0, 100.0f);
        HalfScreenDialogPriority = atomicTaskPriority;
        AtomicTaskPriority atomicTaskPriority2 = new AtomicTaskPriority("CommonDialogPriority", 1, 120.0f);
        CommonDialogPriority = atomicTaskPriority2;
        AtomicTaskPriority atomicTaskPriority3 = new AtomicTaskPriority("DiamondHighlightPriority", 2, 130.0f);
        DiamondHighlightPriority = atomicTaskPriority3;
        AtomicTaskPriority atomicTaskPriority4 = new AtomicTaskPriority("DiamondExposePriority", 3, 140.0f);
        DiamondExposePriority = atomicTaskPriority4;
        AtomicTaskPriority atomicTaskPriority5 = new AtomicTaskPriority("TopTabBubblePriority", 4, 200.0f);
        TopTabBubblePriority = atomicTaskPriority5;
        AtomicTaskPriority atomicTaskPriority6 = new AtomicTaskPriority("BottomBarPriority", 5, 200.0f);
        BottomBarPriority = atomicTaskPriority6;
        AtomicTaskPriority atomicTaskPriority7 = new AtomicTaskPriority("DiamondBubblePriority", 6, 210.0f);
        DiamondBubblePriority = atomicTaskPriority7;
        AtomicTaskPriority atomicTaskPriority8 = new AtomicTaskPriority("ElementGuideBubblePriority", 7, 210.0f);
        ElementGuideBubblePriority = atomicTaskPriority8;
        AtomicTaskPriority atomicTaskPriority9 = new AtomicTaskPriority("GrouponInnerPushPriority", 8, 150.0f);
        GrouponInnerPushPriority = atomicTaskPriority9;
        AtomicTaskPriority atomicTaskPriority10 = new AtomicTaskPriority("NearbyC2ScrollPriority", 9, 120.0f);
        NearbyC2ScrollPriority = atomicTaskPriority10;
        AtomicTaskPriority atomicTaskPriority11 = new AtomicTaskPriority("LiveWindowPriority", 10, 120.0f);
        LiveWindowPriority = atomicTaskPriority11;
        AtomicTaskPriority atomicTaskPriority12 = new AtomicTaskPriority("GrouponTabUpdatePriority", 11, 300.0f);
        GrouponTabUpdatePriority = atomicTaskPriority12;
        AtomicTaskPriority atomicTaskPriority13 = new AtomicTaskPriority("FeedCardHighLightPriority", 12, 200.0f);
        FeedCardHighLightPriority = atomicTaskPriority13;
        AtomicTaskPriority atomicTaskPriority14 = new AtomicTaskPriority("DiamondCardOperatePriority", 13, 220.0f);
        DiamondCardOperatePriority = atomicTaskPriority14;
        AtomicTaskPriority atomicTaskPriority15 = new AtomicTaskPriority("FeedInsertCardPriority", 14, 230.0f);
        FeedInsertCardPriority = atomicTaskPriority15;
        AtomicTaskPriority atomicTaskPriority16 = new AtomicTaskPriority("FeedDeleteCardPriority", 15, 240.0f);
        FeedDeleteCardPriority = atomicTaskPriority16;
        AtomicTaskPriority atomicTaskPriority17 = new AtomicTaskPriority("GuessLikeInsertCardPriority", 16, 250.0f);
        GuessLikeInsertCardPriority = atomicTaskPriority17;
        AtomicTaskPriority atomicTaskPriority18 = new AtomicTaskPriority("GrouponTaskRequestPriority", 17, 250.0f);
        GrouponTaskRequestPriority = atomicTaskPriority18;
        AtomicTaskPriority[] atomicTaskPriorityArr = {atomicTaskPriority, atomicTaskPriority2, atomicTaskPriority3, atomicTaskPriority4, atomicTaskPriority5, atomicTaskPriority6, atomicTaskPriority7, atomicTaskPriority8, atomicTaskPriority9, atomicTaskPriority10, atomicTaskPriority11, atomicTaskPriority12, atomicTaskPriority13, atomicTaskPriority14, atomicTaskPriority15, atomicTaskPriority16, atomicTaskPriority17, atomicTaskPriority18};
        $VALUES = atomicTaskPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atomicTaskPriorityArr);
    }

    public static AtomicTaskPriority valueOf(String str) {
        return (AtomicTaskPriority) Enum.valueOf(AtomicTaskPriority.class, str);
    }

    public AtomicTaskPriority(String str, int i, float f) {
        this.priority = f;
    }
}
