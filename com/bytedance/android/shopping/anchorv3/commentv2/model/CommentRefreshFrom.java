package com.bytedance.android.shopping.anchorv3.commentv2.model;

import X.C15SC;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.monitor.CommentPerformanceMonitor;
import com.bytedance.android.shopping.anchorv3.commentv2.monitor.InteractionTypeEnum;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class CommentRefreshFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentRefreshFrom[] $VALUES;
    public static final CommentRefreshFrom CLICK_MODE_SWITCH;
    public static final CommentRefreshFrom FETCH_ALL;
    public static final CommentRefreshFrom FROM_INIT;
    public static final CommentRefreshFrom LIKE_STATUS_CHANGED;
    public static final CommentRefreshFrom LOAD_MORE;
    public static final CommentRefreshFrom OTHER;
    public static final CommentRefreshFrom REMOVE_NPS;
    public static final CommentRefreshFrom RE_SORT;
    public static final CommentRefreshFrom SKU_CHANGED;
    public static final CommentRefreshFrom STAT_CHANGED;
    public static final CommentRefreshFrom TAB_CHANGED;
    public static final CommentRefreshFrom TAG_CHANGED;
    public int from;
    public final long refreshStartTime = System.currentTimeMillis();

    public static EnumEntries<CommentRefreshFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getFrom() {
        return this.from;
    }

    public static CommentRefreshFrom[] values() {
        return (CommentRefreshFrom[]) $VALUES.clone();
    }

    public final String getPerfMobKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.from);
        sb.append('-');
        sb.append(this.refreshStartTime);
        return StringBuilderCache.release(sb);
    }

    public final boolean needFetchTab() {
        int i = this.from;
        if (i != SKU_CHANGED.from && i != FROM_INIT.from && i != FETCH_ALL.from && i != OTHER.from) {
            return false;
        }
        return true;
    }

    public final boolean needScrollToFirst() {
        int i = this.from;
        if (i != LOAD_MORE.from && i != REMOVE_NPS.from) {
            return true;
        }
        return false;
    }

    public final boolean needUpdateTagVisibility() {
        int i = this.from;
        if (i != LOAD_MORE.from && i != REMOVE_NPS.from) {
            return true;
        }
        return false;
    }

    static {
        CommentRefreshFrom commentRefreshFrom = new CommentRefreshFrom("SKU_CHANGED", 0, 0);
        SKU_CHANGED = commentRefreshFrom;
        CommentRefreshFrom commentRefreshFrom2 = new CommentRefreshFrom("STAT_CHANGED", 1, 1);
        STAT_CHANGED = commentRefreshFrom2;
        CommentRefreshFrom commentRefreshFrom3 = new CommentRefreshFrom("TAG_CHANGED", 2, 2);
        TAG_CHANGED = commentRefreshFrom3;
        CommentRefreshFrom commentRefreshFrom4 = new CommentRefreshFrom("LOAD_MORE", 3, 3);
        LOAD_MORE = commentRefreshFrom4;
        CommentRefreshFrom commentRefreshFrom5 = new CommentRefreshFrom("RE_SORT", 4, 4);
        RE_SORT = commentRefreshFrom5;
        CommentRefreshFrom commentRefreshFrom6 = new CommentRefreshFrom("FROM_INIT", 5, 5);
        FROM_INIT = commentRefreshFrom6;
        CommentRefreshFrom commentRefreshFrom7 = new CommentRefreshFrom("FETCH_ALL", 6, 6);
        FETCH_ALL = commentRefreshFrom7;
        CommentRefreshFrom commentRefreshFrom8 = new CommentRefreshFrom("REMOVE_NPS", 7, 7);
        REMOVE_NPS = commentRefreshFrom8;
        CommentRefreshFrom commentRefreshFrom9 = new CommentRefreshFrom("CLICK_MODE_SWITCH", 8, 8);
        CLICK_MODE_SWITCH = commentRefreshFrom9;
        CommentRefreshFrom commentRefreshFrom10 = new CommentRefreshFrom("LIKE_STATUS_CHANGED", 9, 9);
        LIKE_STATUS_CHANGED = commentRefreshFrom10;
        CommentRefreshFrom commentRefreshFrom11 = new CommentRefreshFrom("TAB_CHANGED", 10, 10);
        TAB_CHANGED = commentRefreshFrom11;
        CommentRefreshFrom commentRefreshFrom12 = new CommentRefreshFrom("OTHER", 11, 11);
        OTHER = commentRefreshFrom12;
        CommentRefreshFrom[] commentRefreshFromArr = {commentRefreshFrom, commentRefreshFrom2, commentRefreshFrom3, commentRefreshFrom4, commentRefreshFrom5, commentRefreshFrom6, commentRefreshFrom7, commentRefreshFrom8, commentRefreshFrom9, commentRefreshFrom10, commentRefreshFrom11, commentRefreshFrom12};
        $VALUES = commentRefreshFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentRefreshFromArr);
    }

    public final void setFrom(int i) {
        this.from = i;
    }

    public static CommentRefreshFrom valueOf(String str) {
        return (CommentRefreshFrom) Enum.valueOf(CommentRefreshFrom.class, str);
    }

    public final void monitorInteractionStart(StatTagItem statTagItem, boolean z) {
        String interactionType;
        InteractionTypeEnum interactionTypeEnum;
        String name;
        InteractionTypeEnum.Companion.getClass();
        Intrinsics.checkNotNullParameter(this, "refreshFrom");
        int from = getFrom();
        CommentRefreshFrom commentRefreshFrom = STAT_CHANGED;
        String str = "";
        if (from == commentRefreshFrom.getFrom()) {
            interactionType = InteractionTypeEnum.CLICK_TAB.getType();
        } else if (from == TAG_CHANGED.getFrom()) {
            interactionType = InteractionTypeEnum.CLICK_IMPRESSION.getType();
        } else if (from == SKU_CHANGED.getFrom()) {
            interactionType = InteractionTypeEnum.CLICK_SKU.getType();
        } else if (from == RE_SORT.getFrom()) {
            if (z) {
                interactionTypeEnum = InteractionTypeEnum.CLICK_LATEST_BTN;
            } else {
                interactionTypeEnum = InteractionTypeEnum.CLICK_COMPLEX_BTN;
            }
            interactionType = interactionTypeEnum.getType();
        } else if (from != LOAD_MORE.getFrom()) {
            interactionType = "";
        } else {
            interactionType = InteractionTypeEnum.LOAD_MORE.getType();
        }
        int i = this.from;
        if ((i == commentRefreshFrom.from || i == TAG_CHANGED.from) && statTagItem != null && (name = statTagItem.getName()) != null) {
            str = name;
        }
        Lazy<Map<String, CommentPerformanceMonitor>> lazy = CommentPerformanceMonitor.LJIIJ;
        CommentPerformanceMonitor commentPerformanceMonitorLIZ = C15SC.LIZ(getPerfMobKey());
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        commentPerformanceMonitorLIZ.LIZJ = System.currentTimeMillis();
        commentPerformanceMonitorLIZ.LIZ = interactionType;
        commentPerformanceMonitorLIZ.LIZIZ = str;
    }

    public CommentRefreshFrom(String str, int i, int i2) {
        this.from = i2;
    }

    public static /* synthetic */ void monitorInteractionStart$default(CommentRefreshFrom commentRefreshFrom, StatTagItem statTagItem, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                statTagItem = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            commentRefreshFrom.monitorInteractionStart(statTagItem, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monitorInteractionStart");
    }
}
