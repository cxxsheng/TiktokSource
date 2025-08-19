package com.ss.android.ugc.aweme.sharer.ui.bottomoftitle;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class SharePanelBottomOfTitleViewPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SharePanelBottomOfTitleViewPriority[] $VALUES;
    public static final SharePanelBottomOfTitleViewPriority DEFAULT;
    public static final SharePanelBottomOfTitleViewPriority MAX;
    public static final SharePanelBottomOfTitleViewPriority MIN;
    public final int priority;

    public static EnumEntries<SharePanelBottomOfTitleViewPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static SharePanelBottomOfTitleViewPriority[] values() {
        return (SharePanelBottomOfTitleViewPriority[]) $VALUES.clone();
    }

    static {
        SharePanelBottomOfTitleViewPriority sharePanelBottomOfTitleViewPriority = new SharePanelBottomOfTitleViewPriority("DEFAULT", 0, 100);
        DEFAULT = sharePanelBottomOfTitleViewPriority;
        SharePanelBottomOfTitleViewPriority sharePanelBottomOfTitleViewPriority2 = new SharePanelBottomOfTitleViewPriority("MIN", 1, Integer.MIN_VALUE);
        MIN = sharePanelBottomOfTitleViewPriority2;
        SharePanelBottomOfTitleViewPriority sharePanelBottomOfTitleViewPriority3 = new SharePanelBottomOfTitleViewPriority("MAX", 2, UserPublishActiveness.INVALID_VALUE);
        MAX = sharePanelBottomOfTitleViewPriority3;
        SharePanelBottomOfTitleViewPriority[] sharePanelBottomOfTitleViewPriorityArr = {sharePanelBottomOfTitleViewPriority, sharePanelBottomOfTitleViewPriority2, sharePanelBottomOfTitleViewPriority3};
        $VALUES = sharePanelBottomOfTitleViewPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sharePanelBottomOfTitleViewPriorityArr);
    }

    public static SharePanelBottomOfTitleViewPriority valueOf(String str) {
        return (SharePanelBottomOfTitleViewPriority) Enum.valueOf(SharePanelBottomOfTitleViewPriority.class, str);
    }

    public SharePanelBottomOfTitleViewPriority(String str, int i, int i2) {
        this.priority = i2;
    }
}
