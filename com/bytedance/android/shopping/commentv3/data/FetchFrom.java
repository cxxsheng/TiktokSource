package com.bytedance.android.shopping.commentv3.data;

import X.C15RL;
import X.C15RS;
import com.bytedance.android.shopping.commentv3.utils.InteractionPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class FetchFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FetchFrom[] $VALUES;
    public static final C15RS Companion;
    public static final FetchFrom FETCH_ALL;
    public static final FetchFrom INIT;
    public static final FetchFrom LIKE_CLICKED;
    public static final FetchFrom LOAD_MORE;
    public static final FetchFrom OTHER;
    public static final FetchFrom REMOVE_NPS;
    public static final FetchFrom RE_SORT;
    public static final FetchFrom SKU_SWITCH;
    public static final FetchFrom TAB_CLICK;
    public int from;
    public final long refreshStartTime = System.currentTimeMillis();

    public static EnumEntries<FetchFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getFrom() {
        return this.from;
    }

    public static FetchFrom[] values() {
        return (FetchFrom[]) $VALUES.clone();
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
        if (i != SKU_SWITCH.from && i != INIT.from && i != FETCH_ALL.from && i != OTHER.from) {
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
        FetchFrom fetchFrom = new FetchFrom("SKU_SWITCH", 0, 1);
        SKU_SWITCH = fetchFrom;
        FetchFrom fetchFrom2 = new FetchFrom("TAB_CLICK", 1, 2);
        TAB_CLICK = fetchFrom2;
        FetchFrom fetchFrom3 = new FetchFrom("LOAD_MORE", 2, 3);
        LOAD_MORE = fetchFrom3;
        FetchFrom fetchFrom4 = new FetchFrom("RE_SORT", 3, 4);
        RE_SORT = fetchFrom4;
        FetchFrom fetchFrom5 = new FetchFrom("INIT", 4, 5);
        INIT = fetchFrom5;
        FetchFrom fetchFrom6 = new FetchFrom("FETCH_ALL", 5, 6);
        FETCH_ALL = fetchFrom6;
        FetchFrom fetchFrom7 = new FetchFrom("REMOVE_NPS", 6, 7);
        REMOVE_NPS = fetchFrom7;
        FetchFrom fetchFrom8 = new FetchFrom("LIKE_CLICKED", 7, 8);
        LIKE_CLICKED = fetchFrom8;
        FetchFrom fetchFrom9 = new FetchFrom("OTHER", 8, 20);
        OTHER = fetchFrom9;
        FetchFrom[] fetchFromArr = {fetchFrom, fetchFrom2, fetchFrom3, fetchFrom4, fetchFrom5, fetchFrom6, fetchFrom7, fetchFrom8, fetchFrom9};
        $VALUES = fetchFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fetchFromArr);
        Companion = new C15RS();
    }

    public final void setFrom(int i) {
        this.from = i;
    }

    public static FetchFrom valueOf(String str) {
        return (FetchFrom) Enum.valueOf(FetchFrom.class, str);
    }

    public final void monitorInteractionStart(boolean z) {
        String interactionType;
        InteractionTypeEnum interactionTypeEnum;
        InteractionTypeEnum.Companion.getClass();
        Intrinsics.checkNotNullParameter(this, "refreshFrom");
        int from = getFrom();
        if (from == TAB_CLICK.getFrom()) {
            interactionType = InteractionTypeEnum.CLICK_IMPRESSION.getType();
        } else if (from == SKU_SWITCH.getFrom()) {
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
        Lazy<Map<String, InteractionPerfMonitor>> lazy = InteractionPerfMonitor.LJIIIIZZ;
        InteractionPerfMonitor interactionPerfMonitorLIZ = C15RL.LIZ(getPerfMobKey());
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        interactionPerfMonitorLIZ.LIZJ = System.currentTimeMillis();
        interactionPerfMonitorLIZ.LIZ = interactionType;
        interactionPerfMonitorLIZ.LIZIZ = "";
    }

    public FetchFrom(String str, int i, int i2) {
        this.from = i2;
    }

    public static /* synthetic */ void monitorInteractionStart$default(FetchFrom fetchFrom, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            fetchFrom.monitorInteractionStart(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monitorInteractionStart");
    }
}
