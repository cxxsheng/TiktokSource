package com.ss.android.ugc.aweme.sharer.ui.bottomoftitle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class SharePanelBottomOfTitleViewTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SharePanelBottomOfTitleViewTag[] $VALUES;
    public static final SharePanelBottomOfTitleViewTag EMPTY;
    public static final SharePanelBottomOfTitleViewTag LIFE_SERVICE;
    public static final SharePanelBottomOfTitleViewTag LIVE_LIFE_SERVICE;
    public static final SharePanelBottomOfTitleViewTag SHOPPING_PDP_SERVICE;

    public static EnumEntries<SharePanelBottomOfTitleViewTag> getEntries() {
        return $ENTRIES;
    }

    public static SharePanelBottomOfTitleViewTag[] values() {
        return (SharePanelBottomOfTitleViewTag[]) $VALUES.clone();
    }

    static {
        SharePanelBottomOfTitleViewTag sharePanelBottomOfTitleViewTag = new SharePanelBottomOfTitleViewTag("EMPTY", 0);
        EMPTY = sharePanelBottomOfTitleViewTag;
        SharePanelBottomOfTitleViewTag sharePanelBottomOfTitleViewTag2 = new SharePanelBottomOfTitleViewTag("LIFE_SERVICE", 1);
        LIFE_SERVICE = sharePanelBottomOfTitleViewTag2;
        SharePanelBottomOfTitleViewTag sharePanelBottomOfTitleViewTag3 = new SharePanelBottomOfTitleViewTag("LIVE_LIFE_SERVICE", 2);
        LIVE_LIFE_SERVICE = sharePanelBottomOfTitleViewTag3;
        SharePanelBottomOfTitleViewTag sharePanelBottomOfTitleViewTag4 = new SharePanelBottomOfTitleViewTag("SHOPPING_PDP_SERVICE", 3);
        SHOPPING_PDP_SERVICE = sharePanelBottomOfTitleViewTag4;
        SharePanelBottomOfTitleViewTag[] sharePanelBottomOfTitleViewTagArr = {sharePanelBottomOfTitleViewTag, sharePanelBottomOfTitleViewTag2, sharePanelBottomOfTitleViewTag3, sharePanelBottomOfTitleViewTag4};
        $VALUES = sharePanelBottomOfTitleViewTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sharePanelBottomOfTitleViewTagArr);
    }

    public static SharePanelBottomOfTitleViewTag valueOf(String str) {
        return (SharePanelBottomOfTitleViewTag) Enum.valueOf(SharePanelBottomOfTitleViewTag.class, str);
    }

    public SharePanelBottomOfTitleViewTag(String str, int i) {
    }
}
