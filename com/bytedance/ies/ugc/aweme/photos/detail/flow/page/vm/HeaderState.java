package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class HeaderState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HeaderState[] $VALUES;
    public static final HeaderState AUTHOR_INFO;
    public static final HeaderState AUTHOR_INFO_WITHOUT_DIVIDER;
    public static final HeaderState ONLY_ICONS;
    public final boolean bgTransparent;
    public final boolean showDivider;

    public static EnumEntries<HeaderState> getEntries() {
        return $ENTRIES;
    }

    public final boolean getBgTransparent() {
        return this.bgTransparent;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    public static HeaderState[] values() {
        return (HeaderState[]) $VALUES.clone();
    }

    static {
        HeaderState headerState = new HeaderState("ONLY_ICONS", 0, true, false);
        ONLY_ICONS = headerState;
        HeaderState headerState2 = new HeaderState("AUTHOR_INFO_WITHOUT_DIVIDER", 1, false, false);
        AUTHOR_INFO_WITHOUT_DIVIDER = headerState2;
        HeaderState headerState3 = new HeaderState("AUTHOR_INFO", 2, false, true);
        AUTHOR_INFO = headerState3;
        HeaderState[] headerStateArr = {headerState, headerState2, headerState3};
        $VALUES = headerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(headerStateArr);
    }

    public static HeaderState valueOf(String str) {
        return (HeaderState) Enum.valueOf(HeaderState.class, str);
    }

    public HeaderState(String str, int i, boolean z, boolean z2) {
        this.bgTransparent = z;
        this.showDivider = z2;
    }
}
