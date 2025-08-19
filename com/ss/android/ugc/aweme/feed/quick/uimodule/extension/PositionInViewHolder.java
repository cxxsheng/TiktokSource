package com.ss.android.ugc.aweme.feed.quick.uimodule.extension;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PositionInViewHolder {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PositionInViewHolder[] $VALUES;
    public static final PositionInViewHolder BOTTOM_BAR_ABOVE;
    public static final PositionInViewHolder BOTTOM_BAR_BELOW;
    public static final PositionInViewHolder LEFT_BELOW_DESC;
    public static final PositionInViewHolder LEFT_BOTTOM;
    public static final PositionInViewHolder LEFT_TOP;
    public final String positionName;

    public static EnumEntries<PositionInViewHolder> getEntries() {
        return $ENTRIES;
    }

    public final String getPositionName() {
        return this.positionName;
    }

    public static PositionInViewHolder[] values() {
        return (PositionInViewHolder[]) $VALUES.clone();
    }

    static {
        PositionInViewHolder positionInViewHolder = new PositionInViewHolder("LEFT_TOP", 0, "left_top");
        LEFT_TOP = positionInViewHolder;
        PositionInViewHolder positionInViewHolder2 = new PositionInViewHolder("LEFT_BELOW_DESC", 1, "left_below_desc");
        LEFT_BELOW_DESC = positionInViewHolder2;
        PositionInViewHolder positionInViewHolder3 = new PositionInViewHolder("LEFT_BOTTOM", 2, "left_bottom");
        LEFT_BOTTOM = positionInViewHolder3;
        PositionInViewHolder positionInViewHolder4 = new PositionInViewHolder("BOTTOM_BAR_ABOVE", 3, "bottom_bar_above");
        BOTTOM_BAR_ABOVE = positionInViewHolder4;
        PositionInViewHolder positionInViewHolder5 = new PositionInViewHolder("BOTTOM_BAR_BELOW", 4, "bottom_bar_below");
        BOTTOM_BAR_BELOW = positionInViewHolder5;
        PositionInViewHolder[] positionInViewHolderArr = {positionInViewHolder, positionInViewHolder2, positionInViewHolder3, positionInViewHolder4, positionInViewHolder5};
        $VALUES = positionInViewHolderArr;
        $ENTRIES = EnumEntriesKt.enumEntries(positionInViewHolderArr);
    }

    public static PositionInViewHolder valueOf(String str) {
        return (PositionInViewHolder) Enum.valueOf(PositionInViewHolder.class, str);
    }

    public PositionInViewHolder(String str, int i, String str2) {
        this.positionName = str2;
    }
}
