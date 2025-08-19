package com.ss.android.ugc.aweme.im.sdk.abtest;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class SharePanelInsertType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SharePanelInsertType[] $VALUES;
    public static final SharePanelInsertType INSERT_FREQUENT_SHARE_GROUP;
    public static final SharePanelInsertType INSERT_HISTORY_SHARE;
    public static final SharePanelInsertType INSERT_INTIMATE_GROUP;
    public static final SharePanelInsertType INSERT_RECENT_SHARE_GROUP;
    public static final SharePanelInsertType INSERT_SHARE_CANDIDATE_GROUP;
    public static final SharePanelInsertType INSERT_THIRD_RECOMMEND;
    public final String type;

    public static EnumEntries<SharePanelInsertType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static SharePanelInsertType[] values() {
        return (SharePanelInsertType[]) $VALUES.clone();
    }

    static {
        SharePanelInsertType sharePanelInsertType = new SharePanelInsertType("INSERT_THIRD_RECOMMEND", 0, "third_recommend");
        INSERT_THIRD_RECOMMEND = sharePanelInsertType;
        SharePanelInsertType sharePanelInsertType2 = new SharePanelInsertType("INSERT_INTIMATE_GROUP", 1, "intimate_group");
        INSERT_INTIMATE_GROUP = sharePanelInsertType2;
        SharePanelInsertType sharePanelInsertType3 = new SharePanelInsertType("INSERT_RECENT_SHARE_GROUP", 2, "recent_share_group");
        INSERT_RECENT_SHARE_GROUP = sharePanelInsertType3;
        SharePanelInsertType sharePanelInsertType4 = new SharePanelInsertType("INSERT_FREQUENT_SHARE_GROUP", 3, "frequent_share_group");
        INSERT_FREQUENT_SHARE_GROUP = sharePanelInsertType4;
        SharePanelInsertType sharePanelInsertType5 = new SharePanelInsertType("INSERT_SHARE_CANDIDATE_GROUP", 4, "share_model_candidate_group");
        INSERT_SHARE_CANDIDATE_GROUP = sharePanelInsertType5;
        SharePanelInsertType sharePanelInsertType6 = new SharePanelInsertType("INSERT_HISTORY_SHARE", 5, "history_share");
        INSERT_HISTORY_SHARE = sharePanelInsertType6;
        SharePanelInsertType[] sharePanelInsertTypeArr = {sharePanelInsertType, sharePanelInsertType2, sharePanelInsertType3, sharePanelInsertType4, sharePanelInsertType5, sharePanelInsertType6};
        $VALUES = sharePanelInsertTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sharePanelInsertTypeArr);
    }

    public static SharePanelInsertType valueOf(String str) {
        return (SharePanelInsertType) Enum.valueOf(SharePanelInsertType.class, str);
    }

    public SharePanelInsertType(String str, int i, String str2) {
        this.type = str2;
    }
}
