package com.ss.ugc.aweme.large_font_mode_api.scale;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class NoZoomStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoZoomStrategy[] $VALUES;
    public static final NoZoomStrategy NO_FONT_SCALE;
    public static final NoZoomStrategy NO_VIEW_ZOOM;
    public static final NoZoomStrategy NO_VIEW_ZOOM_IGNORE_TEXT;
    public static final NoZoomStrategy NO_ZOOM_ALL;
    public final boolean ignoreTextSize;
    public final boolean noFontScale;
    public final boolean noViewZoom;

    public static EnumEntries<NoZoomStrategy> getEntries() {
        return $ENTRIES;
    }

    public final boolean getIgnoreTextSize() {
        return this.ignoreTextSize;
    }

    public final boolean getNoFontScale() {
        return this.noFontScale;
    }

    public final boolean getNoViewZoom() {
        return this.noViewZoom;
    }

    public static NoZoomStrategy[] values() {
        return (NoZoomStrategy[]) $VALUES.clone();
    }

    static {
        NoZoomStrategy noZoomStrategy = new NoZoomStrategy("NO_ZOOM_ALL", true, true, false, 0);
        NO_ZOOM_ALL = noZoomStrategy;
        NoZoomStrategy noZoomStrategy2 = new NoZoomStrategy("NO_VIEW_ZOOM", true, false, false, 1);
        NO_VIEW_ZOOM = noZoomStrategy2;
        NoZoomStrategy noZoomStrategy3 = new NoZoomStrategy("NO_FONT_SCALE", false, true, false, 2);
        NO_FONT_SCALE = noZoomStrategy3;
        NoZoomStrategy noZoomStrategy4 = new NoZoomStrategy("NO_VIEW_ZOOM_IGNORE_TEXT", true, false, true, 3);
        NO_VIEW_ZOOM_IGNORE_TEXT = noZoomStrategy4;
        NoZoomStrategy[] noZoomStrategyArr = {noZoomStrategy, noZoomStrategy2, noZoomStrategy3, noZoomStrategy4};
        $VALUES = noZoomStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noZoomStrategyArr);
    }

    public static NoZoomStrategy valueOf(String str) {
        return (NoZoomStrategy) Enum.valueOf(NoZoomStrategy.class, str);
    }

    public NoZoomStrategy(String str, boolean z, boolean z2, boolean z3, int i) {
        this.noViewZoom = z;
        this.noFontScale = z2;
        this.ignoreTextSize = z3;
    }
}
