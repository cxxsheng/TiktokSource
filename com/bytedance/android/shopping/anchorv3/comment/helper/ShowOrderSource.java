package com.bytedance.android.shopping.anchorv3.comment.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ShowOrderSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowOrderSource[] $VALUES;
    public static final ShowOrderSource COMMENT_LIST_SHOR_ORDER;
    public static final ShowOrderSource COMMENT_PUBLISH_SHOW_ORDER;
    public static final ShowOrderSource EVALUATOR_SHOW_ORDER_TASK;
    public static final ShowOrderSource HAS_COMMENT_SHOW_ORDER;
    public static final ShowOrderSource OTHER_PAGE;
    public int source;

    public static EnumEntries<ShowOrderSource> getEntries() {
        return $ENTRIES;
    }

    public final int getSource() {
        return this.source;
    }

    public static ShowOrderSource[] values() {
        return (ShowOrderSource[]) $VALUES.clone();
    }

    static {
        ShowOrderSource showOrderSource = new ShowOrderSource("HAS_COMMENT_SHOW_ORDER", 0, 1);
        HAS_COMMENT_SHOW_ORDER = showOrderSource;
        ShowOrderSource showOrderSource2 = new ShowOrderSource("COMMENT_PUBLISH_SHOW_ORDER", 1, 2);
        COMMENT_PUBLISH_SHOW_ORDER = showOrderSource2;
        ShowOrderSource showOrderSource3 = new ShowOrderSource("COMMENT_LIST_SHOR_ORDER", 2, 3);
        COMMENT_LIST_SHOR_ORDER = showOrderSource3;
        ShowOrderSource showOrderSource4 = new ShowOrderSource("EVALUATOR_SHOW_ORDER_TASK", 3, 4);
        EVALUATOR_SHOW_ORDER_TASK = showOrderSource4;
        ShowOrderSource showOrderSource5 = new ShowOrderSource("OTHER_PAGE", 4, 5);
        OTHER_PAGE = showOrderSource5;
        ShowOrderSource[] showOrderSourceArr = {showOrderSource, showOrderSource2, showOrderSource3, showOrderSource4, showOrderSource5};
        $VALUES = showOrderSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showOrderSourceArr);
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public static ShowOrderSource valueOf(String str) {
        return (ShowOrderSource) Enum.valueOf(ShowOrderSource.class, str);
    }

    public ShowOrderSource(String str, int i, int i2) {
        this.source = i2;
    }
}
