package com.ss.android.ugc.aweme.share.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class SharePanelChannelKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SharePanelChannelKey[] $VALUES;
    public static final SharePanelChannelKey ChatMerge;
    public static final SharePanelChannelKey CreateGroupShare;
    public final String value;

    public static EnumEntries<SharePanelChannelKey> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SharePanelChannelKey[] values() {
        return (SharePanelChannelKey[]) $VALUES.clone();
    }

    static {
        SharePanelChannelKey sharePanelChannelKey = new SharePanelChannelKey("CreateGroupShare", 0, "create_group_share");
        CreateGroupShare = sharePanelChannelKey;
        SharePanelChannelKey sharePanelChannelKey2 = new SharePanelChannelKey("ChatMerge", 1, "chat_merge");
        ChatMerge = sharePanelChannelKey2;
        SharePanelChannelKey[] sharePanelChannelKeyArr = {sharePanelChannelKey, sharePanelChannelKey2};
        $VALUES = sharePanelChannelKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sharePanelChannelKeyArr);
    }

    public static SharePanelChannelKey valueOf(String str) {
        return (SharePanelChannelKey) Enum.valueOf(SharePanelChannelKey.class, str);
    }

    public SharePanelChannelKey(String str, int i, String str2) {
        this.value = str2;
    }
}
